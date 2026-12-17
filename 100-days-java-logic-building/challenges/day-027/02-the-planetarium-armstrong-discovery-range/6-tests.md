# Test Cases — The Planetarium's Armstrong Discovery Range

Run each input independently. The expected output must match exactly.

## Test 1

**Input**
```text
0 0
```

**Expected output**
```text
0
```

**Purpose:** Single-element range containing zero.

## Test 2

**Input**
```text
0 9
```

**Expected output**
```text
0 1 2 3 4 5 6 7 8 9
```

**Purpose:** All one-digit values qualify.

## Test 3

**Input**
```text
10 20
```

**Expected output**
```text
NONE
```

**Purpose:** Two-digit range with no Armstrong values.

## Test 4

**Input**
```text
0 20
```

**Expected output**
```text
0 1 2 3 4 5 6 7 8 9
```

**Purpose:** Checks zero and all one-digit candidates.

## Test 5

**Input**
```text
100 153
```

**Expected output**
```text
153
```

**Purpose:** One qualifying value at the upper endpoint.

## Test 6

**Input**
```text
100 500
```

**Expected output**
```text
153 370 371 407
```

**Purpose:** All four three-digit Armstrong values in this interval.

## Test 7

**Input**
```text
150 153
```

**Expected output**
```text
153
```

**Purpose:** Inclusive upper boundary.

## Test 8

**Input**
```text
154 369
```

**Expected output**
```text
NONE
```

**Purpose:** Gap between 153 and 370.

## Test 9

**Input**
```text
370 407
```

**Expected output**
```text
370 371 407
```

**Purpose:** Several results; verifies ordering and spacing.

## Test 10

**Input**
```text
900 999
```

**Expected output**
```text
NONE
```

**Purpose:** No three-digit Armstrong values in this interval.

## Test 11

**Input**
```text
1000 10000
```

**Expected output**
```text
1634 8208 9474
```

**Purpose:** Four-digit Armstrong values; 10000 is not Armstrong.

## Test 12

**Input**
```text
999990 1000000
```

**Expected output**
```text
NONE
```

**Purpose:** Upper constraint boundary; verifies digit-count transition to seven digits.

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
