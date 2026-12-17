# Test Cases — The Forest Canopy: Coprime Population Count

Run each input independently. Expected output must match exactly.

## Test 1

**Input**
```text
1 1 1
```

**Expected output**
```text
1
```

**Purpose:** Single candidate and K = 1.

## Test 2

**Input**
```text
1 10 10
```

**Expected output**
```text
4
```

**Purpose:** Values coprime with 10 in a familiar interval.

## Test 3

**Input**
```text
5 12 6
```

**Expected output**
```text
3
```

**Purpose:** Only 5, 7, and 11 are coprime with 6.

## Test 4

**Input**
```text
10 20 7
```

**Expected output**
```text
10
```

**Purpose:** In the interval 10 through 20, only 14 is not coprime with 7; nine qualify.

## Test 5

**Input**
```text
8 8 15
```

**Expected output**
```text
1
```

**Purpose:** Single-element interval.

## Test 6

**Input**
```text
12 12 12
```

**Expected output**
```text
0
```

**Purpose:** Candidate equals K greater than one.

## Test 7

**Input**
```text
1 20 1
```

**Expected output**
```text
20
```

**Purpose:** Every positive integer is coprime with 1.

## Test 8

**Input**
```text
1 20 2
```

**Expected output**
```text
10
```

**Purpose:** Exactly the odd values are coprime with 2.

## Test 9

**Input**
```text
14 28 14
```

**Expected output**
```text
6
```

**Purpose:** Every candidate is a multiple of K.

## Test 10

**Input**
```text
1 100 30
```

**Expected output**
```text
26
```

**Purpose:** Count values not divisible by 2, 3, or 5.

## Test 11

**Input**
```text
999990 1000000 999999937
```

**Expected output**
```text
11
```

**Purpose:** Large reference value greater than all candidates; all candidates are coprime unless divisible by it, which none are.

## Test 12

**Input**
```text
1 1000000 2147483647
```

**Expected output**
```text
1000000
```

**Purpose:** Large prime reference exceeds all candidates; every candidate is coprime.

## Coverage checklist

- [ ] Smallest valid values
- [ ] One as an input
- [ ] Equal inputs
- [ ] Both composite but coprime
- [ ] Shared factor
- [ ] Consecutive values
- [ ] Large values
- [ ] Inclusive endpoints
- [ ] Single-element interval
- [ ] K = 1
- [ ] No qualifying candidates
- [ ] Maximum constraints
