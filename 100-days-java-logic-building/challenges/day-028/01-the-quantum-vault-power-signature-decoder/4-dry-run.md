# Dry Run

## Trace: A = 2, B = 10, M = 1000

Start with result = 1 and base = 2.

| Iteration | Result before | Base | Result after multiplication modulo 1000 |
|---:|---:|---:|---:|
| 1 | 1 | 2 | 2 |
| 2 | 2 | 2 | 4 |
| 3 | 4 | 2 | 8 |
| 4 | 8 | 2 | 16 |
| 5 | 16 | 2 | 32 |
| 6 | 32 | 2 | 64 |
| 7 | 64 | 2 | 128 |
| 8 | 128 | 2 | 256 |
| 9 | 256 | 2 | 512 |
| 10 | 512 | 2 | 24 |

The answer is 24.

## Trace: A = 10, B = 3, M = 6

The reduced base is 4. The result evolves as 1 → 4 → 4 → 4. Output: `4`.

## Trace: exponent zero

For 7 0 13, the loop is skipped and the initial result 1 modulo 13 is returned.
