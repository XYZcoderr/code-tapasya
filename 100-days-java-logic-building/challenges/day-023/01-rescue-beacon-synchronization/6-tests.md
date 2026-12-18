# Test Cases — The Rescue Beacon Synchronization

Run each input independently. The expected output must match exactly.

## Test 1

**Input**
```text
1 1
```

**Expected output**
```text
1
```

**Purpose:** Both inputs are one.

## Test 2

**Input**
```text
1 2147483647
```

**Expected output**
```text
1
```

**Purpose:** One is always coprime with every positive integer.

## Test 3

**Input**
```text
2 4
```

**Expected output**
```text
2
```

**Purpose:** One number divides the other.

## Test 4

**Input**
```text
18 30
```

**Expected output**
```text
6
```

**Purpose:** Standard shared-factor example.

## Test 5

**Input**
```text
42 56
```

**Expected output**
```text
14
```

**Purpose:** Several common divisors.

## Test 6

**Input**
```text
25 25
```

**Expected output**
```text
25
```

**Purpose:** Equal values.

## Test 7

**Input**
```text
17 29
```

**Expected output**
```text
1
```

**Purpose:** Coprime values.

## Test 8

**Input**
```text
100 80
```

**Expected output**
```text
20
```

**Purpose:** Larger shared factor.

## Test 9

**Input**
```text
2147483647 1
```

**Expected output**
```text
1
```

**Purpose:** Upper boundary paired with one.

## Test 10

**Input**
```text
2147483646 2147483647
```

**Expected output**
```text
1
```

**Purpose:** Adjacent large integers are coprime.

## Test 11

**Input**
```text
144 233
```

**Expected output**
```text
1
```

**Purpose:** Consecutive Fibonacci numbers; exercises a longer Euclidean chain.

## Test 12

**Input**
```text
1836311903 1134903170
```

**Expected output**
```text
1
```

**Purpose:** Large consecutive Fibonacci values within signed 32-bit range.

## Coverage checklist

- [ ] Minimum positive values
- [ ] Equal inputs
- [ ] One input divides the other
- [ ] Coprime inputs
- [ ] Multiple common divisors
- [ ] Large values
- [ ] Fibonacci-style Euclidean chain
- [ ] Exact output formatting
