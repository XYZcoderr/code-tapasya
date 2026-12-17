# Test Cases — The Navigation Beacon: Coprimality Check

Run each input independently. Expected output must match exactly.

## Test 1

**Input**
```text
1 1
```

**Expected output**
```text
COPRIME
```

**Purpose:** The smallest valid pair.

## Test 2

**Input**
```text
1 2147483647
```

**Expected output**
```text
COPRIME
```

**Purpose:** One is coprime with every positive integer.

## Test 3

**Input**
```text
2 3
```

**Expected output**
```text
COPRIME
```

**Purpose:** Two distinct primes.

## Test 4

**Input**
```text
8 9
```

**Expected output**
```text
COPRIME
```

**Purpose:** Both composite, but coprime.

## Test 5

**Input**
```text
14 25
```

**Expected output**
```text
COPRIME
```

**Purpose:** No shared prime factor.

## Test 6

**Input**
```text
18 24
```

**Expected output**
```text
NOT COPRIME
```

**Purpose:** Shared divisor 6.

## Test 7

**Input**
```text
35 64
```

**Expected output**
```text
COPRIME
```

**Purpose:** Different prime-factor sets.

## Test 8

**Input**
```text
81 153
```

**Expected output**
```text
NOT COPRIME
```

**Purpose:** Shared divisor 9.

## Test 9

**Input**
```text
17 17
```

**Expected output**
```text
NOT COPRIME
```

**Purpose:** Equal positive inputs greater than one.

## Test 10

**Input**
```text
2147483646 2147483647
```

**Expected output**
```text
COPRIME
```

**Purpose:** Large consecutive integers are coprime.

## Test 11

**Input**
```text
2147483646 1073741823
```

**Expected output**
```text
NOT COPRIME
```

**Purpose:** One value divides the other.

## Test 12

**Input**
```text
46368 75025
```

**Expected output**
```text
COPRIME
```

**Purpose:** Consecutive Fibonacci numbers; consecutive terms are coprime.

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
