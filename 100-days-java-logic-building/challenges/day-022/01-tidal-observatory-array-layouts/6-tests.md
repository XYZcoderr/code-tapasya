# Test Cases — The Tidal Observatory's Array Layouts

Run each input independently. Output must match exactly.

## Test 1

**Input**
```text
1
```

**Expected output**
```text
1
```

**Purpose:** Smallest allowed input; 1 is its own only divisor.

## Test 2

**Input**
```text
2
```

**Expected output**
```text
1 2
```

**Purpose:** Smallest prime.

## Test 3

**Input**
```text
4
```

**Expected output**
```text
1 2 4
```

**Purpose:** Perfect square; root must appear once.

## Test 4

**Input**
```text
6
```

**Expected output**
```text
1 2 3 6
```

**Purpose:** Two distinct factor pairs.

## Test 5

**Input**
```text
12
```

**Expected output**
```text
1 2 3 4 6 12
```

**Purpose:** Several divisors.

## Test 6

**Input**
```text
16
```

**Expected output**
```text
1 2 4 8 16
```

**Purpose:** Power of two; several factor pairs and a square root.

## Test 7

**Input**
```text
25
```

**Expected output**
```text
1 5 25
```

**Purpose:** Odd perfect square.

## Test 8

**Input**
```text
36
```

**Expected output**
```text
1 2 3 4 6 9 12 18 36
```

**Purpose:** Canonical paired-factor example.

## Test 9

**Input**
```text
49
```

**Expected output**
```text
1 7 49
```

**Purpose:** Square-root boundary.

## Test 10

**Input**
```text
97
```

**Expected output**
```text
1 97
```

**Purpose:** Prime number.

## Test 11

**Input**
```text
100
```

**Expected output**
```text
1 2 4 5 10 20 25 50 100
```

**Purpose:** Composite with multiple factor pairs.

## Test 12

**Input**
```text
2147483647
```

**Expected output**
```text
1 2147483647
```

**Purpose:** Upper constraint; prime input.

## Coverage checklist

- [ ] Minimum input (1)
- [ ] Prime input
- [ ] Small composite
- [ ] Perfect-square input
- [ ] Non-square composite
- [ ] Multiple factor pairs
- [ ] Upper constraint
- [ ] Exact output formatting
