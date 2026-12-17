# Dry Run — The Lighthouse Ledger: Perfect Number Audit

The following traces show how proper-divisor contributions are collected and how the final classification is made.

## Trace 1: N = 28

The divisor pairs are (1, 28), (2, 14), and (4, 7).

| Candidate | Divides 28? | Paired divisor | Values added | Running sum |
|---:|---|---:|---|---:|
| 1 | Yes | 28 | 1; 28 is excluded | 1 |
| 2 | Yes | 14 | 2 and 14 | 17 |
| 3 | No | — | — | 17 |
| 4 | Yes | 7 | 4 and 7 | 28 |
| 5 | Search ends because 5 > 28 / 5 | — | — | 28 |

The final sum is 28, equal to N. Output: `PERFECT`.

## Trace 2: N = 12

The divisor pairs are (1, 12), (2, 6), and (3, 4).

- Add 1; exclude 12.
- Add 2 and 6.
- Add 3 and 4.

The sum is 1 + 2 + 6 + 3 + 4 = 16. Since 16 is not 12, output: `NOT PERFECT`.

## Trace 3: N = 36 — square-root pair

The divisor pair for candidate 6 is (6, 6). The first member is added, but the paired member is not added again because both values are equal. This prevents double counting. The proper-divisor sum is 55, so 36 is not perfect.

## Trace 4: N = 1

The candidate loop checks divisor 1, but 1 is not strictly smaller than N. No value is added. The sum is zero, so the output is `NOT PERFECT`.
