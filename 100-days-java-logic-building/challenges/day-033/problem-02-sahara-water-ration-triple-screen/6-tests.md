# Test Plan — Sahara Water Ledger

## Test strategy

The tests cover:

- Multiple triples.
- Duplicate values at different positions.
- Negative values and zero.
- No matching triple.
- Exact target matches.
- Cases where bounds can prune.
- Original index preservation after sorting.
- Lexicographic output ordering.
- Cases with all values equal.

## Test cases

| Test | Input | Expected output | Purpose |
|---:|---|---|---|
| 1 | `7 12` then `2 4 6 1 5 7 3` | `0 1 2` / `0 5 6` / `1 3 5` / `2 3 4` | Main example |
| 2 | `5 9` then `3 3 3 3 3` | All ten increasing triples | Preserve duplicate-value index combinations |
| 3 | `5 100` then `10 20 30 40 50` | `0 3 4` / `1 2 4` | Lower-bound pruning |
| 4 | `4 0` then `-5 -1 2 4` | `-1` | Negative values and no solution |
| 5 | `3 6` then `1 2 3` | `0 1 2` | Minimum input size |
| 6 | `4 6` then `0 1 2 3` | `0 2 3` | Exact match after sorting |
| 7 | `5 3` then `-2 -1 0 1 2` | `2 3 4` | Negative and positive values |
| 8 | `4 100` then `1 2 3 4` | `-1` | Upper-bound infeasibility |
| 9 | `6 0` then `-3 -2 -1 1 2 3` | `0 3 4` / `1 2 5` | Several zero-sum triples |
| 10 | `5 6` then `2 2 2 2 2` | `0 1 2` / `0 1 3` / `0 1 4` / `0 2 3` / `0 2 4` / `0 3 4` / `1 2 3` / `1 2 4` / `1 3 4` / `2 3 4` | All physical triples remain distinct |

## Test case notes

- Test 1 verifies that sorting does not corrupt original indices.
- Test 2 verifies that equal values at different positions remain distinct answers.
- Test 3 verifies that a lower bound can reject the search.
- Test 8 verifies that an upper bound can reject a fixed first value.
- Test 9 exercises multiple negative and positive values.
- Test 10 verifies the maximum number of position triples for five elements.

## Compilation

```bash
javac Main.java
```

## Execution

```bash
java Main
```

## Manual verification checklist

- Confirm every printed index refers to the original input.
- Confirm each triple has strictly increasing indices.
- Confirm the selected values sum to the target.
- Confirm every valid triple is present.
- Confirm no triple appears twice.
- Confirm final output is lexicographically ordered.
