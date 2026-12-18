# Dry Run — The Deep-Sea Reactor's Largest Prime Core

Follow the changing remainder carefully. The factors already removed and the remaining value always reconstruct the original input.

## Trace: N = 630

Start with `remaining = 630` and `largestPrimeFactor = 1`.

| Candidate | Repeated divisions | Remaining after removal | Largest factor recorded |
|---:|---|---:|---:|
| 2 | 630 / 2 = 315 | 315 | 2 |
| 3 | 315 / 3 = 105; 105 / 3 = 35 | 35 | 3 |
| 4 | Does not divide 35 | 35 | 3 |
| 5 | 35 / 5 = 7 | 7 | 5 |

The loop ends because candidate 6 is greater than 7 / 6 using integer division. The leftover 7 is prime and is larger than 5, so it replaces the answer. The program prints `7`.

## Trace: N = 72

- Remove 2 repeatedly: 72 → 36 → 18 → 9. Record 2.
- Candidate 3 divides 9 repeatedly: 9 → 3 → 1. Record 3.
- No leftover greater than one remains.
- Print `3`.

## Trace: N = 97

No candidate divisor is found before the square-root boundary. The leftover remains 97, which is prime. It is assigned to `largestPrimeFactor` and printed.

## Trace: N = 2147483646

The algorithm removes 2 first, leaving 1073741823. It then strips smaller prime factors from the remainder. The final remaining prime factor is the largest one; the complete result is verified by the program's test case.
