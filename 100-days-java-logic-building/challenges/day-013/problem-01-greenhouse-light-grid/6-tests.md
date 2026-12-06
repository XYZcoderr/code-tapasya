# Test Cases — The Greenhouse Light Grid

## Testing objective

Verify:

- the smallest grid,
- one row with multiple columns,
- multiple rows with one column,
- a non-square rectangle,
- a square rectangle,
- maximum dimensions,
- exact spacing and line boundaries.

## Test 1 — Single cell

**Input**
```text
1 1
```

**Expected output**
```text
*
```

**Why it matters:** Confirms both loops execute once.

## Test 2 — One row

**Input**
```text
1 4
```

**Expected output**
```text
* * * *
```

**Why it matters:** Confirms the inner loop controls the number of columns independently.

## Test 3 — One column

**Input**
```text
4 1
```

**Expected output**
```text
*
*
*
*
```

**Why it matters:** Confirms the outer loop controls the number of rows independently.

## Test 4 — Non-square rectangle

**Input**
```text
2 5
```

**Expected output**
```text
* * * * *
* * * * *
```

**Why it matters:** Detects accidental use of the same bound for both loops.

## Test 5 — Another non-square rectangle

**Input**
```text
3 2
```

**Expected output**
```text
* *
* *
* *
```

**Why it matters:** Checks the opposite orientation.

## Test 6 — Square grid

**Input**
```text
3 3
```

**Expected output**
```text
* * *
* * *
* * *
```

**Why it matters:** Checks a conventional square case.

## Test 7 — Maximum dimensions

**Input**
```text
100 100
```

**Expected output**

Exactly 100 lines. Every line contains exactly 100 stars separated by one space.

**Why it matters:** Checks the maximum permitted output size and total of 10,000 cells.

## Test 8 — No extra output

**Input**
```text
2 2
```

**Expected output**
```text
* *
* *
```

**Why it matters:** Confirms that there are no prompts, labels, blank lines, or trailing spaces.

## Output contract check

The number of output lines must equal `R`. Each line must contain exactly `C` stars. Do not print dimensions or explanatory text.
