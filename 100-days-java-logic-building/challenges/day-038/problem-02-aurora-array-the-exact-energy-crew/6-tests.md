# Test Plan — Aurora Array: The Exact-Energy Crew

## Test strategy

The tests cover:

- Multiple valid combinations.
- Exactly one valid combination.
- No valid combinations.
- Empty selection.
- Selecting all values.
- Targets below or above achievable bounds.
- Unsorted input.
- Maximum input size.

## Test cases

| Test | Input | Expected count | Purpose |
|---:|---|---:|---|
| 1 | `5 3 15`, values `2 4 5 6 9` | 2 | Main example |
| 2 | `5 2 10`, values `1 3 7 9 11` | 1 | One matching pair |
| 3 | `4 2 3`, values `1 2 4 8` | 1 | Small exact target |
| 4 | `4 3 100`, values `10 20 30 40` | 0 | Target exceeds maximum |
| 5 | `3 0 0`, values `5 8 11` | 1 | Empty selection |
| 6 | `3 0 5`, values `5 8 11` | 0 | Empty selection with nonzero target |
| 7 | `4 4 10`, values `1 2 3 4` | 0 | Select all, sum mismatch |
| 8 | `4 4 10`, values `1 2 3 4` | 0 | Full-size selection |
| 9 | `6 2 11`, values `9 1 8 2 7 3` | 2 | Unsorted input |
| 10 | `20 10 100`, values `1 2 3 4 5 6 7 8 9 10 11 12 13 14 15 16 17 18 19 20` | Independently computed by exhaustive reference enumeration | Maximum N |

## Expected output for test 1

Input:
```text
5 3 15
2 4 5 6 9
```

Output:
```text
2
```

## Compilation

```bash
javac Main.java
```

## Execution

```bash
java Main
```

## Independent verification procedure

For each test:

1. Generate every size-`K` combination using an independent reference enumerator.
2. Calculate the sum of each combination.
3. Count combinations whose sum equals `T`.
4. Compare the reference count with the Java program output.

## Verification checklist

- Exactly `K` values are selected in every counted candidate.
- Every selected value comes from the input.
- No value is reused.
- A selection is counted once regardless of order.
- The sum equals the target exactly.
- Pruning never removes a branch that could still reach the target.
- The final output contains only the count.
