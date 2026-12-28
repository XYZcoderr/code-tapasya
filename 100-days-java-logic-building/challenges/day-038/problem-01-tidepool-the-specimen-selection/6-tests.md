# Test Plan — Tidepool Atlas: The Specimen Selection

## Test strategy

The tests cover:

- Ordinary combinations.
- Unsorted input.
- Negative values.
- One-element selections.
- Selecting all elements.
- Selecting zero elements.
- Lexicographic output.
- Different values of `N` and `K`.

## Test cases

| Test | Input | Expected number of combinations | Purpose |
|---:|---|---:|---|
| 1 | `4 2`, values `10 20 30 40` | 6 | Main example |
| 2 | `4 3`, values `8 2 7 5` | 4 | Unsorted input |
| 3 | `3 1`, values `9 -2 4` | 3 | Negative values |
| 4 | `3 0`, values `6 1 9` | 1 | Empty combination |
| 5 | `3 3`, values `6 1 9` | 1 | Select all values |
| 6 | `5 2`, values `5 4 3 2 1` | 10 | Reverse-sorted input |
| 7 | `5 1`, values `10 20 30 40 50` | 5 | Single-element combinations |
| 8 | `5 4`, values `1 2 3 4 5` | 5 | Near-complete selection |
| 9 | `8 4`, values `8 7 6 5 4 3 2 1` | 70 | Larger combination set |
| 10 | `15 7`, values `15 14 13 12 11 10 9 8 7 6 5 4 3 2 1` | 6,435 | Maximum N with central K |

## Expected output for test 1

Input:
```text
4 2
10 20 30 40
```

Output:
```text
10 20
10 30
10 40
20 30
20 40
30 40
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

1. Sort the input values.
2. Generate all subsets of size `K` using a separate reference enumeration.
3. Normalize each subset into increasing order.
4. Sort the reference combinations lexicographically.
5. Compare the complete output line by line.
6. Verify the number of lines equals \(\binom{N}{K}\).

## Verification checklist

- Every line contains exactly `K` values.
- Every value belongs to the input.
- No line repeats a value.
- Values within each line are strictly increasing.
- No combination appears twice.
- All combinations are present.
- The output is lexicographically ordered.
