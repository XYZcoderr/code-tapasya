# Test Plan — Metro Code Foundry

## Test strategy

The tests cover:

- Multiple allowed digits.
- A zero digit that is allowed but cannot lead a multi-digit number.
- One-digit zero.
- Repeated digits.
- A single permitted zero for a multi-digit length.
- Unsorted permitted-digit input.
- No valid candidates.
- Every decimal digit being permitted.

## Test cases

| Test | Input | Expected output | Purpose |
|---:|---|---|---|
| 1 | `3 3` then `1 4 7` | All 27 three-digit combinations using 1, 4, 7 | Main example |
| 2 | `2 3` then `0 2 5` | `20`, `22`, `25`, `50`, `52`, `55` | Leading-zero restriction |
| 3 | `1 2` then `0 8` | `0`, `8` | One-digit zero |
| 4 | `3 1` then `0` | `-1` | No valid multi-digit number |
| 5 | `2 1` then `7` | `77` | Repetition of one permitted digit |
| 6 | `2 3` then `5 0 2` | `20`, `22`, `25`, `50`, `52`, `55` | Input digit order must not matter |
| 7 | `1 1` then `0` | `0` | Smallest candidate |
| 8 | `2 10` then `0 1 2 3 4 5 6 7 8 9` | `10` through `99` | All digits permitted |
| 9 | `3 2` then `1 9` | All 3-digit numbers using only 1 and 9 | Sparse allowed set |
| 10 | `2 2` then `0 1` | `10`, `11` | Zero allowed only in non-leading position |

## Test-case notes

- Test 1 has exactly `3³ = 27` valid numbers.
- Test 2 checks that zero can appear after the first position.
- Test 3 verifies that zero itself is a valid one-digit integer.
- Test 4 verifies that `000` is not treated as a three-digit number.
- Test 5 confirms that digit reuse is allowed.
- Test 8 verifies the complete two-digit numeric range.

## Compilation

```bash
javac Main.java
```

## Execution

```bash
java Main
```

## Manual verification checklist

- Every output number has exactly `L` digits, except the permitted one-digit zero case.
- Every output digit belongs to the permitted set.
- Repeated digits are not incorrectly rejected.
- No number begins with zero when `L > 1`.
- Every valid candidate appears.
- No invalid candidate appears.
- Output is in increasing numeric order.
