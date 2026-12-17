# Test Cases — The Volcanic Sample's Prime Signature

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
3
```

**Expected output**
```text
3
```

**Purpose:** Smallest odd prime.

## Test 3

**Input**
```text
4
```

**Expected output**
```text
2 2
```

**Purpose:** Smallest composite; repeated factor.

## Test 4

**Input**
```text
8
```

**Expected output**
```text
2 2 2
```

**Purpose:** Power of a prime.

## Test 5

**Input**
```text
12
```

**Expected output**
```text
2 2 3
```

**Purpose:** Two distinct prime factors with multiplicity.

## Test 6

**Input**
```text
36
```

**Expected output**
```text
2 2 3 3
```

**Purpose:** Perfect square with repeated factors.

## Test 7

**Input**
```text
49
```

**Expected output**
```text
7 7
```

**Purpose:** Odd prime square.

## Test 8

**Input**
```text
72
```

**Expected output**
```text
2 2 2 3 3
```

**Purpose:** Several repeated factors.

## Test 9

**Input**
```text
84
```

**Expected output**
```text
2 2 3 7
```

**Purpose:** Mixed factorization.

## Test 10

**Input**
```text
97
```

**Expected output**
```text
97
```

**Purpose:** Prime number.

## Test 11

**Input**
```text
360
```

**Expected output**
```text
2 2 2 3 3 5
```

**Purpose:** Canonical composite example.

## Test 12

**Input**
```text
2147483647
```

**Expected output**
```text
2147483647
```

**Purpose:** Largest signed 32-bit integer; prime.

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
