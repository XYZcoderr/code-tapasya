# Test Plan — Orbit Rescue

## Test strategy

The test suite covers:

- Multiple matching pairs.
- Repeated values at different indices.
- No valid pair.
- Negative values.
- Zero values.
- A pair that uses the first and last positions.
- The smallest allowed array.
- A target that requires two equal values.
- Ensuring all pairs are printed, not just the first.

## Test cases

| Test | Input | Expected output | Purpose |
|---:|---|---|---|
| 1 | `6 10` then `2 8 4 6 5 5` | `0 1` / `2 3` / `4 5` | Main example; multiple matches |
| 2 | `5 8` then `4 4 4 4 4` | `0 1`, `0 2`, `0 3`, `0 4`, `1 2`, `1 3`, `1 4`, `2 3`, `2 4`, `3 4` | Every pair is valid; duplicates must remain |
| 3 | `5 7` then `1 2 3 4 5` | `1 4` / `2 3` | Exactly one pair |
| 4 | `4 100` then `-10 0 20 30` | `-1` | No matching pair |
| 5 | `4 0` then `-3 -1 1 3` | `0 3` / `1 2` | Negative and positive values |
| 6 | `4 5` then `0 0 5 5` | `0 2` / `0 3` / `1 2` / `1 3` | Zero and repeated values |
| 7 | `2 14` then `7 7` | `0 1` | Smallest array; equal values |
| 8 | `3 100` then `10 20 90` | `0 2` | First and last positions |
| 9 | `3 -10` then `-4 -6 1` | `0 1` | Negative target |
| 10 | `4 3` then `1 2 0 3` | `0 1` / `2 3` | Several pairs and order |

## Test case notes

- Test 2 verifies that duplicate values are not skipped. There are `5 * 4 / 2 = 10` distinct index pairs.
- Test 5 verifies that negative values can participate in a valid sum.
- Test 6 verifies that zero is an ordinary valid array value.
- Test 10 verifies discovery order: outer index first, then inner index.

## Compilation

```bash
javac Main.java
```

## Execution

```bash
java Main
```

Enter the first line as `N T`, then enter the array values on the next line.

## Manual verification checklist

- Compare every output pair with the original array indices.
- Confirm the two indices differ.
- Confirm the first index is smaller.
- Confirm the selected values sum to the target.
- Confirm no valid pair is missing.
- Confirm no pair appears twice.
