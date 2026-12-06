# Test Cases — The Metro Station Staircase Display

## Testing objective

Verify:

- the smallest triangle,
- a two-row triangle,
- a typical triangle,
- correct growth by one symbol per row,
- maximum height,
- exact spacing and line count.

## Test 1 — Minimum height

**Input**
```text
1
```

**Expected output**
```text
*
```

**Why it matters:** Confirms the smallest valid pattern.

## Test 2 — Two rows

**Input**
```text
2
```

**Expected output**
```text
*
* *
```

**Why it matters:** Confirms that the second row contains two stars.

## Test 3 — Four rows

**Input**
```text
4
```

**Expected output**
```text
*
* *
* * *
* * * *
```

**Why it matters:** Checks the full increasing relationship.

## Test 4 — Three rows

**Input**
```text
3
```

**Expected output**
```text
*
* *
* * *
```

**Why it matters:** Detects accidental use of a fixed inner-loop bound.

## Test 5 — Five rows

**Input**
```text
5
```

**Expected output**
```text
*
* *
* * *
* * * *
* * * * *
```

**Why it matters:** Confirms that each additional row adds exactly one star.

## Test 6 — Maximum height

**Input**
```text
100
```

**Expected output**

Exactly 100 lines. Line 1 contains one star, line 2 contains two stars, and line 100 contains 100 stars.

The total number of stars is:

$
\frac{100 \times 101}{2} = 5050
$

**Why it matters:** Verifies the maximum permitted height and total output count.

## Test 7 — No labels or prompts

**Input**
```text
2
```

**Expected output**
```text
*
* *
```

**Why it matters:** Confirms exact output formatting.

## Test 8 — Row lengths are increasing

**Input**
```text
6
```

**Expected output**

Six lines with star counts `1, 2, 3, 4, 5, 6`, respectively.

**Why it matters:** Verifies the invariant that row `i` contains exactly `i` stars.

## Output contract check

The output must contain exactly `N` lines. Line `i` must contain exactly `i` stars. There must be one space between stars and no leading or trailing spaces.
