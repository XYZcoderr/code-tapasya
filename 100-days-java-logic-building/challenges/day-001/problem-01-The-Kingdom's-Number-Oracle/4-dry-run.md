# Dry Run — The Kingdom's Number Oracle

A dry run means executing the logic manually, one decision at a time.

## Case 1: Positive Net Change

**Input**
```text
125
```

| Step | Check | Result | Action |
|---|---|---|---|
| 1 | Is `125 > 0`? | True | Print `SURPLUS` |
| 2 | Remaining conditions | Not evaluated | The chain ends |

**Output**
```text
SURPLUS
```

## Case 2: Negative Net Change

**Input**
```text
-48
```

| Step | Check | Result | Action |
|---|---|---|---|
| 1 | Is `-48 > 0`? | False | Check the next condition |
| 2 | Is `-48 < 0`? | True | Print `SHORTFALL` |
| 3 | Final `else` | Not evaluated | The chain ends |

**Output**
```text
SHORTFALL
```

## Case 3: Exactly Zero

**Input**
```text
0
```

| Step | Check | Result | Action |
|---|---|---|---|
| 1 | Is `0 > 0`? | False | Check the next condition |
| 2 | Is `0 < 0`? | False | Move to the final branch |
| 3 | Neither condition matched | The remaining case is zero | Print `BALANCED` |

**Output**
```text
BALANCED
```

## Boundary-Focused Dry Run

Test the values immediately around zero:

| Input | Relationship with zero | Expected output |
|---:|---|---|
| `-1` | Less than zero | `SHORTFALL` |
| `0` | Equal to zero | `BALANCED` |
| `1` | Greater than zero | `SURPLUS` |

These three values test the transition between all three categories.

## Dry-Run Checklist

- [ ] A positive value produces `SURPLUS`.
- [ ] A negative value produces `SHORTFALL`.
- [ ] Zero produces `BALANCED`.
- [ ] Exactly one output is produced.
- [ ] Every valid integer reaches one branch.
