# Test Cases — The Lighthouse Checkerboard

## Test 1 — Minimum Input

Input:
```text
1
```

Expected output:
```text
X
```

## Test 2 — Two-by-Two Grid

Input:
```text
2
```

Expected output:
```text
XO
OX
```

## Test 3 — Three-by-Three Grid

Input:
```text
3
```

Expected output:
```text
XOX
OXO
XOX
```

## Test 4 — Four-by-Four Grid

Input:
```text
4
```

Expected output:
```text
XOXO
OXOX
XOXO
OXOX
```

## Test 5 — Five-by-Five Grid

Input:
```text
5
```

Expected output:
```text
XOXOX
OXOXO
XOXOX
OXOXO
XOXOX
```

## Test 6 — Maximum Input

Input:
```text
100
```

Expected structure:

- Exactly 100 output lines.
- Every line contains exactly 100 characters.
- The top-left character is `X`.
- Every horizontal and vertical pair of adjacent cells contains different symbols.
- Every cell with an even coordinate sum contains `X`.
- Every cell with an odd coordinate sum contains `O`.

## Validation Checklist

- Exactly `N` rows are printed.
- Every row contains exactly `N` symbols.
- Only `X` and `O` appear.
- The top-left cell is `X`.
- Horizontal neighbors differ.
- Vertical neighbors differ.
- No spaces or labels are printed.

## Automated Test Oracle

For every one-based coordinate `(row, column)`, generate:

- `X` if `(row + column) % 2 == 0`.
- `O` otherwise.

Compare every output character with the generated expected grid. This verifies all positions rather than checking only the first row.
