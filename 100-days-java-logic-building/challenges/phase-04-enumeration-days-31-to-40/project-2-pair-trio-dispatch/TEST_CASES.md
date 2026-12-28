# Test Cases

## PAIR mode

| Input weights | Target | Expected index pairs |
|---|---:|---|
| `[2,8,4,6,5]` | 10 | `(0,1)`, `(2,3)` |
| `[4,4,7]` | 8 | `(0,1)` |
| `[1,2,3,4]` | 20 | none |
| `[-2,5,7,0]` | 5 | `(0,2)`, `(1,3)` |
| `[5,5,5]` | 10 | `(0,1)`, `(0,2)`, `(1,2)` |

## TRIO mode

| Input weights | Target | Expected |
|---|---:|---|
| `[1,4,5,3,6,7]` | 12 | every increasing triple summing to 12 |
| `[0,0,0,0]` | 0 | all four choose three = 4 triples |
| `[1,2,3]` | 6 | `(0,1,2)` |
| `[1,2,3]` | 7 | none |
| `[-1,0,1,2]` | 2 | every increasing triple summing to 2 |

Also test invalid mode, N less than 1, and values at the permitted boundaries.
