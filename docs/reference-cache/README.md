# Reference PDF cache

This folder mirrors the published specifications in [`ref/`](../../ref/). The Markdown was generated locally with Nutrient PDF to Markdown 1.4.3 in Standard mode with image export enabled. Use the extracts for searches and the original PDFs to check exact wording or a layout-dependent passage.

| PDF under `ref/` | Cached Markdown | PDF SHA-256 |
| --- | --- | --- |
| [MS1/MS1 Description - converted.pdf](../../ref/MS1/MS1%20Description%20-%20converted.pdf) | [Milestone 1 specification](MS1/MS1%20Description%20-%20converted.md) | `bcfa90d2601d8d78f99323a861ef166d64a780c29891d793158361db586aa97e` |
| [MS2/MS2 Description - converted.pdf](../../ref/MS2/MS2%20Description%20-%20converted.pdf) | [Milestone 2 specification](MS2/MS2%20Description%20-%20converted.md) | `98df25425c3234e299633685684ac365553c1637eccd887463e6fedacf6485cb` |

Each extract links to one exported figure. The generated text has irregular reading order in some lists, headings and code examples. Cache cleanup URL-encodes figure paths and omits AI-directed annotations from the extracts. The source PDFs retain their original content.

## Refresh an extract

1. Compare the source SHA-256 to the recorded fingerprint using `Get-FileHash -Algorithm SHA256 -LiteralPath <pdf>` on Windows or `sha256sum <pdf>` on Linux. Reuse a nonempty extract when the hash matches.
2. For a changed or missing extract, run `"$SKILL_DIR/bin/pdf-to-markdown" --enable-image-export "INPUT.pdf" "OUTPUT.md"` where the skill wrapper is available. With the installed Windows CLI, run `nutrient-windows-amd64.exe pdf-to-markdown --enable-image-export "INPUT.pdf" "OUTPUT.md"`. Mirror the PDF’s path relative to `ref/` under this folder.
3. Check the converter’s exit status, inspect the text and verify the figure links. Apply the extraction cleanup and update the fingerprint and notes. [Documentation workflow](../documentation-workflow.md)

## Reference scope

The public checkout includes the Milestone 1 and 2 specifications and their extracts. If you have the local Milestone 3 course archive, keep it under `ref/MS3/` and its extract under `docs/reference-cache/MS3/`. Both directories are ignored. [Course reference guide](../reference-guide.md)
