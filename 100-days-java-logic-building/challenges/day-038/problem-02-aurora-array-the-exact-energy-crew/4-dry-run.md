# Detailed Dry Run — Aurora Array

## Input

```text
5 3 15
2 4 5 6 9
```

The values are sorted:

```text
[2, 4, 5, 6, 9]
```

We need:

- Exactly three values.
- A sum equal to fifteen.

Initial state:

```text
startIndex = 0
remaining = 3
currentSum = 0
validCount = 0
```

## Branch 1: Choose 2

New state:

```text
startIndex = 1
remaining = 2
currentSum = 2
```

The smallest two available values are `4` and `5`.

Minimum possible final sum:

\[
2+4+5=11
\]

This does not exceed the target, so the branch remains possible.

The largest two values are `6` and `9`.

Maximum possible final sum:

\[
2+6+9=17
\]

The target fifteen lies between eleven and seventeen, so the branch remains possible.

### Choose 4

New state:

```text
remaining = 1
currentSum = 6
```

Try the next values.

- Choose `5`: sum becomes `11`. The only later value is `6`, giving `17`; no exact match.
- Choose `6`: sum becomes `12`. The only later value is `9`, giving `21`; no exact match.
- Choose `9`: sum becomes `15`. Exactly three values have been selected.

The selection `{2, 4, 9}` is valid.

```text
validCount = 1
```

### Choose 5 after 2

The selection begins with `{2, 5}`.

The remaining one value can be `6` or `9`.

- `2 + 5 + 6 = 13`
- `2 + 5 + 9 = 16`

Neither reaches fifteen.

### Choose 6 after 2

The selection begins with `{2, 6}`.

Only `9` remains as a later candidate:

\[
2+6+9=17
\]

No match.

## Branch 2: Choose 4

Return to the initial call and choose `4`.

The remaining values are `5`, `6`, and `9`.

### Choose 5

Current sum:

\[
4+5=9
\]

Choose `6`:

\[
4+5+6=15
\]

This is a valid selection.

```text
validCount = 2
```

Choosing `9` instead gives:

\[
4+5+9=18
\]

No match.

### Choose 6

The remaining later value is `9`:

\[
4+6+9=19
\]

No match.

## Branch 3: Choose 5

The remaining values are `6` and `9`.

The only possible size-three selection beginning with `5` is:

\[
5+6+9=20
\]

It does not match the target.

## Final result

The two valid combinations are:

```text
{2, 4, 9}
{4, 5, 6}
```

The program prints only:

```text
2
```

## Example of minimum-bound pruning

Suppose a branch has:

```text
currentSum = 12
remaining = 2
smallest available values = 4, 5
target = 18
```

The minimum possible completion is:

\[
12+4+5=21
\]

Since `21 > 18`, the branch is impossible and can be rejected immediately.

## Example of maximum-bound pruning

Suppose:

```text
currentSum = 3
remaining = 2
two largest possible values = 7, 8
target = 25
```

The maximum possible completion is:

\[
3+7+8=18
\]

Since `18 < 25`, the branch cannot reach the target.

## Dry-run checklist

- [x] Values are sorted.
- [x] Selected indices always increase.
- [x] Exactly `K` values are selected.
- [x] Current sum is tracked.
- [x] Minimum and maximum bounds are checked safely.
- [x] Positive sorted values justify the early `break`.
- [x] Only complete exact-sum selections are counted.
