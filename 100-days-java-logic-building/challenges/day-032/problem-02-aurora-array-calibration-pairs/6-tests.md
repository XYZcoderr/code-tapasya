# Test Plan — Aurora Array

## Test strategy

The test suite covers:

- Multiple distinct value pairs.
- Repeated values that would otherwise create duplicate outputs.
- Equal-value pairs with sufficient frequency.
- Equal-value pairs without sufficient frequency.
- Negative values and zero.
- No valid pair.
- Already sorted and reverse-like input arrangements.
- Early-break behavior.
- Correct lexicographic output order.

## Test cases

| Test | Input | Expected output | Purpose |
|---:|---|---|---|
| 1 | `8 10` then `2 8 4 6 4 6 5 5` | `2 8` / `4 6` / `5 5` | Main example; duplicate suppression |
| 2 | `6 8` then `4 4 4 1 7 3` | `1 7` / `4 4` | Repeated first value and equal-value pair |
| 3 | `4 10` then `1 9 2 8` | `1 9` / `2 8` | Two distinct pairs |
| 4 | `3 6` then `1 5 2` | `1 5` | No valid equal-value pair |
| 5 | `4 8` then `4 1 7 2` | `1 7` | Only one occurrence of 4; `(4,4)` invalid |
| 6 | `2 8` then `4 4` | `4 4` | Minimum input with valid equal pair |
| 7 | `4 0` then `-3 -1 1 3` | `-3 3` / `-1 1` | Negative and positive values |
| 8 | `5 100` then `1 2 3 4 5` | `-1` | No matching pair |
| 9 | `5 12` then `6 6 6 6 6` | `6 6` | Many physical pairs, one value pair |
| 10 | `7 9` then `8 1 7 2 6 3 5` | `1 8` / `2 7` / `3 6` / `4 5` is not possible because 4 is absent; expected: `1 8` / `2 7` / `3 6` | Several unique combinations and sorted output |

## Additional edge-case checks

- All values equal, with an even target: only one value pair should be printed if at least two occurrences exist.
- All values equal, with an odd target: no pair should be printed.
- Values containing duplicates in non-adjacent original positions: sorting must bring them together.
- A partner sum exactly equal to the target: print it.
- A partner sum just above the target: break safely.
- A partner sum below the target: continue searching.

## Compilation

```bash
javac Main.java
```

## Execution

```bash
java Main
```

## Manual verification checklist

- Confirm every printed pair sums to the target.
- Confirm the first value is not greater than the second.
- Confirm no output pair is repeated.
- Confirm equal-value pairs have at least two occurrences in the input.
- Confirm output order is lexicographic.
