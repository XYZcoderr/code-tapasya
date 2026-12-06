# Test cases — The Odometer Rewind

Run each input independently.

| Test | Input | Expected output | Purpose |
|---:|---:|---:|---|
| 1 | `48270` | `7284` | Positive value with trailing zero |
| 2 | `-350` | `-53` | Negative value with trailing zero |
| 3 | `0` | `0` | Zero |
| 4 | `7` | `7` | Single positive digit |
| 5 | `-9` | `-9` | Single negative digit |
| 6 | `1200` | `21` | Multiple trailing zeroes |
| 7 | `1534236469` | `OVERFLOW` | Positive reversal overflow |
| 8 | `-2147483412` | `-2143847412` | Negative reversal within range |
| 9 | `2147483647` | `OVERFLOW` | Maximum input boundary |
| 10 | `-2147483648` | `OVERFLOW` | Minimum input boundary |

## Validation checklist

- [ ] Zero returns zero.
- [ ] Negative sign is preserved.
- [ ] Trailing zeroes disappear from the integer result.
- [ ] Overflow is checked before arithmetic.
- [ ] Both Java `int` boundaries are tested.
- [ ] Single-digit inputs are unchanged.
