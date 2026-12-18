# Dry Run — The Museum of Self-Describing Numbers

## Trace 1: N = 153

The number has three digits, so every digit is raised to power 3.

| Step | Remaining before extraction | Extracted digit | Digit cube | Running sum |
|---:|---:|---:|---:|---:|
| 1 | 153 | 3 | 27 | 27 |
| 2 | 15 | 5 | 125 | 152 |
| 3 | 1 | 1 | 1 | 153 |

The original input is 153 and the accumulated sum is 153. Output: `ARMSTRONG`.

## Trace 2: N = 123

The digit count is three.

- 3³ = 27; sum becomes 27.
- 2³ = 8; sum becomes 35.
- 1³ = 1; sum becomes 36.

The sum is 36, not 123. Output: `NOT ARMSTRONG`.

## Trace 3: N = 9474

The digit count is four, not three.

- 4⁴ = 256.
- 7⁴ = 2401; running sum becomes 2657.
- 4⁴ = 256; running sum becomes 2913.
- 9⁴ = 6561; final sum becomes 9474.

Output: `ARMSTRONG`.

## Trace 4: N = 0

The digit-count helper returns 1. There are no positive digits to extract, so the sum remains 0. The sum equals the original input. Output: `ARMSTRONG`.
