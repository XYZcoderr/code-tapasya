# Test Plan — Greenhouse Grid

## Test strategy

The test suite compares the reduced implementation against an independent exhaustive scan of every four-digit number from 1000 through 9999.

| Test | Input `S` | Expected valid-code count | Purpose |
|---:|---:|---:|---|
| 1 | 7 | 8 | main example |
| 2 | 4 | 0 | sum below minimum |
| 3 | 6 | 4 | smallest feasible digit sum |
| 4 | 8 | 8 | several valid codes |
| 5 | 9 | 14 | more combinations |
| 6 | 10 | 22 | main search-space case |
| 7 | 11 | 36 | larger output |
| 8 | 30 | 6 | upper target boundary |
| 9 | 1 | 0 | lowest input constraint |
| 10 | 24 | 44 | additional target |

## Compilation
```bash
javac Main.java
```

## Execution
```bash
java Main
```

## Independent verification procedure

For each target sum, scan every four-digit number independently, extract its digits, and test distinctness, digit sum, and divisibility by four. Compare the entire ordered output with the reduced Java implementation.

## Required invariants

- Every output is a four-digit integer.
- The first digit is nonzero.
- All digits are distinct.
- The digit sum equals the input.
- The number is divisible by four.
- Output is strictly increasing.
- Exhaustive and reduced implementations produce identical output.
