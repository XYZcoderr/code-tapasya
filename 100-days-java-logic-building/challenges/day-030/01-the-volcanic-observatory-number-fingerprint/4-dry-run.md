# Dry Run — The Volcanic Observatory: Number Fingerprint

## Trace: L = 1, R = 20, K = 6

| Candidate | Prime? | Not perfect? | gcd(candidate, 6) | Counted? | Running count |
|---:|---|---|---:|---|---:|
| 1 | No | — | — | No | 0 |
| 2 | Yes | Yes | 2 | No | 0 |
| 3 | Yes | Yes | 3 | No | 0 |
| 4 | No | — | — | No | 0 |
| 5 | Yes | Yes | 1 | Yes | 1 |
| 6 | No | — | — | No | 1 |
| 7 | Yes | Yes | 1 | Yes | 2 |
| 8 | No | — | — | No | 2 |
| 9 | No | — | — | No | 2 |
| 10 | No | — | — | No | 2 |
| 11 | Yes | Yes | 1 | Yes | 3 |
| 12 | No | — | — | No | 3 |
| 13 | Yes | Yes | 1 | Yes | 4 |
| 14 | No | — | — | No | 4 |
| 15 | No | — | — | No | 4 |
| 16 | No | — | — | No | 4 |
| 17 | Yes | Yes | 1 | Yes | 5 |
| 18 | No | — | — | No | 5 |
| 19 | Yes | Yes | 1 | Yes | 6 |
| 20 | No | — | — | No | 6 |

Output: `6`.

## Divisor-pair trace: perfect-number test for 28

The proper divisors are 1, 2, 4, 7, and 14. Start sum at 1. Divisor 2 pairs with 14; divisor 4 pairs with 7. The total is 28, so 28 is perfect. The square-root bound stops the scan, and 28 itself is never added.
