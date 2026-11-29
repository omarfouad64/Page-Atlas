# Course PDF cache

This directory mirrors the paths of the published specifications in [`ref/`](../../ref). The Markdown and exported figures were produced with Nutrient PDF to Markdown 1.4.3 in Standard mode with image export enabled.

| Source PDF | Cached Markdown | Source SHA-256 |
| --- | --- | --- |
| [`ref/MS1/MS1 Description - converted.pdf`](../../ref/MS1/MS1%20Description%20-%20converted.pdf) | [Milestone 1 specification](MS1/MS1%20Description%20-%20converted.md) | `bcfa90d2601d8d78f99323a861ef166d64a780c29891d793158361db586aa97e` |
| [`ref/MS2/MS2 Description - converted.pdf`](../../ref/MS2/MS2%20Description%20-%20converted.pdf) | [Milestone 2 specification](MS2/MS2%20Description%20-%20converted.md) | `98df25425c3234e299633685684ac365553c1637eccd887463e6fedacf6485cb` |

Each extract includes one figure. Some lists, headings, and code examples have irregular reading order in the generated text. Consult the source PDFs for exact wording and example formatting. Extraction cleanup encodes spaces in figure links and omits AI-directed annotations from the searchable text. The original PDFs retain those annotations.

The previously unpublished Milestone 3 course snapshot and its Standard-mode extract are kept locally under `ref/MS3/` and `docs/reference-cache/MS3/`.

## Refresh an extract

1. Compute the source SHA-256 with `Get-FileHash -Algorithm SHA256 -LiteralPath <pdf>` in PowerShell or `sha256sum <pdf>` on Linux. Reuse a nonempty extract if the hash agrees with the manifest.
2. Use the installed [Nutrient PDF to Markdown skill](https://github.com/PSPDFKit/pdf-to-markdown) and pass the source PDF and matching Markdown path with `--enable-image-export`.
3. Check the exit status, text, and figure links. Apply the extraction cleanup, then update the fingerprint and notes for the changed file. [Documentation workflow](../documentation-workflow.md)
