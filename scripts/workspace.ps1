[CmdletBinding()]
param (
    [ValidateSet('Build', 'Demo', 'Test')]
    [string]$Action = 'Build',

    [ValidateSet('All', 'Milestone1Sample', 'Milestone1Grading', 'Milestone2Sample', 'Milestone2Grading')]
    [string]$Suite = 'All',

    [ValidateRange(1, 900)]
    [int]$TimeoutSeconds = 900
)

$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $PSScriptRoot
$build = Join-Path $root 'build'
$sources = Get-ChildItem -LiteralPath (Join-Path $root 'src/DBMS') -Filter '*.java' -File
$javac = (Get-Command javac -CommandType Application | Select-Object -First 1).Source

function Get-TestJar {
    param (
        [string]$MavenPath,
        [string]$Sha256
    )

    $dependencyDir = Join-Path $build 'deps'
    New-Item -ItemType Directory -Path $dependencyDir -Force | Out-Null
    $jar = Join-Path $dependencyDir (Split-Path -Leaf $MavenPath)
    if ((Test-Path -LiteralPath $jar) -and (Get-FileHash -LiteralPath $jar).Hash -eq $Sha256) {
        return $jar
    }

    $download = "$jar.$([guid]::NewGuid()).download"
    try {
        Invoke-WebRequest -UseBasicParsing -Uri "https://repo.maven.apache.org/maven2/$MavenPath" -OutFile $download
        if ((Get-FileHash -LiteralPath $download).Hash -ne $Sha256) {
            throw "SHA-256 verification failed for $MavenPath."
        }
        [IO.File]::Copy($download, $jar, $true)
    }
    finally {
        if (Test-Path -LiteralPath $download) {
            Remove-Item -LiteralPath $download -Force
        }
    }
    return $jar
}

if ($Action -ne 'Test') {
    $classes = Join-Path $build 'engine'
    if ($Action -eq 'Demo') {
        $classes = Join-Path $build 'demo'
    }

    New-Item -ItemType Directory -Path $classes -Force | Out-Null
    $engine = $sources | Where-Object Name -notmatch '^(DBAppTests|MS2_Tests_)'
    & $javac --release 8 -encoding UTF-8 -d $classes $engine.FullName
    if ($LASTEXITCODE -ne 0) { throw 'Engine compilation failed.' }
    if ($Action -eq 'Demo') {
        $jshell = (Get-Command jshell -CommandType Application | Select-Object -First 1).Source
        & $jshell --class-path $classes (Join-Path $PSScriptRoot 'demo.jsh')
        if ($LASTEXITCODE -ne 0) { throw 'The demo failed.' }
    }
    return
}

$java = (Get-Command java -CommandType Application | Select-Object -First 1).Source
$junit = Get-TestJar 'junit/junit/4.13.2/junit-4.13.2.jar' '8E495B634469D64FB8ACFA3495A065CBACC8A0FFF55CE1E31007BE4C16DC57D3'
$hamcrest = Get-TestJar 'org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar' '66FDEF91E9739348DF7A096AA384A5685F4E875584CCE89386A7A47251C4D8E9'

$suites = [ordered]@{
    Milestone1Sample = @('DBMS.DBAppTests')
    Milestone1Grading = @($sources | Where-Object Name -match '^DBAppTests\d+\.java$' | Sort-Object Name | ForEach-Object { "DBMS.$($_.BaseName)" })
    Milestone2Sample = @('DBMS.DBAppTestsMS2')
    Milestone2Grading = @($sources | Where-Object Name -match '^MS2_Tests_\d+\.java$' | Sort-Object Name | ForEach-Object { "DBMS.$($_.BaseName)" })
}

$testRoot = Join-Path $build 'test'
$runId = [guid]::NewGuid().ToString('N')
$classes = [IO.Path]::GetFullPath((Join-Path $testRoot $runId))
New-Item -ItemType Directory -Path $classes -Force | Out-Null
$classpath = @($classes, $junit, $hamcrest) -join [IO.Path]::PathSeparator
$failedSuites = @()
try {
    & $javac --release 8 -encoding UTF-8 -cp $classpath -d $classes $sources.FullName
    if ($LASTEXITCODE -ne 0) { throw 'Milestone test compilation failed.' }
    $testTimer = [Diagnostics.Stopwatch]::StartNew()
    foreach ($name in $suites.Keys) {
        if ($Suite -ne 'All' -and $Suite -ne $name) { continue }
        $remainingMs = ($TimeoutSeconds * 1000) - $testTimer.ElapsedMilliseconds
        if ($remainingMs -le 0) { throw "Reached the ${TimeoutSeconds}-second test limit before $name." }

        $arguments = (@('org.junit.runner.JUnitCore') + $suites[$name]) -join ' '
        $startInfo = [Diagnostics.ProcessStartInfo]::new($java, $arguments)
        $startInfo.UseShellExecute = $false
        $startInfo.EnvironmentVariables['CLASSPATH'] = $classpath

        Write-Host "`n$name"
        $process = [Diagnostics.Process]::Start($startInfo)
        try {
            if (!$process.WaitForExit([int]$remainingMs)) {
                if (!$process.HasExited) { $process.Kill() }
                $process.WaitForExit()
                throw "Reached the ${TimeoutSeconds}-second test limit while running $name."
            }
            if ($process.ExitCode -ne 0) { $failedSuites += $name }
        }
        finally {
            $process.Dispose()
        }
    }
}
finally {
    $resolvedRun = (Resolve-Path -LiteralPath $classes).Path
    $resolvedTestRoot = (Resolve-Path -LiteralPath $testRoot).Path
    if ((Split-Path -Parent $resolvedRun) -ne $resolvedTestRoot -or
        (Split-Path -Leaf $resolvedRun) -ne $runId) {
        throw "Unexpected test output path: $resolvedRun"
    }
    Remove-Item -LiteralPath $resolvedRun -Recurse -Force
}
if ($failedSuites.Count -gt 0) {
    throw "Milestone tests failed: $($failedSuites -join ', ')."
}
