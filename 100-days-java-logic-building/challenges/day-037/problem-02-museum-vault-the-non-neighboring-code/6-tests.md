# Test Plan — Museum Vault: The Non-Neighboring Code

## Test strategy

The tests cover:

- Every permutation being valid.
- Some permutations being rejected.
- No valid permutation.
- A single digit.
- Two digits with a forbidden adjacency.
- Input-order independence.
- Larger collections.
- Maximum input size.

## Test cases

| Test | Input | Expected count | Purpose |
|---:|---|---:|---|
| 1 | `3` then `1 3 5` | 6 | All differences are at least two |
| 2 | `3` then `1 2 4` | 2 | Main constrained example |
| 3 | `1` then `7` | 1 | One-digit sequence |
| 4 | `2` then `4 5` | 0 | Both orders violate the rule |
| 5 | `2` then `2 5` | 2 | Difference is greater than one |
| 6 | `3` then `8 2 5` | 6 | Input order does not affect count |
| 7 | `4` then `1 3 5 7` | 24 | Every adjacent difference is at least two |
| 8 | `4` then `1 2 3 4` | 0 | Dense consecutive digits |
| 9 | `5` then `0 2 4 6 8` | 120 | Even digits only |
| 10 | `8` then `0 2 4 6 8 1 3 5` | Independently computed by the reference enumeration | Maximum-size input |

## Expected output for test 2

Input:
```text
3
1 2 4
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

For small inputs:

1. Generate every permutation independently.
2. Inspect each adjacent pair.
3. Reject a permutation if any adjacent absolute difference is one.
4. Count the remaining permutations.
5. Compare the result with the program output.

## Manual verification checklist

- Every complete permutation uses all input digits once.
- Every adjacent pair has absolute difference other than one.
- A forbidden partial sequence is rejected before deeper recursion.
- The counter increases only at complete valid permutations.
- The result does not depend on input order.
