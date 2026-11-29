# Test Cases — The Skyrail Courier Guild's Cargo Insurance

The test cases target every threshold, ordinary values within bands, and input limits.

| Test | Input | Expected Output |
|---:|---|---|
| 1 | `1` | `12` |
| 2 | `7` | `12` |
| 3 | `10` | `12` |
| 4 | `11` | `30` |
| 5 | `25` | `30` |
| 6 | `50` | `30` |
| 7 | `51` | `65` |
| 8 | `100` | `65` |
| 9 | `1000000` | `65` |
| 10 | `9` | `12` |
| 11 | `49` | `30` |
| 12 | `52` | `65` |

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
