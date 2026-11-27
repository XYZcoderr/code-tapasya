# Test Cases — The Royal Eligibility Gate

The test suite covers values below, at, inside, at the upper endpoint, and above the inclusive interval.

The input order is:

```text
registrationNumber lowerLimit upperLimit
```

| Test | Input | Expected output | Purpose |
|---|---|---|---|
| 1 | `45 20 60` | `ELIGIBLE` | Value inside the interval |
| 2 | `20 20 60` | `ELIGIBLE` | Exact lower endpoint |
| 3 | `60 20 60` | `ELIGIBLE` | Exact upper endpoint |
| 4 | `19 20 60` | `BELOW_RANGE` | Immediately below lower endpoint |
| 5 | `61 20 60` | `ABOVE_RANGE` | Immediately above upper endpoint |
| 6 | `20 20 20` | `ELIGIBLE` | Single-value interval |
| 7 | `19 20 20` | `BELOW_RANGE` | Below a single-value interval |
| 8 | `21 20 20` | `ABOVE_RANGE` | Above a single-value interval |
| 9 | `-5 -10 0` | `ELIGIBLE` | Negative value inside a negative-to-zero interval |
| 10 | `0 -10 0` | `ELIGIBLE` | Zero at the upper endpoint |
| 11 | `-11 -10 0` | `BELOW_RANGE` | Negative value below lower endpoint |
| 12 | `1 -10 0` | `ABOVE_RANGE` | Positive value above upper endpoint |
| 13 | `1000000000 -1000000000 1000000000` | `ELIGIBLE` | Maximum value at upper endpoint |
| 14 | `-1000000000 -1000000000 1000000000` | `ELIGIBLE` | Minimum value at lower endpoint |

## Detailed Boundary Tests

### Lower endpoint

**Input**
```text
20 20 60
```

**Expected output**
```text
ELIGIBLE
```

### Upper endpoint

**Input**
```text
60 20 60
```

**Expected output**
```text
ELIGIBLE
```

### Immediately below

**Input**
```text
19 20 60
```

**Expected output**
```text
BELOW_RANGE
```

### Immediately above

**Input**
```text
61 20 60
```

**Expected output**
```text
ABOVE_RANGE
```

### Single-value interval

**Input**
```text
20 20 20
```

**Expected output**
```text
ELIGIBLE
```

A valid interval can contain exactly one integer when both limits are equal.

## What These Tests Establish

- Both endpoints are included.
- Values immediately outside the endpoints are classified correctly.
- An interval with equal lower and upper limits is handled.
- Negative and zero values are not treated specially or incorrectly.
- The extreme values allowed by the constraints are handled.

## Suggested Manual Check

Compile and run `Main.java` once for each row. For example, input `20 20 60` should produce exactly `ELIGIBLE` on standard output, with no prompt or extra message.
