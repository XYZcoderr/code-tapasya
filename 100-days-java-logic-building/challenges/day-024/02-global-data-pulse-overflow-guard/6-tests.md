# Test Cases — The Global Data Pulse Overflow Guard

Run each input independently. Match the expected output exactly.

## Test 1

**Input**
```text
1 1
```

**Expected output**
```text
1
```

**Purpose:** Smallest pair.

## Test 2

**Input**
```text
1 9223372036854775807
```

**Expected output**
```text
9223372036854775807
```

**Purpose:** Maximum value paired with one; exact result is representable.

## Test 3

**Input**
```text
2 4
```

**Expected output**
```text
4
```

**Purpose:** One value divides the other.

## Test 4

**Input**
```text
12 18
```

**Expected output**
```text
36
```

**Purpose:** Standard GCD/LCM calculation.

## Test 5

**Input**
```text
4000000000 6000000000
```

**Expected output**
```text
12000000000
```

**Purpose:** Large inputs with a large common divisor; divide before multiply.

## Test 6

**Input**
```text
3037000500 3037000501
```

**Expected output**
```text
OVERFLOW
```

**Purpose:** Coprime values whose product exceeds Long.MAX_VALUE.

## Test 7

**Input**
```text
9223372036854775807 2
```

**Expected output**
```text
OVERFLOW
```

**Purpose:** Maximum value times two after GCD reduction.

## Test 8

**Input**
```text
9223372036854775807 9223372036854775807
```

**Expected output**
```text
9223372036854775807
```

**Purpose:** Equal maximum inputs; result is still representable.

## Test 9

**Input**
```text
9223372036854775806 9223372036854775807
```

**Expected output**
```text
OVERFLOW
```

**Purpose:** Adjacent large values are coprime and their product is too large.

## Test 10

**Input**
```text
9223372036854775807 3
```

**Expected output**
```text
OVERFLOW
```

**Purpose:** Large product with a small multiplier.

## Test 11

**Input**
```text
6000000000000000000 3000000000000000000
```

**Expected output**
```text
6000000000000000000
```

**Purpose:** One input divides the other; no overflow.

## Test 12

**Input**
```text
7000000000000000000 7000000000000000000
```

**Expected output**
```text
7000000000000000000
```

**Purpose:** Equal large values.

## Coverage checklist

- [ ] Minimum values
- [ ] Equal values
- [ ] One value divides the other
- [ ] Coprime values
- [ ] Large shared factor
- [ ] Result larger than 32-bit range
- [ ] Exact maximum long result
- [ ] Overflowing result
- [ ] Exact output formatting
