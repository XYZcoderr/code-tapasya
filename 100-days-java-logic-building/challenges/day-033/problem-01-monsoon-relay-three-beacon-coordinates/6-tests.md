# Test Plan — Monsoon Relay

## Test strategy

The tests cover:

- Multiple matching triples.
- All values equal.
- No valid triple.
- The smallest valid array size.
- Negative and positive values.
- Zero values.
- Repeated values at different positions.
- Matches involving the first and last positions.
- Multiple answers in nested-loop discovery order.

## Test cases

| Test | Input | Expected output | Purpose |
|---:|---|---|---|
| 1 | `7 12` then `2 4 6 1 5 7 3` | `0 1 2` / `0 5 6` / `1 3 5` / `1 4 6` / `2 3 4` | Main example; all matches |
| 2 | `5 9` then `3 3 3 3 3` | All ten increasing triples | Repeated values at distinct positions |
| 3 | `4 100` then `10 20 30 40` | `-1` | No matching triple |
| 4 | `3 6` then `1 2 3` | `0 1 2` | Minimum input size |
| 5 | `4 0` then `-3 1 2 0` | `0 1 2` | Negative, zero and positive values |
| 6 | `5 6` then `0 0 0 3 3` | `0 1 3` / `0 1 4` / `0 2 3` / `0 2 4` / `1 2 3` / `1 2 4` | Repeated zeroes and threes |
| 7 | `4 9` then `1 2 3 4` | `1 2 3` | First and last positions |
| 8 | `5 -6` then `-4 -3 -2 -1 0` | `0 2 4` / `1 2 3` | Negative target |
| 9 | `6 15` then `1 2 3 4 5 6` | `0 4 5` / `1 3 5` / `2 3 4` | Several distinct triples |
| 10 | `3 100` then `50 50 0` | `0 1 2` | Repeated values do not guarantee target |

## Test-case notes

- Test 2 has exactly `5 choose 3 = 10` possible triples, and every one is valid.
- Test 5 verifies that negative values and zero are ordinary candidates.
- Test 6 verifies that repeated values at different positions must not be collapsed.
- Test 9 verifies that all matches are printed in increasing index order.

## Compilation

```bash
javac Main.java
```

## Execution

```bash
java Main
```

Enter `N T` on the first line, followed by the array values.

## Manual verification checklist

- Every output line contains exactly three indices.
- The indices are strictly increasing.
- All indices are within the array bounds.
- The selected values sum to the target.
- No valid triple is missing.
- No triple is repeated.
