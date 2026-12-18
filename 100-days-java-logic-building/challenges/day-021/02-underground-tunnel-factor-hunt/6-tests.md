# Test Cases — The Underground Tunnel Factor Hunt

Run each input independently. The expected output is exact, including line breaks.

## Test 1

**Input**
```text
-2147483648
```

**Expected output**
```text
NOT PRIME
```

**Purpose:** Negative boundary.

## Test 2

**Input**
```text
0
```

**Expected output**
```text
NOT PRIME
```

**Purpose:** Zero.

## Test 3

**Input**
```text
1
```

**Expected output**
```text
NOT PRIME
```

**Purpose:** One.

## Test 4

**Input**
```text
2
```

**Expected output**
```text
PRIME
```

**Purpose:** Smallest prime.

## Test 5

**Input**
```text
4
```

**Expected output**
```text
COMPOSITE
2 2
```

**Purpose:** Smallest composite; square boundary.

## Test 6

**Input**
```text
9
```

**Expected output**
```text
COMPOSITE
3 3
```

**Purpose:** Odd perfect square.

## Test 7

**Input**
```text
35
```

**Expected output**
```text
COMPOSITE
5 7
```

**Purpose:** Composite with two distinct factors.

## Test 8

**Input**
```text
49
```

**Expected output**
```text
COMPOSITE
7 7
```

**Purpose:** The divisor equals the square root; equality is essential.

## Test 9

**Input**
```text
77
```

**Expected output**
```text
COMPOSITE
7 11
```

**Purpose:** First divisor in increasing order is 7.

## Test 10

**Input**
```text
121
```

**Expected output**
```text
COMPOSITE
11 11
```

**Purpose:** Larger prime square.

## Test 11

**Input**
```text
97
```

**Expected output**
```text
PRIME
```

**Purpose:** Prime.

## Test 12

**Input**
```text
2147483647
```

**Expected output**
```text
PRIME
```

**Purpose:** Large prime; exercises the full square-root search.

## Test coverage checklist

- [ ] Values below zero
- [ ] Zero and one
- [ ] Smallest prime
- [ ] Smallest composite
- [ ] Odd prime and odd composite
- [ ] Perfect squares
- [ ] A composite with distinct factors
- [ ] A prime near the upper constraint
- [ ] Exact output formatting
