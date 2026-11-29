# Dry Run — The Signal Engineer's Compatibility Test

The program begins with `compatible = true`. For each divisor it checks whether the remainder is zero. A nonzero remainder changes the state to false.

## Case 1: All Requirements Pass

Input:
```text
105 3
3 5 7
```

| Iteration | Divisor | Remainder | State |
|---:|---:|---:|---|
| 1 | 3 | 0 | true |
| 2 | 5 | 0 | true |
| 3 | 7 | 0 | true |

Output:
```text
COMPATIBLE
```

## Case 2: Final Requirement Fails

Input:
```text
60 3
2 3 7
```

| Iteration | Divisor | Remainder | State |
|---:|---:|---:|---|
| 1 | 2 | 0 | true |
| 2 | 3 | 0 | true |
| 3 | 7 | 4 | false |

Output:
```text
NOT_COMPATIBLE
```

## Case 3: First Requirement Fails, Later Ones Pass

Input:
```text
35 3
2 5 7
```

| Iteration | Divisor | Remainder | State |
|---:|---:|---:|---|
| 1 | 2 | 1 | false |
| 2 | 5 | 0 | false |
| 3 | 7 | 0 | false |

The later successful checks do not undo the first failure.

Output:
```text
NOT_COMPATIBLE
```

## Case 4: One Requirement

Input:
```text
81 1
9
```

`81 % 9` is zero. The only requirement passes.

Output:
```text
COMPATIBLE
```

## Case 5: Divisor One

Input:
```text
37 2
1 37
```

Both remainders are zero, so the output is `COMPATIBLE`.

## Checklist

- [ ] State starts true.
- [ ] Every divisor is read.
- [ ] Zero remainder means pass.
- [ ] Nonzero remainder makes the state false.
- [ ] Later success never restores a failed state.
- [ ] Output represents all checks, not only the last one.
