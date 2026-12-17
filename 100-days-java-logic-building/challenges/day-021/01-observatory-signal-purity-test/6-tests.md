# Test Cases — The Observatory's Signal Purity Test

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

**Purpose:** Minimum int; negative values are not prime.

## Test 2

**Input**
```text
-7
```

**Expected output**
```text
NOT PRIME
```

**Purpose:** Negative value.

## Test 3

**Input**
```text
0
```

**Expected output**
```text
NOT PRIME
```

**Purpose:** Zero is not prime.

## Test 4

**Input**
```text
1
```

**Expected output**
```text
NOT PRIME
```

**Purpose:** One is not prime.

## Test 5

**Input**
```text
2
```

**Expected output**
```text
PRIME
```

**Purpose:** Smallest prime and only even prime.

## Test 6

**Input**
```text
3
```

**Expected output**
```text
PRIME
```

**Purpose:** Smallest odd prime.

## Test 7

**Input**
```text
4
```

**Expected output**
```text
NOT PRIME
```

**Purpose:** 2 × 2.

## Test 8

**Input**
```text
9
```

**Expected output**
```text
NOT PRIME
```

**Purpose:** 3 × 3.

## Test 9

**Input**
```text
25
```

**Expected output**
```text
NOT PRIME
```

**Purpose:** 5 × 5; square of a prime.

## Test 10

**Input**
```text
29
```

**Expected output**
```text
PRIME
```

**Purpose:** Prime with no divisor up to its square root.

## Test 11

**Input**
```text
49
```

**Expected output**
```text
NOT PRIME
```

**Purpose:** 7 × 7.

## Test 12

**Input**
```text
97
```

**Expected output**
```text
PRIME
```

**Purpose:** Prime.

## Test 13

**Input**
```text
2147483647
```

**Expected output**
```text
PRIME
```

**Purpose:** Largest signed 32-bit integer; prime.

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
