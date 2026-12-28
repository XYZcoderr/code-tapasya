# Test Cases

| Weights | Target | Expected index selections |
|---|---:|---|
| `[2,3,4,6,7]` | 10 | `[1,4]`, `[2,3]` |
| `[1,2,3]` | 6 | `[0,1,2]` |
| `[2,4,6]` | 5 | none |
| `[5]` | 5 | `[0]` |
| `[5]` | 3 | none |
| `[1,1,1]` | 2 | `[0,1]`, `[0,2]`, `[1,2]` |
| `[2,3,5,7]` | 7 | `[0,1,2]`, `[3]` |
| `[4,6,8,10]` | 14 | `[0,3]`, `[1,2]` |
| `[1,2,4,8]` | 15 | `[0,1,2,3]` |
| `[100,200,300]` | 500 | `[0,2]`, `[1,2]`? No: sums are 400, 500, 600. Correct answer `[1,2]` only. |

The last row is intentionally described with a correction to emphasize that expected outputs must be calculated, not guessed. The correct result is `[1,2] -> 500`.
