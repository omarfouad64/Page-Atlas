# Page Atlas workspace instructions

Read [the documentation workflow](docs/documentation-workflow.md) when changing project documentation or course references. Start with [the reference guide](docs/reference-guide.md) when tracing a milestone requirement.

- Keep the `DBMS` package, public method signatures, trace formats, and serialized file layout compatible with the supplied suites.
- Treat the course references as requirements and historical evidence. Use `src/DBMS/` for the live project and keep course snapshots under `ref/`.
- Keep supplied test sources intact. Run the affected suite and then the full milestone runner when a change affects engine behavior or build tooling.
- Use `<type>/<short-kebab-case-topic>` for work branches and scoped Conventional Commits for commit subjects. Include the reason or observed verification in the body when it helps a reviewer.
