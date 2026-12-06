# Dry Run — The Greenhouse Window Frame

## Example Input

```text
5
```

The program must inspect 25 positions: five rows multiplied by five columns.

At each position it checks:

```java
row == 1 || row == 5 || column == 1 || column == 5
```

If at least one condition is true, it prints `*`. Otherwise, it prints a space.

## Row-by-Row Dry Run

### Row 1

Since `row == 1`, the boundary condition is true for every column.

| Position | Decision | Output |
|---|---|---|
| (1, 1) | Top boundary | `*` |
| (1, 2) | Top boundary | `*` |
| (1, 3) | Top boundary | `*` |
| (1, 4) | Top boundary | `*` |
| (1, 5) | Top boundary | `*` |

Completed row:

```text
*****
```

### Row 2

This is not the first or last row. Only the first and last columns are boundary positions.

| Position | Decision | Output |
|---|---|---|
| (2, 1) | Left boundary | `*` |
| (2, 2) | Interior | space |
| (2, 3) | Interior | space |
| (2, 4) | Interior | space |
| (2, 5) | Right boundary | `*` |

Completed row:

```text
*   *
```

### Row 3

| Position | Decision | Output |
|---|---|---|
| (3, 1) | Left boundary | `*` |
| (3, 2) | Interior | space |
| (3, 3) | Interior | space |
| (3, 4) | Interior | space |
| (3, 5) | Right boundary | `*` |

Completed row:

```text
*   *
```

### Row 4

| Position | Decision | Output |
|---|---|---|
| (4, 1) | Left boundary | `*` |
| (4, 2) | Interior | space |
| (4, 3) | Interior | space |
| (4, 4) | Interior | space |
| (4, 5) | Right boundary | `*` |

Completed row:

```text
*   *
```

### Row 5

Since `row == 5`, the boundary condition is true for every column.

| Position | Decision | Output |
|---|---|---|
| (5, 1) | Bottom boundary | `*` |
| (5, 2) | Bottom boundary | `*` |
| (5, 3) | Bottom boundary | `*` |
| (5, 4) | Bottom boundary | `*` |
| (5, 5) | Bottom boundary | `*` |

Completed row:

```text
*****
```

## Final Output

```text
*****
*   *
*   *
*   *
*****
```

## Inspect the Boundary and Interior

For `N = 5`:

- Boundary positions: 16.
- Interior positions: 9.
- Total positions: `16 + 9 = 25`.

The boundary count can also be reasoned about as:

- Top row: 5 positions.
- Bottom row: 5 positions.
- Left and right edges excluding the two already-counted corners: 2 * 3 = 6 positions.
- Total: `5 + 5 + 6 = 16`.

The interior is a three-by-three region, so it contains `9` positions.

## Small-Input Dry Run: N = 3

Input:

```text
3
```

The center cell `(2, 2)` is the only interior cell. All other positions are boundary positions.

Output:

```text
***
* *
***
```

## Smallest-Input Dry Run: N = 1

Input:

```text
1
```

The single cell is a boundary position.

Output:

```text
*
```

These cases confirm that the same condition works without special-case code.
