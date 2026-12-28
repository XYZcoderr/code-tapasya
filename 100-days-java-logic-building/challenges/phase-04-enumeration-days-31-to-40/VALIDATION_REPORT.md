# Validation Report

This report records the local validation performed for the four standalone Java projects.

- All four `Main.java` files were compiled with the installed Java compiler.
- Each project was executed against its documented sample input.
- Additional boundary and constraint-focused tests were executed.
- Outputs were compared with independent reference calculations where practical.
- The final archive was checked for ZIP integrity and expected project files.

See each project's `TEST_CASES.md` for the behavioral test matrix.

## Validation scope

These are educational console applications. Validation demonstrates that the supplied examples and test scenarios behave as documented; it is not a claim of production certification, formal verification, or exhaustive proof for every possible input.

## Reproduce locally

```bash
# From each project directory:
javac Main.java
java Main
```
