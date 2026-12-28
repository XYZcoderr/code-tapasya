# Test Plan — Cycling Velodrome: The Digit-Product Lock

## Test strategy

This problem has a fixed search space and no input. Validation focuses on the complete output, digit extraction, equation correctness, and no-solution behavior if the predicate is changed for an extension.

## Expected output

```text
36
```

## Independent verification table

| Candidate | Tens digit | Units digit | Twice digit product | Valid? |
|---:|---:|---:|---:|---|
| 10 | 1 | 0 | 0 | No |
| 24 | 2 | 4 | 16 | No |
| 36 | 3 | 6 | 36 | Yes |
| 48 | 4 | 8 | 64 | No |
| 99 | 9 | 9 | 162 | No |

## Required checks

| Check | Expected result |
|---|---|
| Output contains `36` | Pass |
| Output contains no other number | Pass |
| Output is increasing | Pass |
| Every output number is between 10 and 99 | Pass |
| Every output number satisfies `N = 2ab` | Pass |
| Search visits all 90 two-digit candidates | Pass |

## Compilation

```bash
javac Main.java
```

## Execution

```bash
java Main
```

## Manual verification procedure

For each printed number:

1. Extract its tens digit.
2. Extract its units digit.
3. Multiply the digits.
4. Double the product.
5. Compare it with the original number.

A printed candidate is correct only if the comparison is equal.
