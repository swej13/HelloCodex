# Repository Guidelines

## Project Structure & Module Organization

This repository is a small Java command-line calculator with source files in the repository root. `Main.java` contains the entry point and console interaction; `Calculator.java` contains arithmetic operations. `README.md` documents features and usage. There are currently no test or asset directories. Compiled `.class` files are generated output and are ignored by Git. Use Java 17 or newer.

## Build, Test, and Development Commands

Run these commands from the repository root:

- `javac Main.java Calculator.java` compiles the application.
- `java Main` runs the calculator after compilation.

There is no configured build tool or automated test suite. Compile and test Java changes before finishing: run `javac Main.java Calculator.java`, then exercise relevant input paths, including invalid operations and division by zero.

## Coding Style & Naming Conventions

Use standard Java conventions: four spaces for indentation, one public class per matching `.java` file, `UpperCamelCase` for class names, and `lowerCamelCase` for methods and variables. Follow object-oriented principles by keeping responsibilities in the appropriate classes. Choose meaningful variable and method names, use braces around control-flow blocks, and handle exceptions explicitly and appropriately. Keep console interaction in `Main` and arithmetic behavior in `Calculator`. No formatter or linter is configured.

## Testing Guidelines

No testing framework or coverage requirement is currently defined. If adding tests, focus on calculator behavior, including zero division and supported operations, and document how to run them.

## Commit & Pull Request Guidelines

Explain proposed changes before editing files. Do not modify existing files unless the change is requested. Recent commits use concise, descriptive subjects in sentence case, such as `Add professional project README`. Pull requests should summarize the behavior change, list validation performed, and link a related issue when applicable. Include terminal output or screenshots only when they clarify a user-visible change.

## Security & Configuration

The project uses only the Java standard library and has no external configuration. Do not commit generated `.class` files; `.gitignore` already excludes them.
