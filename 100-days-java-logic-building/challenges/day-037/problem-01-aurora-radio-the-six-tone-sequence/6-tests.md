# Test Plan — Aurora Radio: The Six-Tone Sequence

## Test strategy

The tests cover:

- A collection of three digits.
- A collection containing zero.
- A single input digit.
- Two digits.
- Input digits in descending order.
- The maximum allowed number of digits.
- Permutation count and output ordering.

## Test cases

| Test | Input | Expected number of output lines | Purpose |
|---:|---|---:|---|
| 1 | `3` then `2 5 8` | 6 | Main example |
| 2 | `3` then `0 2 7` | 6 | Leading zero is allowed |
| 3 | `1` then `9` | 1 | Smallest input |
| 4 | `2` then `4 1` | 2 | Two-element permutation |
| 5 | `3` then `8 2 5` | 6 | Input order must not matter |
| 6 | `4` then `1 2 3 4` | 24 | Four factorial |
| 7 | `5` then `0 1 2 3 4` | 120 | Zero and larger output |
| 8 | `6` then `1 2 3 4 5 6` | 720 | Six factorial |
| 9 | `7` then `1 2 3 4 5 6 7` | 5,040 | Seven factorial |
| 10 | `8` then `0 1 2 3 4 5 6 7` | 40,320 | Maximum constraint |

## Expected output for test 1

Input:
```text
3
2 5 8
```

Output:
```text
258
285
528
582
825
852
```

## Compilation

```bash
javac Main.java
```

## Execution

```bash
java Main
```

## Verification checklist

For every output sequence:

1. Its length is exactly `N`.
2. Every input digit appears exactly once.
3. No digit outside the input appears.
4. No sequence is duplicated.
5. All permutations are present.
6. Output is lexicographically increasing.
7. A leading zero is retained when it occurs.

The expected number of output lines is `N!`.
