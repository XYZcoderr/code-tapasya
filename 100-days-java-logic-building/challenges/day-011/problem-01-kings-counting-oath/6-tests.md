# Test Cases — The King's Counting Oath

## Testing objective

The tests verify:

- the smallest valid input,
- a typical input,
- a larger input,
- inclusion of the upper endpoint,
- exact output formatting,
- correct accumulation.

Each test is independent. The expected output contains exactly two lines.

## Test 1 — Minimum valid input

**Input**
```text
1
```

**Expected output**
```text
1
1
```

**Why it matters:** Confirms that the loop executes once and includes the only valid number.

## Test 2 — Small odd input

**Input**
```text
5
```

**Expected output**
```text
1 2 3 4 5
15
```

**Why it matters:** Verifies sequence generation and accumulation over multiple iterations.

## Test 3 — Small even input

**Input**
```text
6
```

**Expected output**
```text
1 2 3 4 5 6
21
```

**Why it matters:** Ensures the logic does not accidentally depend on whether `N` is odd.

## Test 4 — Upper endpoint must be included

**Input**
```text
2
```

**Expected output**
```text
1 2
3
```

**Why it matters:** Detects the common `< n` versus `<= n` boundary error.

## Test 5 — Larger input

**Input**
```text
100
```

**Expected output**
```text
1 2 3 4 5 6 7 8 9 10 11 12 13 14 15 16 17 18 19 20 21 22 23 24 25 26 27 28 29 30 31 32 33 34 35 36 37 38 39 40 41 42 43 44 45 46 47 48 49 50 51 52 53 54 55 56 57 58 59 60 61 62 63 64 65 66 67 68 69 70 71 72 73 74 75 76 77 78 79 80 81 82 83 84 85 86 87 88 89 90 91 92 93 94 95 96 97 98 99 100
5050
```

**Why it matters:** Checks repeated updates over a longer sequence.

## Test 6 — Maximum constraint

**Input**
```text
10000
```

**Expected output**
The first line contains every integer from `1` through `10000`, in increasing order, separated by one space. The second line is:

```text
50005000
```

**Why it matters:** Verifies the maximum input and confirms that the specified sum fits in a Java `int`.

## Test 7 — No extra labels or prompts

**Input**
```text
3
```

**Expected output**
```text
1 2 3
6
```

**Why it matters:** Confirms the output contract. Text such as `Enter N:` or `Sum =` must not appear.

## Test 8 — No leading or trailing spaces on the sequence line

**Input**
```text
4
```

**Expected output**
```text
1 2 3 4
10
```

**Why it matters:** Checks the exact separator policy.

## Independent arithmetic check

For any positive `N`, the expected sum can be independently checked using:

$
\frac{N(N+1)}{2}
$

This formula is used here as a test oracle, not as the implementation approach for the primary problem.
