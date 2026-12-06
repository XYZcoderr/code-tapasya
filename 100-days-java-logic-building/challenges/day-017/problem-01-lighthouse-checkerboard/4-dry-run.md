# Dry Run — The Lighthouse Checkerboard

## Example Input

```text
4
```

The program visits all 16 cells in a four-by-four grid.

At each cell, it checks whether `row + column` is even.

## Row 1

Here, `row = 1`.

| Column | Coordinate sum | Parity | Printed symbol |
|---:|---:|---|---|
| 1 | 1 + 1 = 2 | Even | `X` |
| 2 | 1 + 2 = 3 | Odd | `O` |
| 3 | 1 + 3 = 4 | Even | `X` |
| 4 | 1 + 4 = 5 | Odd | `O` |

Completed row:

```text
XOXO
```

## Row 2

Here, `row = 2`.

| Column | Coordinate sum | Parity | Printed symbol |
|---:|---:|---|---|
| 1 | 2 + 1 = 3 | Odd | `O` |
| 2 | 2 + 2 = 4 | Even | `X` |
| 3 | 2 + 3 = 5 | Odd | `O` |
| 4 | 2 + 4 = 6 | Even | `X` |

Completed row:

```text
OXOX
```

## Row 3

Here, `row = 3`.

| Column | Coordinate sum | Parity | Printed symbol |
|---:|---:|---|---|
| 1 | 3 + 1 = 4 | Even | `X` |
| 2 | 3 + 2 = 5 | Odd | `O` |
| 3 | 3 + 3 = 6 | Even | `X` |
| 4 | 3 + 4 = 7 | Odd | `O` |

Completed row:

```text
XOXO
```

## Row 4

Here, `row = 4`.

| Column | Coordinate sum | Parity | Printed symbol |
|---:|---:|---|---|
| 1 | 4 + 1 = 5 | Odd | `O` |
| 2 | 4 + 2 = 6 | Even | `X` |
| 3 | 4 + 3 = 7 | Odd | `O` |
| 4 | 4 + 4 = 8 | Even | `X` |

Completed row:

```text
OXOX
```

## Final Output

```text
XOXO
OXOX
XOXO
OXOX
```

## Operation Count

- Outer-loop iterations: `4`
- Inner-loop iterations per row: `4`
- Total cells visited: `4 * 4 = 16`
- Characters printed: `16`
- Newlines printed: `4`

## Smallest-Input Dry Run

Input:

```text
1
```

The only position is `(1, 1)`. Its coordinate sum is `2`, which is even. The program prints `X`.

Output:

```text
X
```
