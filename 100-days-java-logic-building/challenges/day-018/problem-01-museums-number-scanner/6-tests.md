# Test cases — The Museum's Number Scanner

Run each input independently.

| Test | Input | Expected output | Purpose |
|---:|---:|---:|---|
| 1 | `5082` | `4` | General digit-count case |
| 2 | `-730` | `3` | General digit-count case |
| 3 | `0` | `1` | Zero special case |
| 4 | `7` | `1` | Single positive digit |
| 5 | `-9` | `1` | Single negative digit |
| 6 | `100000` | `6` | Internal zeroes |
| 7 | `2147483647` | `10` | Maximum Java int boundary |
| 8 | `-2147483648` | `10` | Minimum Java int boundary |

## Validation checklist

- [ ] Zero returns one.
- [ ] The sign is excluded.
- [ ] Internal zeroes are counted.
- [ ] Single-digit positive and negative values return one.
- [ ] Both Java `int` boundaries are handled.
- [ ] Every nonzero loop iteration makes progress.
