# Test Cases — The Meteorologist's Digital Tally

The expected outputs below are independently calculated from the decimal digits.

| Test | Input | Expected output | Purpose |
|---:|---:|---:|---|
| 1 | `0` | `0` | Zero boundary case |
| 2 | `1` | `1` | Smallest positive input |
| 3 | `9` | `9` | Largest single digit |
| 4 | `10` | `1` | Trailing zero |
| 5 | `10000` | `1` | Multiple zeroes |
| 6 | `58304` | `20` | Given example |
| 7 | `70009` | `16` | Internal and trailing zeroes |
| 8 | `999` | `27` | Repeated maximum digit |
| 9 | `2147483647` | `46` | Maximum Java `int` |
| 10 | `1000000000` | `1` | Large value with many zeroes |

## Additional reasoning checks

- The answer is always between `0` and `9 × d`, where `d` is the number of digits.
- For the maximum Java `int`, the maximum possible digit sum is at most `90`, so an `int` accumulator is safe.
- Every digit must contribute exactly once.
- A zero digit must be processed but must not change the sum.
- The program must not use string conversion.

## Manual verification examples

`2147483647`:

`2 + 1 + 4 + 7 + 4 + 8 + 3 + 6 + 4 + 7 = 46`

`1000000000`:

`1 + 0 + 0 + 0 + 0 + 0 + 0 + 0 + 0 + 0 = 1`
