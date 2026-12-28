# Algorithm Walkthrough

## CODES: positional enumeration

For a length of two, the candidate can be written as `10a + b`. For length three it is `100a + 10b + c`. The implementation uses nested loops over decimal positions and rejects candidates that violate the rules.

The maximum candidate count is at most 9,000 for four-digit numbers, so a direct scan is appropriate for this teaching constraint.

### Dry run

`CODES 2 9 3`

- 18: digits are distinct, sum is 9, and 18 is divisible by 3 — accept.
- 27, 36, 45, 54, 63, 72, 81, and 90 also satisfy all four rules.
- 99 has the required digit sum and divisibility, but repeats digit 9 — reject.

The complete output is `18 27 36 45 54 63 72 81 90`.

## PERMUTE: recursive construction

At each position:
1. Iterate over digits in sorted order.
2. Skip a digit already marked as used.
3. Place the digit in the current position.
4. Mark it as used.
5. Recurse to the next position.
6. Unmark it when returning.

### Dry run for digits `[1, 2, 3]`

- Choose 1. Then choose 2, then 3 → 123.
- Undo 3; choose 3 → 132.
- Undo 1. Choose 2, then 1, then 3 → 213.
- Continue until all six permutations are emitted.

## Correctness

For permutations, each recursion level selects one unused digit. Because all input digits are distinct and the used array prevents reuse, every emitted sequence contains each input digit exactly once. Since every unused choice is explored, no permutation is omitted. Sorted choice order yields lexicographic output.
