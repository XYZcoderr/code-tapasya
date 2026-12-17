# Dry Run — The Planetarium's Armstrong Discovery Range

## Trace 1: L = 100, R = 500

The outer loop tests each integer from 100 through 500.

Selected candidates:

| Candidate | Digit count | Digit-power sum | Result |
|---:|---:|---:|---|
| 100 | 3 | 1³ + 0³ + 0³ = 1 | Reject |
| 153 | 3 | 1 + 125 + 27 = 153 | Accept |
| 370 | 3 | 27 + 343 + 0 = 370 | Accept |
| 371 | 3 | 27 + 343 + 1 = 371 | Accept |
| 407 | 3 | 64 + 0 + 343 = 407 | Accept |
| 500 | 3 | 125 | Reject |

All other candidates in the interval are evaluated by the same rule. The program prints `153 370 371 407`.

## Trace 2: L = 150, R = 153

The loop checks 150, 151, 152, and 153. Only 153 satisfies the condition. Because the upper endpoint is included, the output is `153`.

## Trace 3: L = 154, R = 369

The interval starts after 153 and ends before 370. No candidate satisfies the condition, so the program prints `NONE`.

## Trace 4: L = 0, R = 9

Every candidate is a single digit. For every digit d, its digit count is one and d¹ = d. Therefore the output is `0 1 2 3 4 5 6 7 8 9`.
