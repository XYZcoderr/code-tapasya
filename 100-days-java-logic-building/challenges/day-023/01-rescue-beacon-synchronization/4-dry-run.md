# Dry Run — The Rescue Beacon Synchronization

The following traces show how the Euclidean transformations preserve the greatest common divisor and how the final value is used.

## Trace: A = 18, B = 30

| Iteration | A | B | A % B | Updated pair |
|---:|---:|---:|---:|---|
| Start | 18 | 30 | — | (18, 30) |
| 1 | 18 | 30 | 18 | (30, 18) |
| 2 | 30 | 18 | 12 | (18, 12) |
| 3 | 18 | 12 | 6 | (12, 6) |
| 4 | 12 | 6 | 0 | (6, 0) |

The loop stops because B is zero. The program prints 6.

## Trace: A = 17, B = 29

| Iteration | A | B | A % B | Updated pair |
|---:|---:|---:|---:|---|
| Start | 17 | 29 | — | (17, 29) |
| 1 | 17 | 29 | 17 | (29, 17) |
| 2 | 29 | 17 | 12 | (17, 12) |
| 3 | 17 | 12 | 5 | (12, 5) |
| 4 | 12 | 5 | 2 | (5, 2) |
| 5 | 5 | 2 | 1 | (2, 1) |
| 6 | 2 | 1 | 0 | (1, 0) |

The final non-zero value is 1, so the inputs are coprime.

## Trace: A = 25, B = 25

The first remainder is 25 % 25 = 0. The pair becomes (25, 0), so the answer is 25.
