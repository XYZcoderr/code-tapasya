# Test Cases

| Input | Expected result | Purpose |
|---|---|---|
| `1 30 5` | `5 25` | Standard sample |
| `10 20 6` | No qualifying readings | All multiples fail |
| `7 7 1` | `7` | Single-element interval |
| `1 1 2` | No qualifying readings | Lower and upper bound equal |
| `-10 10 5` | `-5 5` | Negative values and zero rejection |
| `0 0 1` | No qualifying readings | Zero is divisible by 2 and 3 |
| `1 20 1` | `1 5 7 11 13 17 19` | K equals one |
| `1 10 10` | No qualifying readings | Only candidate 10 fails |
| `-8 -1 5` | `-5` | Entirely negative interval |
| `1 100 7` | `7 35 49 77 91` | Wider interval |

Invalid input checks: `L > R` and `K <= 0` must be rejected with `Invalid input`.
