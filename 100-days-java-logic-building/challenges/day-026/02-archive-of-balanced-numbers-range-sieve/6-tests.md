# Test Cases — The Archive of Balanced Numbers

Run each input independently. The expected output must match exactly.

## Test 1

**Input**
```text
1 1
```

**Expected output**
```text
NONE
```

**Purpose:** The only number is 1, which is not perfect.

## Test 2

**Input**
```text
1 5
```

**Expected output**
```text
NONE
```

**Purpose:** The smallest perfect number, 6, is outside the range.

## Test 3

**Input**
```text
1 6
```

**Expected output**
```text
6
```

**Purpose:** Inclusive upper boundary contains 6.

## Test 4

**Input**
```text
6 6
```

**Expected output**
```text
6
```

**Purpose:** Single-element range containing a perfect number.

## Test 5

**Input**
```text
7 27
```

**Expected output**
```text
NONE
```

**Purpose:** Range excludes both 6 and 28.

## Test 6

**Input**
```text
1 28
```

**Expected output**
```text
6 28
```

**Purpose:** Two perfect numbers, including the upper endpoint.

## Test 7

**Input**
```text
29 495
```

**Expected output**
```text
NONE
```

**Purpose:** No perfect number lies strictly between 28 and 496.

## Test 8

**Input**
```text
1 500
```

**Expected output**
```text
6 28 496
```

**Purpose:** First three perfect numbers.

## Test 9

**Input**
```text
496 496
```

**Expected output**
```text
496
```

**Purpose:** Single-element range containing the third perfect number.

## Test 10

**Input**
```text
497 1000
```

**Expected output**
```text
NONE
```

**Purpose:** No perfect number in this interval.

## Test 11

**Input**
```text
1 10000
```

**Expected output**
```text
6 28 496 8128
```

**Purpose:** Includes the fourth perfect number.

## Test 12

**Input**
```text
999900 1000000
```

**Expected output**
```text
NONE
```

**Purpose:** Upper range boundary; no perfect number in this interval.

## Coverage checklist

- [ ] Minimum input / range
- [ ] Smallest perfect number
- [ ] Known perfect numbers
- [ ] Abundant number
- [ ] Deficient number
- [ ] Perfect-square divisor pair
- [ ] Inclusive lower and upper bounds
- [ ] Range containing no perfect number
- [ ] Multiple results in ascending order
- [ ] Upper constraints
- [ ] Exact output formatting
