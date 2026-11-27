# Dry Run — The Royal Eligibility Gate

A dry run helps us verify each branch and, especially, the exact endpoint behavior.

Assume the permitted interval is from `20` through `60`, inclusive.

## Case 1: A Value Inside the Interval

**Input**
```text
45 20 60
```

| Step | Check | Result | Action |
|---|---|---|---|
| 1 | Is `45 < 20`? | False | Check the next condition |
| 2 | Is `45 > 60`? | False | Move to the final branch |
| 3 | Neither outside condition matched | True by elimination | Print `ELIGIBLE` |

**Output**
```text
ELIGIBLE
```

## Case 2: Exactly at the Lower Limit

**Input**
```text
20 20 60
```

| Step | Check | Result | Action |
|---|---|---|---|
| 1 | Is `20 < 20`? | False | Equality is not below the interval |
| 2 | Is `20 > 60`? | False | Move to the final branch |
| 3 | Neither outside condition matched | True by elimination | Print `ELIGIBLE` |

**Output**
```text
ELIGIBLE
```

The equality at the lower endpoint is accepted.

## Case 3: Exactly at the Upper Limit

**Input**
```text
60 20 60
```

| Step | Check | Result | Action |
|---|---|---|---|
| 1 | Is `60 < 20`? | False | Check the next condition |
| 2 | Is `60 > 60`? | False | Equality is not above the interval |
| 3 | Neither outside condition matched | True by elimination | Print `ELIGIBLE` |

**Output**
```text
ELIGIBLE
```

The equality at the upper endpoint is accepted.

## Case 4: Immediately Below the Interval

**Input**
```text
19 20 60
```

| Step | Check | Result | Action |
|---|---|---|---|
| 1 | Is `19 < 20`? | True | Print `BELOW_RANGE` |

**Output**
```text
BELOW_RANGE
```

## Case 5: Immediately Above the Interval

**Input**
```text
61 20 60
```

| Step | Check | Result | Action |
|---|---|---|---|
| 1 | Is `61 < 20`? | False | Check the next condition |
| 2 | Is `61 > 60`? | True | Print `ABOVE_RANGE` |

**Output**
```text
ABOVE_RANGE
```

## Boundary Summary

| Registration number | Lower limit | Upper limit | Expected output |
|---:|---:|---:|---|
| `19` | `20` | `60` | `BELOW_RANGE` |
| `20` | `20` | `60` | `ELIGIBLE` |
| `21` | `20` | `60` | `ELIGIBLE` |
| `59` | `20` | `60` | `ELIGIBLE` |
| `60` | `20` | `60` | `ELIGIBLE` |
| `61` | `20` | `60` | `ABOVE_RANGE` |

## Dry-Run Checklist

- [ ] A value below the lower limit is rejected as below.
- [ ] A value equal to the lower limit is accepted.
- [ ] A value strictly between the limits is accepted.
- [ ] A value equal to the upper limit is accepted.
- [ ] A value above the upper limit is rejected as above.
