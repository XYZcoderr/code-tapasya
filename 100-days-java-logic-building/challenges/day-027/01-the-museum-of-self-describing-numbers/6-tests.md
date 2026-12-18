# Test Cases — The Museum of Self-Describing Numbers

Run each input independently. The expected output must match exactly.

## Test 1

**Input**
```text
0
```

**Expected output**
```text
ARMSTRONG
```

**Purpose:** Zero is treated as a one-digit number.

## Test 2

**Input**
```text
1
```

**Expected output**
```text
ARMSTRONG
```

**Purpose:** Smallest positive single-digit value.

## Test 3

**Input**
```text
9
```

**Expected output**
```text
ARMSTRONG
```

**Purpose:** Largest single-digit value.

## Test 4

**Input**
```text
10
```

**Expected output**
```text
NOT ARMSTRONG
```

**Purpose:** Two-digit input; exponent must be two.

## Test 5

**Input**
```text
153
```

**Expected output**
```text
ARMSTRONG
```

**Purpose:** Classic three-digit Armstrong number.

## Test 6

**Input**
```text
154
```

**Expected output**
```text
NOT ARMSTRONG
```

**Purpose:** Near a known Armstrong value.

## Test 7

**Input**
```text
370
```

**Expected output**
```text
ARMSTRONG
```

**Purpose:** Three-digit Armstrong number.

## Test 8

**Input**
```text
371
```

**Expected output**
```text
ARMSTRONG
```

**Purpose:** Three-digit Armstrong number.

## Test 9

**Input**
```text
407
```

**Expected output**
```text
ARMSTRONG
```

**Purpose:** Three-digit Armstrong number.

## Test 10

**Input**
```text
9474
```

**Expected output**
```text
ARMSTRONG
```

**Purpose:** Four-digit Armstrong number.

## Test 11

**Input**
```text
9475
```

**Expected output**
```text
NOT ARMSTRONG
```

**Purpose:** Immediately after a four-digit Armstrong number.

## Test 12

**Input**
```text
1000000000
```

**Expected output**
```text
NOT ARMSTRONG
```

**Purpose:** Upper constraint boundary; uses ten-digit exponent and long arithmetic.

## Coverage checklist

- [ ] Zero input
- [ ] Single-digit inputs
- [ ] Two-digit non-Armstrong value
- [ ] Known three-digit Armstrong values
- [ ] Four-digit Armstrong value
- [ ] Candidate immediately adjacent to a known Armstrong value
- [ ] Digit-count transition
- [ ] Inclusive lower endpoint
- [ ] Inclusive upper endpoint
- [ ] Empty result range
- [ ] Upper constraint boundary
- [ ] Exact output formatting
