# Test Cases — The Twin Engines' Performance Trial

The test cases below cover ordinary inputs, equality, negative values, zero, ties, and constraint boundaries.

| Test | Input | Expected Output |
|---:|---|---|
| 1 | `18 12` | `ENGINE_A` |
| 2 | `7 15` | `ENGINE_B` |
| 3 | `9 9` | `TIE` |
| 4 | `-4 -9` | `ENGINE_A` |
| 5 | `-9 -4` | `ENGINE_B` |
| 6 | `0 0` | `TIE` |
| 7 | `0 -1` | `ENGINE_A` |
| 8 | `-1 0` | `ENGINE_B` |
| 9 | `1000000000 -1000000000` | `ENGINE_A` |
| 10 | `-1000000000 1000000000` | `ENGINE_B` |
| 11 | `1 2` | `ENGINE_B` |
| 12 | `2 1` | `ENGINE_A` |

## Validation Checklist

- [ ] All provided examples pass.
- [ ] Equal values are handled correctly.
- [ ] Negative values are handled correctly.
- [ ] Zero is handled correctly where applicable.
- [ ] Minimum and maximum constraint values are handled.
- [ ] Output spelling, capitalization, and line structure are exact.

## Testing Principle

A useful test suite does not merely repeat the examples. It targets distinct logical cases. In comparison problems, equality and ties deserve explicit tests because they are frequent sources of incorrect solutions.
