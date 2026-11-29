# Test Cases — The Midnight Museum's Entry Window

The tests deliberately target the lower and upper boundaries, nearby values, and narrow intervals.

| Test | Input | Expected Output |
|---:|---|---|
| 1 | `540 540 600` | `ADMIT` |
| 2 | `599 540 600` | `ADMIT` |
| 3 | `600 540 600` | `WAIT` |
| 4 | `539 540 600` | `WAIT` |
| 5 | `720 600 780` | `ADMIT` |
| 6 | `600 600 780` | `ADMIT` |
| 7 | `779 600 780` | `ADMIT` |
| 8 | `780 600 780` | `WAIT` |
| 9 | `0 0 1` | `ADMIT` |
| 10 | `1 0 1` | `WAIT` |
| 11 | `1438 1400 1439` | `ADMIT` |
| 12 | `1439 1400 1439` | `WAIT` |
| 13 | `100 100 101` | `ADMIT` |
| 14 | `99 100 101` | `WAIT` |
| 15 | `101 100 101` | `WAIT` |
| 16 | `700 600 700` | `WAIT` |
| 17 | `601 600 700` | `ADMIT` |
| 18 | `699 600 700` | `ADMIT` |

## Coverage Checklist

- [ ] Value below the lower boundary.
- [ ] Value exactly at the lower boundary.
- [ ] Value just above the lower boundary.
- [ ] A value strictly inside the interval.
- [ ] Value just below the upper boundary.
- [ ] Value exactly at the upper boundary.
- [ ] Value above the upper boundary.
- [ ] Narrowest valid interval covered where applicable.
- [ ] Exact output spelling and capitalization preserved.

## Testing Principle

Boundary-value testing is intentional, not random. The values immediately around a boundary are often more revealing than many ordinary values far away from it.
