# Test Cases — The Deep-Sea Reactor's Largest Prime Core

Run each input independently. The expected output must match exactly.

## Test 1

**Input**
```text
2
```

**Expected output**
```text
2
```

**Purpose:** Smallest prime input.

## Test 2

**Input**
```text
4
```

**Expected output**
```text
2
```

**Purpose:** Repeated factor 2.

## Test 3

**Input**
```text
8
```

**Expected output**
```text
2
```

**Purpose:** Power of 2; largest prime factor remains 2.

## Test 4

**Input**
```text
12
```

**Expected output**
```text
3
```

**Purpose:** Largest factor is prime 3, not composite divisor 6.

## Test 5

**Input**
```text
49
```

**Expected output**
```text
7
```

**Purpose:** Prime square.

## Test 6

**Input**
```text
72
```

**Expected output**
```text
3
```

**Purpose:** Repeated smaller prime factors.

## Test 7

**Input**
```text
97
```

**Expected output**
```text
97
```

**Purpose:** Prime input.

## Test 8

**Input**
```text
315
```

**Expected output**
```text
7
```

**Purpose:** 315 = 3 × 3 × 5 × 7.

## Test 9

**Input**
```text
630
```

**Expected output**
```text
7
```

**Purpose:** Several distinct and repeated prime factors.

## Test 10

**Input**
```text
1024
```

**Expected output**
```text
2
```

**Purpose:** Large power of 2.

## Test 11

**Input**
```text
2147483647
```

**Expected output**
```text
2147483647
```

**Purpose:** Large prime input.

## Test 12

**Input**
```text
2147483646
```

**Expected output**
```text
331
```

**Purpose:** Even input; factor out 2, then identify the largest prime factor of the remaining value.

## Coverage checklist

- [ ] Smallest prime
- [ ] Prime input
- [ ] Smallest composite
- [ ] Prime powers
- [ ] Repeated prime factors
- [ ] Multiple distinct prime factors
- [ ] Perfect square
- [ ] Large prime input
- [ ] Upper input constraint
- [ ] Exact output formatting
