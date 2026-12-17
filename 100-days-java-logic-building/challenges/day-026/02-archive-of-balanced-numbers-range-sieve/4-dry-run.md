# Dry Run — The Archive of Balanced Numbers

The following traces show how proper-divisor contributions are collected and how the final classification is made.

## Trace: L = 1, R = 30

Initially every divisor sum is zero.

Process divisor 1: add 1 to 2, 3, 4, ..., 30.

Process divisor 2: add 2 to 4, 6, 8, ..., 30.

Process divisor 3: add 3 to 6, 9, 12, ..., 30.

Continue in the same way for every divisor up to 15. Each number receives exactly the values that divide it properly.

Selected completed sums:

| Number | Proper divisors | Sum | Perfect? |
|---:|---|---:|---|
| 1 | None | 0 | No |
| 6 | 1, 2, 3 | 6 | Yes |
| 12 | 1, 2, 3, 4, 6 | 16 | No |
| 28 | 1, 2, 4, 7, 14 | 28 | Yes |
| 30 | 1, 2, 3, 5, 6, 10, 15 | 42 | No |

The ascending range scan prints `6 28`.

## Trace: L = 7, R = 27

The sieve still computes all divisor sums through 27. The final scan checks only 7 through 27. The perfect number 6 is below the range, and 28 is above it. No equality is found, so output is `NONE`.

## Trace: L = 1, R = 1

The array has entries for index 0 and index 1. No divisor update adds anything to index 1 because 1 is not a proper divisor of itself. Its sum is zero. The range scan finds no perfect number and prints `NONE`.
