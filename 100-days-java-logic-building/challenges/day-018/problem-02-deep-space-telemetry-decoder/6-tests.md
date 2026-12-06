# Test cases — The Deep-Space Telemetry Decoder

Run each input independently.

| Test | Input | Expected output | Purpose |
|---:|---:|---:|---|
| 1 | `-80406` | `5` | General digit-count case |
| 2 | `0` | `1` | Zero special case |
| 3 | `-6` | `1` | General digit-count case |
| 4 | `900000` | `6` | General digit-count case |
| 5 | `1000000000` | `10` | Ten-digit positive value |
| 6 | `2147483647` | `10` | Maximum Java int boundary |
| 7 | `-2147483648` | `10` | Minimum Java int boundary |
| 8 | `42` | `2` | General digit-count case |

## Validation checklist

- [ ] Zero returns one.
- [ ] The sign is excluded.
- [ ] Internal zeroes are counted.
- [ ] Single-digit positive and negative values return one.
- [ ] Both Java `int` boundaries are handled.
- [ ] Every nonzero loop iteration makes progress.

## Arithmetic-only restriction audit

The solution uses no string conversion, parsing, character array, or absolute-value conversion. It inspects and reduces the value using integer arithmetic only.
