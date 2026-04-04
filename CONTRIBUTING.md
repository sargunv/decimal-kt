# Contributing

## Dev setup

Install all tools (Java, dprint, hk, pkl, ktfmt) with [mise](https://mise.jdx.dev/):

```sh
mise install
```

This also installs the pre-commit hook via `hk install --mise`.

## IDE

Install the
[dprint VS Code extension](https://marketplace.visualstudio.com/items?itemName=dprint.dprint) (or
the equivalent for your editor) and enable **format on save**. dprint handles Kotlin (via ktfmt),
JSON, YAML, and TOML.

## Formatting

Auto-fix all formatting issues:

```sh
mise run fix
```

Check formatting without modifying files:

```sh
mise run check
```

The pre-commit hook installed by `mise install` runs these checks automatically before each commit.

## Running tests

| Task                      | Command                    |
| ------------------------- | -------------------------- |
| All tests                 | `mise run test`            |
| JVM only                  | `mise run test:jvm`        |
| JS Node                   | `mise run test:jsnode`     |
| WASM JS Node              | `mise run test:wasmjsnode` |
| Native (current platform) | `mise run test:native`     |
| Full build + checks       | `mise run build`           |
