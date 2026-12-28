# Test Plan — Coral Reef Rescue

## Test strategy

The tests cover repeated use, multiple representations, unreachable targets, a single candidate, unsorted input, and deeper search trees.

| Test | Input | Expected output | Purpose |
|---:|---|---|---|
| 1 | `3 7`; values `2 3 5` | `2 2 3`; `2 5` | main example |
| 2 | `3 8`; values `2 3 5` | `2 2 2 2`; `2 3 3`; `3 5` | multiple representations |
| 3 | `2 7`; values `4 6` | `No solution` | unreachable target |
| 4 | `1 6`; values `2` | `2 2 2` | single reusable value |
| 5 | `3 5`; values `5 2 3` | `2 3`; `5` | unsorted input |
| 6 | `1 1`; values `1` | `1` | target equals candidate |
| 7 | `2 4`; values `3 7` | `No solution` | target below candidates |
| 8 | `3 10`; values `2 4 6` | `2 2 2 2 2`; `2 2 2 4`; `2 2 6`; `2 4 4`; `4 6` | multiple reuse patterns |
| 9 | `4 12`; values `1 5 7 9` | `1 1 1 1 1 1 1 1 1 1 1 1`; `1 1 1 1 1 1 1 5`; `1 1 1 1 1 7`; `1 1 1 9`; `1 1 5 5`; `5 7` | high branching and ordering |
| 10 | `4 20`; values `2 5 8 11` | `2 2 2 2 2 2 2 2 2 2`; `2 2 2 2 2 2 8`; `2 2 2 2 2 5 5`; `2 2 5 11`; `2 2 8 8`; `2 5 5 8`; `5 5 5 5` | deeper search tree |

## Compilation
```bash
javac Main.java
```

## Execution
```bash
java Main
```

## Independent verification procedure

For each test, an independent recursive oracle generates non-decreasing sequences, permits reuse by recursing from the same candidate index, and stops when the sum exceeds the target. Its complete ordered output is compared line by line with the Java program.

## Verification checklist

- Every output value belongs to the candidate list.
- Candidate reuse is allowed.
- Each combination is non-decreasing.
- Every combination sums exactly to the target.
- No combination appears more than once.
- Output is lexicographically ordered.
- `No solution` appears only when no valid combination exists.
