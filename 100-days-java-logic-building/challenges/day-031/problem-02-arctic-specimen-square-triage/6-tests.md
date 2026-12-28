# Test Plan — Arctic Specimen Vault

## Test strategy

The tests cover:

- Small ranges.
- Exact square boundaries.
- Non-square boundaries.
- Empty candidate-root intervals.
- One-element intervals.
- Several eligible roots.
- Large values within the stated constraints.
- Cases where the first possible root must be adjusted.
- Cases where the first possible root is already divisible by three.

## Test cases

| Test | Input | Expected output | Purpose |
|---:|---|---|---|
| 1 | `1 100` | `9 36 81` | Main example |
| 2 | `10 200` | `36 81 144` | Lower bound is not a square |
| 3 | `2 8` | `-1` | No qualifying root |
| 4 | `9 9` | `9` | Single-element square interval |
| 5 | `10 15` | `-1` | Interval contains no square |
| 6 | `80 150` | `81 144` | Both endpoints are non-squares |
| 7 | `100 1000` | `144 225 324 441 576 729 900` | Several qualifying squares |
| 8 | `1 1` | `-1` | Smallest allowed interval value is not qualifying |
| 9 | `15 35` | `-1` | Root interval contains no multiple of three |
| 10 | `36 36` | `36` | Exact square boundary with eligible root |

## Boundary-focused validation

The suite deliberately includes exact squares, non-square endpoints, and a root interval with no eligible multiple of three. These cases are especially important because off-by-one errors in `ceil(sqrt(L))` and `floor(sqrt(R))` can silently omit or include values.

## Additional test design ideas

- Choose `L` equal to a perfect square and verify that its root is not skipped.
- Choose `R` equal to a perfect square and verify that its root is included.
- Choose `L` just above a perfect square and verify that the smaller square is excluded.
- Choose `R` just below a perfect square and verify that the larger square is excluded.
- Choose a root interval containing no multiple of three.
- Choose a root interval where the first root is already a multiple of three.

## Compilation

```bash
javac Main.java
```

## Execution

```bash
java Main
```

Enter two values, for example:

```text
1 100
```

Expected:

```text
9 36 81
```
