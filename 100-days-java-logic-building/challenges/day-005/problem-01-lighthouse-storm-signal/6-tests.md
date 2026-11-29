# Test Cases — The Lighthouse's Storm-Signal Console

These cases are designed to test the policy, not merely repeat the examples.

| Test | Input | Expected Output |
|---:|---|---|
| 1 | `1 1 0 0` | `ACTIVATE` |
| 2 | `1 0 1 0` | `ACTIVATE` |
| 3 | `1 1 1 0` | `ACTIVATE` |
| 4 | `1 0 0 0` | `STANDBY` |
| 5 | `0 1 0 0` | `STANDBY` |
| 6 | `0 0 1 0` | `STANDBY` |
| 7 | `0 1 1 0` | `STANDBY` |
| 8 | `1 1 0 1` | `STANDBY` |
| 9 | `1 0 1 1` | `STANDBY` |
| 10 | `1 1 1 1` | `STANDBY` |
| 11 | `0 0 0 1` | `STANDBY` |
| 12 | `0 0 0 0` | `STANDBY` |
| 13 | `0 1 0 1` | `STANDBY` |
| 14 | `0 0 1 1` | `STANDBY` |
| 15 | `1 0 0 1` | `STANDBY` |
| 16 | `1 1 0 0` | `ACTIVATE` |

## Coverage Checklist

- [ ] Every input flag is interpreted correctly (`0` as false and `1` as true).
- [ ] Every required AND condition is tested with a missing requirement.
- [ ] Every OR alternative is tested independently.
- [ ] NOT or blocking conditions are tested both active and inactive.
- [ ] Parenthesized groups are evaluated correctly.
- [ ] Exact output words and capitalization are preserved.

## Testing Principle

Boolean bugs often survive ordinary happy-path testing. Test each logical route independently, then test the conditions that must block all routes. For a small number of Boolean inputs, exhaustive testing of every combination is also practical.
