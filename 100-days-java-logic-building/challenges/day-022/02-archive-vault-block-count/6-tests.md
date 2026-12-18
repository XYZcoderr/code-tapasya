# Test Cases — The Archive Vault's Block-Size Audit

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

**Purpose:** One has one positive divisor.

## Test 2

**Input**
```text
2
```

**Expected output**
```text
2
```

**Purpose:** Prime has two divisors.

## Test 3

**Input**
```text
4
```

**Expected output**
```text
3
```

**Purpose:** Square: 1, 2, 4; root counted once.

## Test 4

**Input**
```text
6
```

**Expected output**
```text
4
```

**Purpose:** Two distinct factor pairs.

## Test 5

**Input**
```text
9
```

**Expected output**
```text
3
```

**Purpose:** Odd perfect square.

## Test 6

**Input**
```text
12
```

**Expected output**
```text
6
```

**Purpose:** Six positive divisors.

## Test 7

**Input**
```text
16
```

**Expected output**
```text
5
```

**Purpose:** Powers of two have a predictable divisor count.

## Test 8

**Input**
```text
25
```

**Expected output**
```text
3
```

**Purpose:** Square-root pair contributes one.

## Test 9

**Input**
```text
36
```

**Expected output**
```text
9
```

**Purpose:** Nine divisors; classic mixed pairs and midpoint.

## Test 10

**Input**
```text
49
```

**Expected output**
```text
3
```

**Purpose:** Square root equals 7.

## Test 11

**Input**
```text
100
```

**Expected output**
```text
9
```

**Purpose:** Several factor pairs.

## Test 12

**Input**
```text
2147483647
```

**Expected output**
```text
2
```

**Purpose:** Large prime; only 1 and itself.

## Coverage checklist

- [ ] Minimum input (1)
- [ ] Prime input
- [ ] Small composite
- [ ] Perfect-square input
- [ ] Non-square composite
- [ ] Multiple factor pairs
- [ ] Upper constraint
- [ ] Exact output formatting
