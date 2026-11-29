# Test Cases — The Kingdom of Veloria's Citizen Records

The tests target every category, exact thresholds, and values immediately around the thresholds.

| Test | Input | Expected Output |
|---:|---|---|
| 1 | `0` | `CHILD` |
| 2 | `1` | `CHILD` |
| 3 | `12` | `CHILD` |
| 4 | `13` | `TEENAGER` |
| 5 | `14` | `TEENAGER` |
| 6 | `19` | `TEENAGER` |
| 7 | `20` | `ADULT` |
| 8 | `21` | `ADULT` |
| 9 | `42` | `ADULT` |
| 10 | `59` | `ADULT` |
| 11 | `60` | `ELDER` |
| 12 | `61` | `ELDER` |
| 13 | `119` | `ELDER` |
| 14 | `120` | `ELDER` |
| 15 | `10` | `CHILD` |
| 16 | `25` | `ADULT` |

## Coverage Checklist

- [ ] Minimum valid input.
- [ ] At least one ordinary value in every category.
- [ ] Value immediately below every threshold.
- [ ] Value exactly at every threshold.
- [ ] Value immediately above every threshold.
- [ ] Maximum valid input.
- [ ] Every valid input maps to exactly one category.
- [ ] Output spelling and capitalization are exact.

## Testing Principle

A classification test suite should validate the partition, not just sample a few values. Exact thresholds and their neighboring values are the most important tests for detecting gaps and overlaps.
