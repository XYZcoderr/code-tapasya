# Test Cases — The Championship Scoreboard

The test cases below cover ordinary inputs, equality, negative values, zero, ties, and constraint boundaries.

| Test | Input | Expected Output |
|---:|---|---|
| 1 | `92 85 78` | `92<br>1` |
| 2 | `76 91 91` | `91<br>2` |
| 3 | `88 88 88` | `88<br>3` |
| 4 | `-5 -2 -9` | `-2<br>1` |
| 5 | `4 9 2` | `9<br>1` |
| 6 | `9 4 9` | `9<br>2` |
| 7 | `4 9 9` | `9<br>2` |
| 8 | `0 0 -1` | `0<br>2` |
| 9 | `-1 -1 -1` | `-1<br>3` |
| 10 | `1000000000 999999999 1000000000` | `1000000000<br>2` |
| 11 | `-1000000000 -999999999 -1000000000` | `-999999999<br>1` |
| 12 | `5 6 7` | `7<br>1` |

## Validation Checklist

- [ ] All provided examples pass.
- [ ] Equal values are handled correctly.
- [ ] Negative values are handled correctly.
- [ ] Zero is handled correctly where applicable.
- [ ] Minimum and maximum constraint values are handled.
- [ ] Output spelling, capitalization, and line structure are exact.

## Testing Principle

A useful test suite does not merely repeat the examples. It targets distinct logical cases. In comparison problems, equality and ties deserve explicit tests because they are frequent sources of incorrect solutions.
