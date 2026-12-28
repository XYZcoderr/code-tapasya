# Test Plan — Volcanic Sensor Array: The Product-Signature Hunt

## Test strategy

The tests cover:

- A known two-digit solution.
- A one-digit configuration with many solutions.
- A configuration with no solution.
- A multiplier that changes the result.
- Candidates containing zero.
- Repeated digits.
- The maximum allowed length and multiplier range.

## Test cases

| Test | Input | Expected output | Purpose |
|---:|---|---|---|
| 1 | `2 2` | `36` | Two-digit signature |
| 2 | `1 1` | `1` through `9`, one per line | Every one-digit positive number is valid |
| 3 | `3 1` | `-1` | No three-digit solution |
| 4 | `2 1` | `-1` | No two-digit solution |
| 5 | `1 2` | `-1` | No one-digit solution for multiplier two |
| 6 | `2 3` | `-1` | Multiplier changes the equation |
| 7 | `3 2` | `-1` | Three-digit range with multiplier two |
| 8 | `6 1000` | `-1` | Maximum constraint values; no expected signature |
| 9 | `2 1000` | `-1` | Large multiplier relative to candidate range |
| 10 | `1 9` | `-1` | Only candidate 9 would require digit product 1, but product is 9 |

## Test-case reasoning

- Test 1 confirms the known solution `36`.
- Test 2 checks the identity case `N = 1 × N`.
- Tests 3 through 7 cover configurations without a solution.
- Test 8 checks that the implementation safely handles the maximum input constraints.
- Test 9 checks that the multiplier is read and applied as a numeric value.
- Test 10 checks a one-digit boundary case.

## Compilation

```bash
javac Main.java
```

## Execution

```bash
java Main
```

## Manual verification checklist

For every printed candidate:

1. Confirm it has exactly `L` digits.
2. Extract all its digits.
3. Multiply every digit, including repeated digits.
4. Multiply the digit product by `K`.
5. Confirm the result equals the original candidate.
6. Confirm output is increasing and contains no duplicates.
