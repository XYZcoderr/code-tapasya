# Test Cases — The Lighthouse Ledger: Perfect Number Audit

Run each input independently. The expected output must match exactly.

## Test 1

**Input**
```text
1
```

**Expected output**
```text
NOT PERFECT
```

**Purpose:** The empty proper-divisor sum is zero.

## Test 2

**Input**
```text
2
```

**Expected output**
```text
NOT PERFECT
```

**Purpose:** The only proper divisor is 1.

## Test 3

**Input**
```text
3
```

**Expected output**
```text
NOT PERFECT
```

**Purpose:** The only proper divisor is 1.

## Test 4

**Input**
```text
6
```

**Expected output**
```text
PERFECT
```

**Purpose:** Smallest perfect number.

## Test 5

**Input**
```text
12
```

**Expected output**
```text
NOT PERFECT
```

**Purpose:** Abundant number: proper-divisor sum is 16.

## Test 6

**Input**
```text
28
```

**Expected output**
```text
PERFECT
```

**Purpose:** Second perfect number.

## Test 7

**Input**
```text
36
```

**Expected output**
```text
NOT PERFECT
```

**Purpose:** Proper-divisor sum is 55, not 36.

## Test 8

**Input**
```text
496
```

**Expected output**
```text
PERFECT
```

**Purpose:** Third perfect number.

## Test 9

**Input**
```text
945
```

**Expected output**
```text
NOT PERFECT
```

**Purpose:** Abundant number with many divisors.

## Test 10

**Input**
```text
33550336
```

**Expected output**
```text
PERFECT
```

**Purpose:** A larger known perfect number; exercises factor-pair enumeration.

## Test 11

**Input**
```text
2147483647
```

**Expected output**
```text
NOT PERFECT
```

**Purpose:** Upper input boundary; prime number has proper-divisor sum 1.

## Test 12

**Input**
```text
2147483646
```

**Expected output**
```text
NOT PERFECT
```

**Purpose:** Large even input; validates long accumulation and boundary handling.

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
