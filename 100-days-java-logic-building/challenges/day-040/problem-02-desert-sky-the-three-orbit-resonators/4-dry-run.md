# Detailed Dry Run — Desert Sky Observatory

## Input

```text
10 12 62
```

We need:

\[
1\le x<y<z\le10
\]

\[
x+y+z=12
\]

\[
x^2+y^2+z^2=62
\]

## Initial observation

The sum equation gives:

\[
z=12-x-y
\]

We only need to choose `x` and `y`.

## First outer-loop value: x = 1

### Choose y = 2

```text
z = 12 - 1 - 2 = 9
```

Bounds:

```text
1 < 2 < 9 <= 10
```

The triple is structurally valid.

Square sum:

\[
1+4+81=86
\]

Not equal to 62. Reject.

### Choose y = 3

```text
z = 12 - 1 - 3 = 8
```

Bounds pass.

Square sum:

\[
1+9+64=74
\]

Reject.

### Choose y = 4

```text
z = 12 - 1 - 4 = 7
```

Bounds pass.

Square sum:

\[
1+16+49=66
\]

Reject.

### Choose y = 5

```text
z = 12 - 1 - 5 = 6
```

Bounds pass.

Square sum:

\[
1+25+36=62
\]

This equals the target.

Print:

```text
1 5 6
```

### Choose y = 6 or greater

The derived `z` becomes less than or equal to `y`, violating strict ordering. Those candidates are rejected.

## Next outer-loop value: x = 2

The algorithm tries increasing values of `y`.

For example:

```text
x = 2
y = 3
z = 12 - 2 - 3 = 7
```

Square sum:

\[
4+9+49=62
\]

This is another valid triple.

Therefore, the correct output for this input includes:

```text
1 5 6
2 3 7
```

The remaining pairs are examined in the same way.

## Important correction to the example

The example input `10 12 62` has two valid triples, not one:

```text
1 5 6
2 3 7
```

The complete output is therefore:

```text
1 5 6
2 3 7
```

## Search-space comparison

For `N = 10`:

- The direct method considers \(\binom{10}{3}=120\) triples.
- The reduced method considers at most \(\binom{9}{2}=36\) pairs.

The reduced method derives `z` rather than trying every third value.

## Dry-run checklist

- [x] `x` and `y` are selected in increasing order.
- [x] `z` is derived from the sum equation.
- [x] `z` is checked against strict ordering and the upper bound.
- [x] The square-sum equation is checked.
- [x] Every pair is considered exactly once.
- [x] Output is lexicographically ordered.
