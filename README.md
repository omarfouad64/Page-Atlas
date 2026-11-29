# Page Atlas

Page Atlas is a Java database engine that stores records in disk-backed pages. Use its API to create tables, insert rows, compare sequential and bitmap-assisted selection, and inspect operation traces. The project covers the first two milestones of the German University in Cairo’s Spring 2026 CSEN 604 Databases II course. [Course reference guide](docs/reference-guide.md)

## Run the demo

Install a **JDK 17 or newer** and make sure `java`, `javac`, and `jshell` are on your path. From the repository root on Windows, run the demo in the built-in Windows PowerShell.

```powershell
powershell.exe -NoProfile -ExecutionPolicy RemoteSigned -File ./scripts/workspace.ps1 -Action Demo
```

On macOS or Linux with PowerShell 7 installed, run `pwsh -NoProfile -File ./scripts/workspace.ps1 -Action Demo`. In VS Code, open the repository root and run **Tasks: Run Task → Run Page Atlas demo**.

The demo creates a `Courses` table, inserts three rows, and indexes the `department` column. The bitmap `110` marks the first two rows as matches for `CSEN`. The query prints both rows, then reports the indexed predicate and result count in its operation trace.

```text
Department bitmap: 110
[CSEN604, CSEN]
[CSEN401, CSEN]
```

Each run resets its own data under `build/demo/DBMS/Tables/`. The build and test commands have separate output directories. [Demo script](scripts/demo.jsh)

## Use the engine

| Operation | What it does |
| --- | --- |
| `createTable` and `insert` | Define columns in order and append `String[]` records. The engine starts a new page when the current page fills. |
| `select` | Read every row, retrieve one row by zero-based page and row position, or scan for exact matches on one or more columns. Selections return complete rows. |
| `createBitMapIndex` and `getValueBits` | Build a bitmap for a column on demand and read the positions of a value. Later inserts update the table’s indexes. |
| `selectIndex` | Intersect the bitmaps for indexed predicates, check remaining predicates against candidate rows, or scan when every predicate is unindexed. |
| `validateRecords` and `recoverRecords` | Detect whole missing pages and restore supplied rows to their original page positions. Validation returns placeholders that count the missing rows. |
| `getLastTrace` and `getFullTrace` | Inspect the latest operation or the table’s recorded history. |

The engine exposes a Java API and uses Java serialization. It focuses on string records, equality predicates, and whole-page recovery. SQL parsing, row updates, and row deletes are outside the live API. [Implementation and milestone coverage](docs/reference-guide.md)

## Deferred work

Milestone 3 is unimplemented. The following features are on hold with no implementation scheduled.

- [ ] Build dense indexes with a key and row pointer for each indexed record.
- [ ] Build sparse indexes with entries for selected keys.
- [ ] Build B+ tree indexes for ordered key lookup.
- [ ] Display index blocks and their key/pointer pairs, and record index creation in the table trace.

## Architecture

- **DBMS API.** `DBApp` coordinates operations and records per-table traces. Rows are stored in insertion order.
- **Table and page.** `Table` tracks column names, page and row counts, indexed columns, and trace history. `Page` holds a bounded list of rows. The default capacity is two records per page.
- **Bitmap index.** `BitmapIndex` maintains one bit sequence per distinct value. The page capacity maps a matching bit position back to a page and row offset.
- **File management.** `FileManager` writes table metadata, pages, and indexes as `.db` files under `DBMS/Tables/` inside the compiled output directory. [Engine source](src/DBMS/)

## Inspect the engine

Compile the engine from the repository root, then open JShell against the compiled classes.

```powershell
powershell.exe -NoProfile -ExecutionPolicy RemoteSigned -File ./scripts/workspace.ps1 -Action Build
jshell --class-path build/engine
```

On macOS or Linux, use `pwsh -NoProfile -File ./scripts/workspace.ps1 -Action Build` for the first command.

```java
import DBMS.DBApp;
import java.util.Arrays;
DBApp.createTable("ReadingList", new String[]{"title", "status"});
DBApp.insert("ReadingList", new String[]{"Database Internals", "Reading"});
DBApp.select("ReadingList", 0, 0).forEach(row -> System.out.println(Arrays.toString(row)));
```

The selection prints `[Database Internals, Reading]`. Enter `/exit` to leave JShell. The data files for this session are under `build/engine/DBMS/Tables/`.

## Build and test

From the repository root on Windows, run all supplied JUnit suites or select one group.

```powershell
powershell.exe -NoProfile -ExecutionPolicy RemoteSigned -File ./scripts/workspace.ps1 -Action Test
powershell.exe -NoProfile -ExecutionPolicy RemoteSigned -File ./scripts/workspace.ps1 -Action Test -Suite Milestone2Sample
```

