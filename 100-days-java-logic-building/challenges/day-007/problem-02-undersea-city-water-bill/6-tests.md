# Test Cases — The Undersea City's Water Conservation Bill

The test cases target every threshold, ordinary values within bands, and input limits.

| Test | Input | Expected Output |
|---:|---|---|
| 1 | `0` | `0` |
| 2 | `1` | `2` |
| 3 | `50` | `100` |
| 4 | `99` | `198` |
| 5 | `100` | `200` |
| 6 | `101` | `203` |
| 7 | `150` | `350` |
| 8 | `199` | `497` |
| 9 | `200` | `500` |
| 10 | `201` | `505` |
| 11 | `250` | `750` |
| 12 | `100000` | `499500` |

## Coverage Checklist

- [ ] Minimum allowed input.
- [ ] Values immediately below each threshold.
- [ ] Values exactly at each threshold.
- [ ] Values immediately above each threshold.
- [ ] At least one ordinary value in each category or band.
- [ ] Maximum allowed input.
- [ ] Progressive calculations include all completed lower bands.
- [ ] Output is exact and contains no additional text.

## Testing Principle

Threshold-based logic should be tested around every boundary. For progressive calculations, verify the subtotal at each threshold before testing values above it. This makes arithmetic mistakes much easier to locate.
