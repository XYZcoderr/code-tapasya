# Test Cases

## CODES

| Input | Expected |
|---|---|
| `CODES 2 9 3` | `18 27 36 45 54 63 72 81 90` |
| `CODES 2 1 1` | `10` |
| `CODES 2 0 7` | No valid codes |
| `CODES 1 5 5` | `5` |
| `CODES 2 10 1` | `19 28 37 46 64 73 82 91` |
| `CODES 3 6 2` | all three-digit valid candidates matching the rules |

## PERMUTE

| Input digits | Expected count |
|---|---:|
| `[1]` | 1 |
| `[1,2]` | 2 |
| `[1,2,3]` | 6 |
| `[0,1,2]` | 6 |
| `[1,2,3,4]` | 24 |
| `[0,2,5]` | 6 |

Also test invalid duplicate digits in PERMUTE mode and invalid lengths.
