# Dry Run — The Underground Tunnel Factor Hunt

This document traces the algorithm at the level of individual decisions. The purpose is to connect the mathematical definition to the loop condition and then to the printed result.

## Trace A: N = 49

49 is composite because 49 = 7 × 7.

| Step | divisor | number / divisor | number % divisor | What happens |
|---:|---:|---:|---:|---|
| 1 | 2 | 24 | 1 | Continue |
| 2 | 3 | 16 | 1 | Continue |
| 3 | 4 | 12 | 1 | Continue |
| 4 | 5 | 9 | 4 | Continue |
| 5 | 6 | 8 | 1 | Continue |
| 6 | 7 | 7 | 0 | A divisor is found |

At divisor 7, the loop condition is still true because 7 ≤ 49 / 7, which is 7. The algorithm therefore checks the square-root boundary instead of skipping it.

The algorithm prints:

```text
COMPOSITE
7 7
```

The reported factors are non-trivial, ordered, and multiply to the input.
## Trace B: N = 29

29 is prime.

| Candidate divisor | 29 / divisor (integer division) | 29 % divisor | Decision |
|---:|---:|---:|---|
| 2 | 14 | 1 | Continue |
| 3 | 9 | 2 | Continue |
| 4 | 7 | 1 | Continue |
| 5 | 5 | 4 | Continue |

After checking 5, the next candidate would be 6. The condition 6 ≤ 29 / 6 is false because integer division gives 4. Therefore the loop ends. No divisor was found, so the algorithm prints `PRIME`.

## Trace C: N = 1

The first condition checks whether N ≤ 1. It is true, so the program prints `NOT PRIME` and returns. The divisor loop is never entered. This is important because 1 does not satisfy the definition of a prime number.

## Trace D: N = 2

The initial check does not reject 2. The divisor condition is 2 ≤ 2 / 2, or 2 ≤ 1, which is false. No divisor is found, so the program prints `PRIME`. This correctly preserves 2 as the only even prime.

## What to observe

- A divisor is a proof of compositeness; one witness is enough.
- Failure to find a divisor is meaningful only after the proven search interval is exhausted.
- The first divisor found by an increasing search is the smallest non-trivial divisor.
- The equality case is essential for perfect squares.
- Early return prevents unnecessary iterations after a decisive result.
