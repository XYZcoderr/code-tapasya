# Test Cases — The Satellite's Signal Stabilizer

| Test | Input | Expected output | Transformation |
|---:|---:|---:|---|
| 1 | `0` | `0` | Already one digit |
| 2 | `1` | `1` | Already one digit |
| 3 | `9` | `9` | Already one digit |
| 4 | `10` | `1` | `10 -> 1` |
| 5 | `99` | `9` | `99 -> 18 -> 9` |
| 6 | `100` | `1` | `100 -> 1` |
| 7 | `456` | `6` | `456 -> 15 -> 6` |
| 8 | `9875` | `2` | `9875 -> 29 -> 11 -> 2` |
| 9 | `1999` | `1` | `1999 -> 28 -> 10 -> 1` |
| 10 | `2147483647` | `1` | `2147483647 -> 46 -> 10 -> 1` |

## Additional correctness checks

1. The output must always be between zero and nine inclusive.
2. A single-digit input must be printed unchanged.
3. Zero must produce zero without entering either loop.
4. Every digit-sum pass must start with `sum = 0`.
5. The inner loop must process all digits of the current value.
6. The outer loop must continue when the current value is exactly 10.
7. The implementation must use arithmetic digit extraction, not string conversion.

## Maximum-input verification

For the maximum Java `int`:

```text
2147483647
```

First pass:

`2 + 1 + 4 + 7 + 4 + 8 + 3 + 6 + 4 + 7 = 46`

Second pass:

`4 + 6 = 10`

Third pass:

`1 + 0 = 1`

Expected output:

```text
1
```
