# Detailed Dry Run — Aurora Array

## Input

```text
8 10
2 8 4 6 4 6 5 5
```

## Step 1: Read and sort

Original array:

`[2, 8, 4, 6, 4, 6, 5, 5]`

Sorted array:

`[2, 4, 4, 5, 5, 6, 6, 8]`

Target:

`10`

Sorting preserves all occurrences. It changes only their order.

## Step 2: Outer-loop trace

| `i` | Value | Action |
|---:|---:|---|
| 0 | 2 | Process as a new first value |
| 1 | 4 | Process as a new first value |
| 2 | 4 | Skip: same as previous value |
| 3 | 5 | Process as a new first value |
| 4 | 5 | Skip: same as previous value |
| 5 | 6 | Process as a new first value |
| 6 | 6 | Skip: same as previous value |
| 7 | 8 | No later partner exists |

## Step 3: Inner-loop trace for first value 2

| `j` | Partner | Sum | Action |
|---:|---:|---:|---|
| 1 | 4 | 6 | Continue |
| 2 | 4 | 6 | Skip duplicate partner |
| 3 | 5 | 7 | Continue |
| 4 | 5 | 7 | Skip duplicate partner |
| 5 | 6 | 8 | Continue |
| 6 | 6 | 8 | Skip duplicate partner |
| 7 | 8 | 10 | Print `2 8` |

## Step 4: Inner-loop trace for first value 4

The outer index is `i = 1`.

| `j` | Partner | Sum | Action |
|---:|---:|---:|---|
| 2 | 4 | 8 | Continue |
| 3 | 5 | 9 | Continue |
| 4 | 5 | 9 | Skip duplicate partner |
| 5 | 6 | 10 | Print `4 6` |
| 6 | 6 | 10 | Skip duplicate partner |
| 7 | 8 | 12 | Break: later sums cannot decrease |

Index `2` is skipped by the outer loop because it repeats the first value `4`.

## Step 5: Inner-loop trace for first value 5

The outer index is `i = 3`.

| `j` | Partner | Sum | Action |
|---:|---:|---:|---|
| 4 | 5 | 10 | Print `5 5` |
| 5 | 6 | 11 | Break |

The pair `(5, 5)` is valid because there are two separate occurrences at indices `3` and `4`.

## Step 6: Remaining outer values

- `i = 4`: skip duplicate `5`.
- `i = 5`: first value `6`; all later sums are greater than `10`, so break.
- `i = 6`: skip duplicate `6`.
- `i = 7`: no partner remains.

## Final output

```text
2 8
4 6
5 5
```

## Special dry run: one occurrence versus two occurrences

### Input A

```text
4 8
4 1 7 2
```

Sorted:

`[1, 2, 4, 7]`

There is only one occurrence of `4`. The algorithm cannot pair it with itself. No `(4, 4)` is generated.

The only answer is:

```text
1 7
```

### Input B

```text
2 8
4 4
```

Sorted:

`[4, 4]`

The outer loop chooses index `0`; the inner loop chooses index `1`. The pair is valid:

```text
4 4
```

## Why the break is safe

For fixed `i`, the partner values are sorted:

`values[i + 1] <= values[i + 2] <= ...`

Therefore, once the sum exceeds the target, all later sums are at least as large. The algorithm cannot miss a later match by breaking.

## Dry-run checklist

- [x] Input is sorted before duplicate checks.
- [x] Only the first occurrence starts an outer search.
- [x] Only the first eligible occurrence of a partner value is considered.
- [x] Equal-value pairs require two positions.
- [x] A sum greater than the target ends the inner scan safely.
- [x] Every distinct value pair is printed once.
- [x] Output order is increasing by first value, then second value.
