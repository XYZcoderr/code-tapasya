# Dry run — The Deep-Space Telemetry Decoder

## Input `-80406`

| Iteration | Current value | After division by 10 | Count |
|---:|---:|---:|---:|
| 1 | `-80406` | `-8040` | 1 |
| 2 | `-8040` | `-804` | 2 |
| 3 | `-804` | `-80` | 3 |
| 4 | `-80` | `-8` | 4 |
| 5 | `-8` | `0` | 5 |

**Output:** `5`

## Input `-2147483648`

| Iteration | Current value | After division by 10 | Count |
|---:|---:|---:|---:|
| 1 | `-2147483648` | `-214748364` | 1 |
| 2 | `-214748364` | `-21474836` | 2 |
| 3 | `-21474836` | `-2147483` | 3 |
| 4 | `-2147483` | `-214748` | 4 |
| 5 | `-214748` | `-21474` | 5 |
| 6 | `-21474` | `-2147` | 6 |
| 7 | `-2147` | `-214` | 7 |
| 8 | `-214` | `-21` | 8 |
| 9 | `-21` | `-2` | 9 |
| 10 | `-2` | `0` | 10 |

**Output:** `10`

## Zero case

Input `0` skips the loop, so the algorithm prints `1` through its explicit zero check.

## What to observe

- Every division removes one digit.
- The count increases exactly once per removal.
- Negative values approach zero under Java integer division.
- No sign character is processed.
