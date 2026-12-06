# Dry run — The Odometer Rewind

## Example 1: Input `48270`

| Step | Current number | Extracted digit | Reversed result |
|---:|---:|---:|---:|
| 1 | 48270 | 0 | 0 |
| 2 | 4827 | 7 | 7 |
| 3 | 482 | 2 | 72 |
| 4 | 48 | 8 | 728 |
| 5 | 4 | 4 | 7284 |

The working number becomes zero. Output: `7284`.

## Example 2: Input `-350`

| Step | Current number | Extracted digit | Reversed result |
|---:|---:|---:|---:|
| 1 | -350 | 0 | 0 |
| 2 | -35 | -5 | -5 |
| 3 | -3 | -3 | -53 |

Output: `-53`. The sign is preserved by the signed remainder values.

## Example 3: Input `1200`

| Step | Current number | Extracted digit | Reversed result |
|---:|---:|---:|---:|
| 1 | 1200 | 0 | 0 |
| 2 | 120 | 0 | 0 |
| 3 | 12 | 2 | 2 |
| 4 | 1 | 1 | 21 |

Output: `21`. The two zeroes become leading zeroes in the reversed representation and are not retained by an integer.

## What to observe

- Extract before removing.
- Shift the result left before appending.
- The number of iterations equals the number of digits.
- Overflow must be checked before the append operation.
