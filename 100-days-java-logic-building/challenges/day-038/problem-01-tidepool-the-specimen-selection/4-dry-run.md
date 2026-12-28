# Detailed Dry Run — Tidepool Atlas

## Input

```text
4 2
10 20 30 40
```

Here:

- `N = 4`
- `K = 2`

The values are already sorted:

```text
[10, 20, 30, 40]
```

The selection array begins empty:

```text
selection = [_, _]
```

The first call is:

```text
generate(0, 0)
```

This means start at index zero and select zero values so far.

## First choice: index 0, value 10

Store `10` in the first selection position.

```text
selection = [10, _]
selectedCount = 1
```

The next recursive call begins at index `1`.

### Choose index 1, value 20

```text
selection = [10, 20]
selectedCount = 2
```

The required size has been reached. Print:

```text
10 20
```

Return to the previous call.

### Choose index 2, value 30

```text
selection = [10, 30]
```

Print:

```text
10 30
```

### Choose index 3, value 40

```text
selection = [10, 40]
```

Print:

```text
10 40
```

All combinations beginning with `10` have now been generated.

## Second choice: index 1, value 20

Return to the initial call and choose `20`.

```text
selection = [20, _]
```

The next index must be greater than `1`.

Choose `30`:

```text
selection = [20, 30]
```

Print:

```text
20 30
```

Choose `40`:

```text
selection = [20, 40]
```

Print:

```text
20 40
```

## Third choice: index 2, value 30

Choose `30` as the first selected value.

Only index `3` remains available.

Choose `40`:

```text
selection = [30, 40]
```

Print:

```text
30 40
```

## Why no other pairs are needed

The algorithm never generates:

```text
20 10
30 10
40 10
```

These are not new combinations. They are different arrangements of selections already represented.

The increasing-index rule gives every selection exactly one representation.

## Final output

```text
10 20
10 30
10 40
20 30
20 40
30 40
```

There are:

\[
\binom{4}{2}=6
\]

combinations.

## Special dry run: K = 0

Input:

```text
3 0
6 1 9
```

The initial call has `selectedCount = 0` and `K = 0`.

The base case is immediately true. The program prints a newline, representing the one empty combination.

## Dry-run checklist

- [x] Input is sorted.
- [x] Each recursive call starts after the previous selected index.
- [x] No input element is selected twice.
- [x] Exactly `K` elements are printed.
- [x] Each combination appears once.
- [x] Output is lexicographically ordered.
