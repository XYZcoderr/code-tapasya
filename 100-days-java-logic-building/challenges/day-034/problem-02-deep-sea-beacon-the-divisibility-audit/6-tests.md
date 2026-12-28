# Test Plan — Deep-Sea Beacon: The Divisibility Audit

## Test strategy

The tests cover:

- Digit membership and divisibility together.
- Divisibility by three.
- Divisibility by five.
- Zero in a one-digit candidate range.
- Leading-zero rejection for longer numbers.
- No valid candidates.
- Repeated digits.
- A divisor larger than some candidates.
- Every digit being allowed.

## Test cases

| Test | Input | Expected count | Purpose |
|---:|---|---:|---|
| 1 | `2 3 5` then `0 2 5` | 4 | Main divisibility-by-five example |
| 2 | `3 2 3` then `1 2` | 2 | Divisibility by three |
| 3 | `1 2 7` then `0 7` | 2 | Zero and exact divisor |
| 4 | `2 1 3` then `0` | 0 | Leading-zero-only sequence |
| 5 | `2 1 7` then `7` | 1 | Repeated digit and exact divisor |
| 6 | `2 2 4` then `1 2` | 1 | Only `12` is divisible by four |
| 7 | `2 2 2` then `1 2` | 2 | Divisibility by two |
| 8 | `1 1 9` then `0` | 1 | Zero is divisible by every positive divisor |
| 9 | `2 10 1` then `0 1 2 3 4 5 6 7 8 9` | 90 | All two-digit numbers are divisible by one |
| 10 | `3 1 7` then `7` | 1 | Only `777`, divisible by seven |

## Test-case notes

- Test 1 checks the final divisibility filter after digit validation.
- Test 2 verifies that the count is based on the complete number.
- Test 3 confirms that zero is included for length one.
- Test 4 confirms that `00` is not treated as a two-digit number.
- Test 8 checks zero with a divisor other than one.
- Test 9 checks the largest two-digit candidate set.

## Compilation

```bash
javac Main.java
```

## Execution

```bash
java Main
```

## Manual verification checklist

- Every counted candidate has exactly the required number of digits.
- Every counted candidate uses only permitted digits.
- Every counted candidate is divisible by `D`.
- No candidate is counted twice.
- Leading-zero representations are excluded for `L > 1`.
- Zero is included for `L = 1` when permitted.
