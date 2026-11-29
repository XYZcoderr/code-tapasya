# Dry Run — The Greenhouse's Harvest Selection

A candidate is printed only when both remainder checks are zero.

## Case 1: Several Values Qualify

Input:
```text
1 50 3 5
```

Initial state: `found = false`.

| Candidate | Divisible by 3? | Divisible by 5? | Both? | Action |
|---:|---|---|---|---|
| 1 | No | No | No | Skip |
| 3 | Yes | No | No | Skip |
| 5 | No | Yes | No | Skip |
| 10 | No | Yes | No | Skip |
| 15 | Yes | Yes | Yes | Print 15; found=true |
| 20 | No | Yes | No | Skip |
| 30 | Yes | Yes | Yes | Print 30 |
| 45 | Yes | Yes | Yes | Print 45 |
| 50 | No | Yes | No | Skip |

The loop also checks every candidate not shown in this shortened trace.

Output:
```text
15 30 45
```

## Case 2: No Match

Input:
```text
10 20 4 7
```

No candidate from 10 through 20 is divisible by both 4 and 7. `found` remains false.

Output:
```text
NONE
```

## Case 3: Exactly One Match

Input:
```text
20 30 5 6
```

Only 30 satisfies both conditions.

Output:
```text
30
```

## Case 4: Single-Value Range

Input:
```text
12 12 3 4
```

The initial loop condition is `12 <= 12`, so 12 is checked once. Both remainders are zero.

Output:
```text
12
```

## Case 5: One Divisor Is One

Input:
```text
1 10 1 3
```

Every integer is divisible by 1. The matching values are 3, 6, and 9.

Output:
```text
3 6 9
```

## Dry-Run Checklist

- [ ] The loop begins at L.
- [ ] The loop includes R.
- [ ] Both conditions are checked.
- [ ] A value is printed only when both pass.
- [ ] Each candidate is visited once.
- [ ] Output is in increasing order.
- [ ] `NONE` is printed only after an empty search.
