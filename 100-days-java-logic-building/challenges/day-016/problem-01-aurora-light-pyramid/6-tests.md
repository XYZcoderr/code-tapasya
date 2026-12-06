# Test Cases — The Aurora Light Pyramid

## Test 1 — Minimum Input

Input:
```text
1
```

Expected output:
```text
*
```

## Test 2 — Two Rows

Input:
```text
2
```

Expected output:
```text
 *
***
```

## Test 3 — Four Rows

Input:
```text
4
```

Expected output:
```text
   *
  ***
 *****
*******
```

## Test 4 — Five Rows

Input:
```text
5
```

Expected output:
```text
    *
   ***
  *****
 *******
*********
```

## Test 5 — Maximum Input

Input:
```text
100
```

Expected structure:

- Exactly 100 lines.
- Row `r` starts with exactly `100 - r` spaces.
- Row `r` contains exactly `2 * r - 1` asterisks.
- The last row contains 199 asterisks.
- No line has trailing spaces.

## Validation Checklist

For each row `r`:

- Leading-space count equals `N - r`.
- Asterisk count equals `2 * r - 1`.
- The line ends with an asterisk.
- No characters appear after the final asterisk.
- Exactly one newline separates consecutive rows.
- Exactly `N` rows are printed.

## Automated Test Oracle

For every row `r`, construct the expected line as:

- `N - r` space characters.
- Followed by `2 * r - 1` asterisk characters.

Compare the complete line, including leading spaces. A checker that trims whitespace would fail to validate centering correctly.
