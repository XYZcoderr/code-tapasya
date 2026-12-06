# Test Cases — The Snowflake's Diamond Trail

## Test 1 — Minimum Input

Input:
```text
1
```

Expected output:
```text
*
```

## Test 2 — Two Levels

Input:
```text
2
```

Expected output:
```text
 *
***
 *
```

## Test 3 — Four Levels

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
 *****
  ***
   *
```

## Test 4 — Five Levels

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
 *******
  *****
   ***
    *
```

## Test 5 — Maximum Input

Input:
```text
100
```

Expected structure:

- Exactly 199 output lines.
- The first and last lines each contain one asterisk.
- The middle line is line 100 and contains 199 asterisks.
- The number of asterisks increases by two until the middle.
- The number of asterisks decreases by two after the middle.
- The first and last lines have 99 leading spaces.
- No line has trailing spaces.

## Validation Checklist

For every valid input `N`:

- Exactly `2 * N - 1` lines are printed.
- The first half contains `N` rows, including the middle.
- The second half contains `N - 1` rows.
- The middle row is printed once.
- The star count increases by two toward the middle.
- The star count decreases by two after the middle.
- Every row is centered using the correct number of leading spaces.
- No trailing spaces or extra blank lines are printed.

## Automated Test Oracle

Generate the expected rows using a row sequence:

`1, 2, ..., N, N - 1, ..., 2, 1`

For each row value `r`, generate:

- `N - r` leading spaces.
- `2 * r - 1` asterisks.

Compare every complete output line, including leading spaces.
