# Test Cases — The Clockwork Citadel's Three-Gate Protocol

These cases are designed to test the policy, not merely repeat the examples.

| Test | Input | Expected Output |
|---:|---|---|
| 1 | `1 1 0 0 0` | `UNLOCK` |
| 2 | `0 0 1 1 0` | `UNLOCK` |
| 3 | `1 0 1 1 0` | `UNLOCK` |
| 4 | `0 1 0 0 0` | `REMAIN_LOCKED` |
| 5 | `1 0 0 0 0` | `REMAIN_LOCKED` |
| 6 | `0 0 1 0 0` | `REMAIN_LOCKED` |
| 7 | `0 0 0 1 0` | `REMAIN_LOCKED` |
| 8 | `1 1 0 0 1` | `REMAIN_LOCKED` |
| 9 | `0 0 1 1 1` | `REMAIN_LOCKED` |
| 10 | `1 1 1 1 1` | `REMAIN_LOCKED` |
| 11 | `1 0 1 0 0` | `REMAIN_LOCKED` |
| 12 | `0 1 0 1 0` | `REMAIN_LOCKED` |
| 13 | `1 1 0 1 0` | `UNLOCK` |
| 14 | `0 1 1 1 0` | `UNLOCK` |
| 15 | `1 0 1 1 0` | `UNLOCK` |
| 16 | `0 0 0 0 0` | `REMAIN_LOCKED` |
| 17 | `1 1 1 0 0` | `UNLOCK` |
| 18 | `0 0 1 1 0` | `UNLOCK` |
| 19 | `1 0 0 1 1` | `REMAIN_LOCKED` |
| 20 | `0 1 1 0 1` | `REMAIN_LOCKED` |

## Coverage Checklist

- [ ] Every input flag is interpreted correctly (`0` as false and `1` as true).
- [ ] Every required AND condition is tested with a missing requirement.
- [ ] Every OR alternative is tested independently.
- [ ] NOT or blocking conditions are tested both active and inactive.
- [ ] Parenthesized groups are evaluated correctly.
- [ ] Exact output words and capitalization are preserved.

## Testing Principle

Boolean bugs often survive ordinary happy-path testing. Test each logical route independently, then test the conditions that must block all routes. For a small number of Boolean inputs, exhaustive testing of every combination is also practical.
