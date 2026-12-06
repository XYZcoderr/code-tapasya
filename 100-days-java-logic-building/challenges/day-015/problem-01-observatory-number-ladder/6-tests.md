# Test Cases — The Observatory's Number Ladder

## Test 1 — Minimum Input

Input:
```text
1
```

Expected output:
```text
1
```

## Test 2 — Two Rows

Input:
```text
2
```

Expected output:
```text
1
2 2
```

## Test 3 — Four Rows

Input:
```text
4
```

Expected output:
```text
1
2 2
3 3 3
4 4 4 4
```

## Test 4 — Five Rows

Input:
```text
5
```

Expected output:
```text
1
2 2
3 3 3
4 4 4 4
5 5 5 5 5
```

## Test 5 — Maximum Input

Input:
```text
9
```

Expected output:
```text
1
2 2
3 3 3
4 4 4 4
5 5 5 5 5
6 6 6 6 6 6
7 7 7 7 7 7 7
8 8 8 8 8 8 8 8
9 9 9 9 9 9 9 9 9
```

## Validation Checklist

For every valid input `N`:

- Exactly `N` rows are printed.
- Row `r` contains exactly `r` values.
- Every value in row `r` is the integer `r`.
- Exactly one space separates adjacent values.
- No row begins or ends with a space.
- No extra blank line or label is printed.

## Automated Test Oracle

For each row number `r` from `1` through `N`, the expected row is the decimal representation of `r`, repeated exactly `r` times and joined with one space.

Compare every output row against this expected row. This catches incorrect row bounds, incorrect printed values, and separator mistakes.
