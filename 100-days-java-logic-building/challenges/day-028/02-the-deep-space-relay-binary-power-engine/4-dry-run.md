# Dry Run

## Trace: A = 3, B = 13, M = 17

13 is 1101 in binary, representing 8 + 4 + 1.

| Iteration | Exponent | Odd? | Result after optional multiplication | Base after squaring | New exponent |
|---:|---:|---|---:|---:|---:|
| 1 | 13 | Yes | 3 | 9 | 6 |
| 2 | 6 | No | 3 | 13 | 3 |
| 3 | 3 | Yes | 5 | 16 | 1 |
| 4 | 1 | Yes | 12 | 1 | 0 |

The final answer is 12.

## Trace: A = 2, B = 10, M = 1000

| Iteration | Exponent | Odd? | Result | Squared base modulo 1000 | New exponent |
|---:|---:|---|---:|---:|---:|
| 1 | 10 | No | 1 | 4 | 5 |
| 2 | 5 | Yes | 4 | 16 | 2 |
| 3 | 2 | No | 4 | 256 | 1 |
| 4 | 1 | Yes | 24 | 536 | 0 |

The final answer is 24.

## Why odd exponents multiply first

An odd exponent can be written as 2q + 1. One factor of the current base is therefore unpaired and must be included in result before the remaining exponent is halved.
