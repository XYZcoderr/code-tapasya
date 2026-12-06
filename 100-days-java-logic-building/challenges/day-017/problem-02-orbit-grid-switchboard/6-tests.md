# Test Cases — The Orbit Grid Switchboard

## Test 1 — Single Cell

Input:
```text
1 1
```

Expected output:
```text
A
```

## Test 2 — Single Row

Input:
```text
1 5
```

Expected output:
```text
ASASA
```

## Test 3 — Single Column

Input:
```text
4 1
```

Expected output:
```text
A
S
A
S
```

## Test 4 — Three Rows and Six Columns

Input:
```text
3 6
```

Expected output:
```text
ASASAS
SASASA
ASASAS
```

## Test 5 — Four Rows and Three Columns

Input:
```text
4 3
```

Expected output:
```text
ASA
SAS
ASA
SAS
```

## Test 6 — Maximum Dimensions

Input:
```text
100 100
```

Expected structure:

- Exactly 100 lines.
- Every line contains exactly 100 characters.
- The top-left character is `A`.
- Every horizontal and vertical pair of neighboring cells has different symbols.
- Even coordinate sums produce `A`.
- Odd coordinate sums produce `S`.

## Validation Checklist

- Exactly `R` rows are printed.
- Every row contains exactly `C` characters.
- Only `A` and `S` appear.
- The top-left cell is `A`.
- Horizontal neighbors differ.
- Vertical neighbors differ.
- Non-square dimensions are handled correctly.
- No spaces or labels are printed.

## Automated Test Oracle

For every coordinate `(row, column)`:

- Expected character is `A` if `(row + column) % 2 == 0`.
- Expected character is `S` otherwise.

Compare the complete output with the generated `R` by `C` grid. Include tests where `R = 1`, `C = 1`, `R > C`, and `C > R` to verify independent dimension handling.
