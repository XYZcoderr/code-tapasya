# Dry Run — The Aurora Light Pyramid

## Example Input

```text
4
```

The outer loop runs for rows `1`, `2`, `3`, and `4`.

For each row, the program prints leading spaces first and asterisks second.

## Row 1

- `row = 1`
- Spaces required: `4 - 1 = 3`
- Stars required: `2 * 1 - 1 = 1`

Output built:

```text
   *
```

## Row 2

- `row = 2`
- Spaces required: `4 - 2 = 2`
- Stars required: `2 * 2 - 1 = 3`

Output built:

```text
  ***
```

## Row 3

- `row = 3`
- Spaces required: `4 - 3 = 1`
- Stars required: `2 * 3 - 1 = 5`

Output built:

```text
 *****
```

## Row 4

- `row = 4`
- Spaces required: `4 - 4 = 0`
- Stars required: `2 * 4 - 1 = 7`

Output built:

```text
*******
```

## Final Output

```text
   *
  ***
 *****
*******
```

## Iteration Summary

| Row | Space-loop executions | Star-loop executions | Characters before newline |
|---:|---:|---:|---:|
| 1 | 3 | 1 | 4 |
| 2 | 2 | 3 | 5 |
| 3 | 1 | 5 | 6 |
| 4 | 0 | 7 | 7 |

## Smallest-Input Dry Run

Input:

```text
1
```

- Leading spaces: `1 - 1 = 0`
- Asterisks: `2 * 1 - 1 = 1`

Output:

```text
*
```

The same formulas work for the smallest valid input without special-case code.
