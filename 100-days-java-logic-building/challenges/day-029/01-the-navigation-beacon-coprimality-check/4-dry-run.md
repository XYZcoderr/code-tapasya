# Dry Run — The Navigation Beacon: Coprimality Check

## Trace 1: A = 18, B = 24

Apply the Euclidean algorithm:

| Step | a | b | a % b | Next pair |
|---:|---:|---:|---:|---|
| 1 | 18 | 24 | 18 | (24, 18) |
| 2 | 24 | 18 | 6 | (18, 6) |
| 3 | 18 | 6 | 0 | (6, 0) |

The algorithm stops when b becomes zero. The gcd is 6, so the output is `NOT COPRIME`.

## Trace 2: A = 14, B = 25

- 14 % 25 = 14, so the pair becomes (25, 14).
- 25 % 14 = 11, so the pair becomes (14, 11).
- 14 % 11 = 3, so the pair becomes (11, 3).
- 11 % 3 = 2, so the pair becomes (3, 2).
- 3 % 2 = 1, so the pair becomes (2, 1).
- 2 % 1 = 0, so the pair becomes (1, 0).

The gcd is 1. Output: `COPRIME`.

## Trace 3: A = 17, B = 17

17 % 17 = 0. The algorithm stops with gcd = 17. Equal positive values greater than one are not coprime.
