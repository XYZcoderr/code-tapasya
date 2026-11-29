# Test Cases — The Aurora Rescue Drone's Launch Check

The tests deliberately target the lower and upper boundaries, nearby values, and narrow intervals.

| Test | Input | Expected Output |
|---:|---|---|
| 1 | `35 30 80` | `LAUNCH` |
| 2 | `30 30 80` | `LAUNCH` |
| 3 | `80 30 80` | `LAUNCH` |
| 4 | `29 30 80` | `HOLD` |
| 5 | `81 30 80` | `HOLD` |
| 6 | `0 0 100` | `LAUNCH` |
| 7 | `100 0 100` | `LAUNCH` |
| 8 | `0 1 100` | `HOLD` |
| 9 | `100 0 99` | `HOLD` |
| 10 | `50 50 50` | `LAUNCH` |
| 11 | `49 50 50` | `HOLD` |
| 12 | `51 50 50` | `HOLD` |
| 13 | `1 1 1` | `LAUNCH` |
| 14 | `99 99 100` | `LAUNCH` |
| 15 | `100 99 100` | `LAUNCH` |
| 16 | `0 0 0` | `LAUNCH` |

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
