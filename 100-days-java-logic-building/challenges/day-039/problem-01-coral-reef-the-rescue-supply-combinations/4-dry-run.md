# Detailed Dry Run — Coral Reef Rescue

## Input

```text
3 7
2 3 5
```

Sorted values:

```text
[2, 3, 5]
```

Target:

```text
7
```

Initial state:

```text
startIndex = 0
currentSum = 0
combination = []
```

## Branch 1: Choose 2

The combination becomes:

```text
[2]
```

Current sum:

```text
2
```

The recursive call begins at index zero, so the value two may be reused.

### Choose 2 again

Combination:

```text
[2, 2]
```

Current sum:

```text
4
```

### Try 2 again

New sum:

```text
4 + 2 = 6
```

This is still below the target, so recursion continues.

No later choice can be made from this path that reaches seven using the remaining candidates in a non-decreasing order? The next available values are `2`, `3`, and `5`; choosing `3` produces nine only if current sum is six, while choosing `2` produces eight. The algorithm rejects these overshoots.

Return to the state `[2, 2]`.

### Try 3

New sum:

```text
4 + 3 = 7
```

The target is reached.

Record:

```text
2 2 3
```

Return to the previous state.

### Try 5

New sum:

```text
4 + 5 = 9
```

This exceeds the target. Since the values are sorted, the loop stops.

## Continue from the state containing 2

The current combination is restored to:

```text
[2]
```

### Try 3

New combination:

```text
[2, 3]
```

Current sum:

```text
5
```

Try 3 again:

```text
5 + 3 = 8
```

This exceeds seven. Later candidates are no smaller, so the loop stops.

Try 5:

```text
5 + 5 = 10
```

This also exceeds the target.

Return to the state containing `[2]`.

### Try 5

New sum:

```text
2 + 5 = 7
```

Record:

```text
2 5
```

Return to the root.

## Branch 2: Choose 3

The current combination is:

```text
[3]
```

Try 3 again:

```text
3 + 3 = 6
```

The next available values are at least three. Adding three produces nine, so that branch is pruned.

Try 5:

```text
3 + 5 = 8
```

This exceeds the target. The loop stops.

## Branch 3: Choose 5

The current sum is five.

Choosing five again gives ten, which exceeds the target.

The branch is pruned.

## Final output

```text
2 2 3
2 5
```

## Important observation

The algorithm never prints:

```text
3 2 2
5 2
```

Those are different arrangements of combinations already generated.

## Dry-run checklist

- [x] Values are sorted.
- [x] Reuse is allowed.
- [x] The recursive index never moves backwards.
- [x] Every combination is generated in non-decreasing order.
- [x] Exact target matches are recorded.
- [x] Overshooting branches are pruned safely.
- [x] The current combination is restored after recursion.
