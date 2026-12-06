# Test Cases — The Royal Scribe's Mathematical Shortcut

## Testing objective

The tests verify:

- the smallest valid input,
- normal inputs,
- both odd and even endpoints,
- the largest input constraint,
- correct use of a wide numeric type,
- exact output format,
- agreement between the two methods.

For every valid input, the expected verification word is `MATCH`.

## Test 1 — Minimum valid input

**Input**
```text
1
```

**Expected output**
```text
1
1
MATCH
```

**Why it matters:** Checks the smallest range and both calculation paths.

## Test 2 — Small odd input

**Input**
```text
5
```

**Expected output**
```text
15
15
MATCH
```

**Why it matters:** Checks a typical odd endpoint.

## Test 3 — Small even input

**Input**
```text
10
```

**Expected output**
```text
55
55
MATCH
```

**Why it matters:** Checks a typical even endpoint.

## Test 4 — A value immediately above the minimum

**Input**
```text
2
```

**Expected output**
```text
3
3
MATCH
```

**Why it matters:** Detects off-by-one errors in the loop.

## Test 5 — Medium input

**Input**
```text
1000
```

**Expected output**
```text
500500
500500
MATCH
```

**Why it matters:** Exercises a longer iterative calculation.

## Test 6 — Maximum input constraint

**Input**
```text
1000000000
```

**Expected output**
```text
500000000500000000
500000000500000000
MATCH
```

**Why it matters:** Verifies the maximum mathematical result and use of Java `long`.

**Execution note:** The required iterative method performs one billion iterations. The test is mathematically valid but may take a noticeable amount of time on a constrained execution environment. The formula itself is constant-time.

## Test 7 — Exact output contract

**Input**
```text
3
```

**Expected output**
```text
6
6
MATCH
```

**Why it matters:** Confirms that the program prints exactly three lines without labels or prompts.

## Test 8 — Odd input with a known result

**Input**
```text
99
```

**Expected output**
```text
4950
4950
MATCH
```

**Why it matters:** Checks another odd endpoint and a result that is easy to verify independently.

## Independent expected-value calculation

For each test, calculate the expected result independently using:

$
S = \frac{N(N+1)}{2}
$

The iterative implementation must not be used to generate the expected result for the formula path. The purpose is to catch defects by comparing distinct calculations.
