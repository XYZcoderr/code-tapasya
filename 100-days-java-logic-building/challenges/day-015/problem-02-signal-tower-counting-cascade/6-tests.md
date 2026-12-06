# Test Cases — The Signal Tower's Counting Cascade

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
2 3
```

## Test 3 — Four Rows

Input:
```text
4
```

Expected output:
```text
1
2 3
4 5 6
7 8 9 10
```

## Test 4 — Five Rows

Input:
```text
5
```

Expected output:
```text
1
2 3
4 5 6
7 8 9 10
11 12 13 14 15
```

## Test 5 — Maximum Input

Input:
```text
100
```

Expected structure:

- Exactly 100 rows.
- Row `r` contains exactly `r` numbers.
- The first number is `1`.
- Every next number is exactly one greater than the previous number, including across row boundaries.
- There are exactly `5050` printed numbers.
- The final number is `5050`.
- No row has a trailing space.

## Validation Checklist

For every valid input `N`:

- Exactly `N` rows are printed.
- Row `r` contains exactly `r` numbers.
- The first number is `1`.
- The sequence increases by one at every position.
- The sequence does not restart at row boundaries.
- Exactly one space separates adjacent values.
- No extra text or blank lines are printed.

## Automated Test Oracle

A robust checker can generate the expected output using a reference counter initialized to `1`.

For each row `r` from `1` through `N`:

1. Generate exactly `r` values.
2. Append the current expected number.
3. Increase the expected number by one.
4. Join values in the row with one space.
5. Compare the generated row with the program output.

This validates both the triangular row lengths and the continuity of the sequence.