On macOS or Linux, use `pwsh -NoProfile -File ./scripts/workspace.ps1 -Action Test`. The runner uses JDK 17 or newer and targets Java 8 bytecode. On the first test run it downloads JUnit 4.13.2 and Hamcrest Core 1.3 from Maven Central, verifies their SHA-256 checksums, and caches the jars in `build/deps/`. Tests run in a temporary class directory under `build/test/` so their resets and deliberate page deletions stay with that run. [Workspace runner](scripts/workspace.ps1)

The JUnit phase has a 15-minute limit across all selected suites. If the limit is reached, the runner stops the active suite and reports where it stopped. Run a single group with `-Suite` to check it separately.

| Supplied suite | Passed |
| --- | ---: |
| Milestone 1 sample | 12 |
| Milestone 1 grading | 2,040 |
| Milestone 2 sample | 15 |
| Milestone 2 grading | 836 |
| **Total** | **2,903** |

All four supplied suites passed in a full local run.

**VS Code.** Install the recommended Extension Pack for Java and run **Tasks: Run Task → Run all milestone tests**. The task uses the same runner as the terminal. A test run populates the JUnit jars used by the editor’s Java project. GitHub Actions runs the demo on Windows and Linux with JDK 17. To run all suites in CI, open **Actions → Java checks → Run workflow**. Each CI job has a 15-minute limit. [Workspace tasks](.vscode/tasks.json) · [CI workflow](.github/workflows/milestones.yml)

## Repository layout

```text
.
├── AGENTS.md                Repository instruction entry point
├── .agents.md               Course contracts and contributor workflow
├── README.md                Setup, API overview and test results
├── LICENSE                  MIT license
├── .github/                  Pull request template and milestone checks
├── .vscode/                  Java settings and workspace tasks
├── docs/
│   ├── documentation-workflow.md
│   ├── reference-guide.md    Course requirements mapped to the engine and tests
│   └── reference-cache/      Searchable PDF extracts, figures, and fingerprints
├── ref/                     Original course specifications by milestone
├── scripts/                 Build, demo, and test entry points
└── src/DBMS/                Java engine and supplied Milestone 1 and 2 suites
```

## Development workflow

1. **Analyze.** Find the operation in `DBApp` and the corresponding requirement in the reference guide. Compare the implementation with the relevant supplied tests.
2. **Plan.** Sequence changes by dependency and identify an observable result for each change.
3. **Implement.** Preserve the course package and method signatures. Keep file layout and trace formats compatible with the milestone tests.
4. **Test and review.** Run the affected suite, then the full runner for engine or tooling changes. Review the diff for unintended changes to supplied sources.
5. **Document.** Update commands, implemented behavior and the reference trail when they change. [Workspace instructions](.agents.md)

### Branches and commits

The first commit is named `Initial commit`. Keep the original GitHub commit when it already uses that subject. Get explicit authorization before rewriting published history.

Name work branches `<type>/<short-kebab-case-topic>`. Use `<type>(<scope>): <imperative summary>` for ordinary commits, with a lowercase scope and no trailing period. Use the body for context and verification. [Conventional Commits](https://www.conventionalcommits.org/en/v1.0.0/)

| Change | Branch | Commit subject |
| --- | --- | --- |
| Workspace tooling and guidance | `chore/workspace-overhaul` | `chore(workspace): overhaul the Page Atlas development environment` |
| Documentation and course references | `docs/refresh-project-guide` | `docs(project): refresh the workspace documentation` |
| Index trace correction | `fix/index-trace` | `fix(trace): align selection traces with both milestone formats` |

Use `feat` for features, `fix` for corrections, `docs` for documentation, `test` for test coverage, `refactor` for structural edits and `chore` for maintenance.

For a merge commit, use `Merge <source> into <target>`. For a pull request, append `(#<number>)` using its actual number. For example, use `Merge main into docs/refresh-project-guide` when updating the topic branch and `Merge docs/refresh-project-guide into main (#12)` when merging that pull request. Check the subject on GitHub before confirming the merge and preserve the change summary in the body.

## References and license

The course reference guide maps the project’s requirements to Java entry points and supplied tests. The cache manifest records the source fingerprints and the conversion procedure. [Course PDFs](ref/) · [Reference guide](docs/reference-guide.md) · [PDF cache](docs/reference-cache/README.md) · [Documentation workflow](docs/documentation-workflow.md)

The project code is available under the [MIT License](LICENSE). The course documents and supplied test material are attributed to the German University in Cairo.

## Credits

- [omarfouad64 (Fo2sh)](https://github.com/omarfouad64)
