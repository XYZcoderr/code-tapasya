# Dry Run — The Asteroid Belt: Early-Elimination Radar

## Trace: L = 1, R = 20, K = 7

The filter skips multiples of 2 or 3 except 2 and 3.

| Candidate | Filter action | Exact check | Counted? | Running count |
|---:|---|---|---|---:|
| 1 | Full check | Not prime | No | 0 |
| 2 | Preserve exception | Prime; gcd = 1 | Yes | 1 |
| 3 | Preserve exception | Prime; gcd = 1 | Yes | 2 |
| 4 | Skip | Divisible by 2 | No | 2 |
| 5 | Full check | Prime; gcd = 1 | Yes | 3 |
| 6 | Skip | Divisible by 2 and 3 | No | 3 |
| 7 | Full check | Prime; gcd = 7 | No | 3 |
| 8 | Skip | Divisible by 2 | No | 3 |
| 9 | Skip | Divisible by 3 | No | 3 |
| 10 | Skip | Divisible by 2 | No | 3 |
| 11 | Full check | Prime; gcd = 1 | Yes | 4 |
| 12 | Skip | Divisible by 2 and 3 | No | 4 |
| 13 | Full check | Prime; gcd = 1 | Yes | 5 |
| 14 | Skip | Divisible by 2 | No | 5 |
| 15 | Skip | Divisible by 3 | No | 5 |
| 16 | Skip | Divisible by 2 | No | 5 |
| 17 | Full check | Prime; gcd = 1 | Yes | 6 |
| 18 | Skip | Divisible by 2 and 3 | No | 6 |
| 19 | Full check | Prime; gcd = 1 | Yes | 7 |
| 20 | Skip | Divisible by 2 | No | 7 |

Output: `7`.

A number such as 25 survives the filter because it is divisible by neither 2 nor 3. It must still undergo the exact primality test, which rejects it.
