# Test Cases — The Greenhouse Window Frame

The test cases validate boundary behavior, interior spacing, and small dimensions.

## Test 1 — Single Cell

Input:
```text
1
```

Expected output:
```text
*
```

Reason: The only cell is a boundary cell.

## Test 2 — Two-by-Two Square

Input:
```text
2
```

Expected output:
```text
**
**
```

Reason: Every cell belongs to the boundary. No interior exists.

## Test 3 — Three-by-Three Square

Input:
```text
3
```

Expected output:
```text
***
* *
***
```

Reason: Only the center cell is interior.

## Test 4 — Four-by-Four Square

Input:
```text
4
```

Expected output:
```text
****
*  *
*  *
****
```

Reason: Each middle row has two boundary asterisks and two interior spaces.

## Test 5 — Five-by-Five Square

Input:
```text
5
```

Expected output:
```text
*****
*   *
*   *
*   *
*****
```

Reason: Each middle row has three interior spaces.

## Test 6 — Maximum Constraint

Input:
```text
100
```

Expected structure:

- Exactly 100 output lines.
- The first line contains 100 asterisks.
- The last line contains 100 asterisks.
- Every middle line starts and ends with an asterisk.
- Every middle line contains exactly 98 spaces between its two asterisks.
- Every line contains exactly 100 characters.

## Validation Checklist

- Exactly `N` lines are printed.
- Every line contains exactly `N` characters.
- The first and last rows contain only asterisks.
- Every middle row begins and ends with an asterisk.
- Every interior position is represented by one space.
- No labels or extra messages are printed.
- No row is shortened by skipping interior positions.

## Automated Test Oracle

For a given `N`, construct the expected character at each one-based coordinate `(row, column)`:

- `*` if `row == 1 || row == N || column == 1 || column == N`.
- A single space otherwise.

Compare the complete output against the generated expected grid. This verifies every cell, including whitespace.
