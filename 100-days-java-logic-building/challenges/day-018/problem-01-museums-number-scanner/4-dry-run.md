# Dry run — The Museum's Number Scanner

## Input `5082`

| Iteration | Current value | After division by 10 | Count |
|---:|---:|---:|---:|
| 1 | `5082` | `508` | 1 |
| 2 | `508` | `50` | 2 |
| 3 | `50` | `5` | 3 |
| 4 | `5` | `0` | 4 |

**Output:** `4`

## Input `-730`

| Iteration | Current value | After division by 10 | Count |
|---:|---:|---:|---:|
| 1 | `-730` | `-73` | 1 |
| 2 | `-73` | `-7` | 2 |
| 3 | `-7` | `0` | 3 |

**Output:** `3`

## Zero case

Input `0` skips the loop, so the algorithm prints `1` through its explicit zero check.

## What to observe

- Every division removes one digit.
- The count increases exactly once per removal.
- Negative values approach zero under Java integer division.
- No sign character is processed.
