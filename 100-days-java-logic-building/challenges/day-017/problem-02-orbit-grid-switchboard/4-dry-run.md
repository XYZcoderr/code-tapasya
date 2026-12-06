# Dry Run — The Orbit Grid Switchboard

## Example Input

```text
3 4
```

The grid has three rows and four columns.

The outer loop runs three times. The inner loop runs four times for each row.

## Row 1

Here, `row = 1`.

| Column | Coordinate sum | Parity | Printed symbol |
|---:|---:|---|---|
| 1 | 1 + 1 = 2 | Even | `A` |
| 2 | 1 + 2 = 3 | Odd | `S` |
| 3 | 1 + 3 = 4 | Even | `A` |
| 4 | 1 + 4 = 5 | Odd | `S` |

Completed row:

```text
ASAS
```

## Row 2

Here, `row = 2`.

| Column | Coordinate sum | Parity | Printed symbol |
|---:|---:|---|---|
| 1 | 2 + 1 = 3 | Odd | `S` |
| 2 | 2 + 2 = 4 | Even | `A` |
| 3 | 2 + 3 = 5 | Odd | `S` |
| 4 | 2 + 4 = 6 | Even | `A` |

Completed row:

```text
SASA
```

## Row 3

Here, `row = 3`.

| Column | Coordinate sum | Parity | Printed symbol |
|---:|---:|---|---|
| 1 | 3 + 1 = 4 | Even | `A` |
| 2 | 3 + 2 = 5 | Odd | `S` |
| 3 | 3 + 3 = 6 | Even | `A` |
| 4 | 3 + 4 = 7 | Odd | `S` |

Completed row:

```text
ASAS
```

## Final Output

```text
ASAS
SASA
ASAS
```

## Operation Count

- Outer-loop iterations: `3`
- Inner-loop iterations per row: `4`
- Total cells visited: `3 * 4 = 12`
- Characters printed: `12`
- Newlines printed: `3`

## One-Row Dry Run

Input:

```text
1 5
```

Only row 1 is visited. The column values are 1 through 5.

Output:

```text
ASASA
```

## One-Column Dry Run

Input:

```text
4 1
```

Only column 1 is visited. The row values are 1 through 4.

Output:

```text
A
S
A
S
```

These two tests demonstrate that the row and column dimensions are handled independently.
