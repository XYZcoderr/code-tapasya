# Test Cases — The Asteria Observatory's Signal Classification

The tests target every category, exact thresholds, and values immediately around the thresholds.

| Test | Input | Expected Output |
|---:|---|---|
| 1 | `0` | `WEAK` |
| 2 | `1` | `WEAK` |
| 3 | `29` | `WEAK` |
| 4 | `30` | `STABLE` |
| 5 | `31` | `STABLE` |
| 6 | `50` | `STABLE` |
| 7 | `69` | `STABLE` |
| 8 | `70` | `STABLE` |
| 9 | `71` | `STRONG` |
| 10 | `99` | `STRONG` |
| 11 | `100` | `STRONG` |
| 12 | `55` | `STABLE` |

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
