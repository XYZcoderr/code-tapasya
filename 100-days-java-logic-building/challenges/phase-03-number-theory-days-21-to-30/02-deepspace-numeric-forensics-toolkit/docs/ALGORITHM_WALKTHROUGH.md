# Algorithm Walkthrough — DeepSpace Numeric Forensics

## Digit extraction

For a positive integer N:
- `N % 10` returns the final decimal digit.
- `N / 10` removes that digit using integer division.

Example: 5832
- Extract 2; remaining number 583.
- Extract 3; remaining number 58.
- Extract 8; remaining number 5.
- Extract 5; remaining number 0.

## Digit count

Repeat division by ten and increment a counter. Handle zero separately because the loop would otherwise execute zero times even though zero has one digit.

## Digit sum

Repeat extraction and add each extracted digit.

For 5832: 2 + 3 + 8 + 5 = 18.

## Reverse

Start with reversed = 0. For each extracted digit d:

`reversed = reversed * 10 + d`

For 5832:
- 0 × 10 + 2 = 2
- 2 × 10 + 3 = 23
- 23 × 10 + 8 = 238
- 238 × 10 + 5 = 2385

## Palindrome

A non-negative number is a palindrome when its magnitude equals its reversed magnitude.

## Repeated digit sum

For 987:
- 9 + 8 + 7 = 24
- 2 + 4 = 6
- Stop because 6 is one digit.

## Dry-run table for 5832

| Iteration | Current number | Last digit | Updated sum | Remaining |
|---:|---:|---:|---:|---:|
| 1 | 5832 | 2 | 2 | 583 |
| 2 | 583 | 3 | 5 | 58 |
| 3 | 58 | 8 | 13 | 5 |
| 4 | 5 | 5 | 18 | 0 |

## Complexity

For D decimal digits:
- Count: O(D)
- Sum: O(D)
- Reverse: O(D)
- Repeated digit sum: O(D) for a bounded 32-bit input
- Auxiliary space: O(1)
