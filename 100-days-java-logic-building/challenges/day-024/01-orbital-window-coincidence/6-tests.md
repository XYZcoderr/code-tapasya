# Test Cases — The Orbital Window Coincidence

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

**Purpose:** Both intervals are one.

## Test 2

**Input**
```text
1 2147483647
```

**Expected output**
```text
2147483647
```

**Purpose:** LCM with one.

## Test 3

**Input**
```text
2 3
```

**Expected output**
```text
6
```

**Purpose:** Small coprime inputs.

## Test 4

**Input**
```text
4 10
```

**Expected output**
```text
20
```

**Purpose:** Inputs share a factor.

## Test 5

**Input**
```text
6 8
```

**Expected output**
```text
24
```

**Purpose:** Classic periodic coincidence.

## Test 6

**Input**
```text
12 18
```

**Expected output**
```text
36
```

**Purpose:** Non-trivial GCD and LCM.

## Test 7

**Input**
```text
12 12
```

**Expected output**
```text
12
```

**Purpose:** Equal inputs.

## Test 8

**Input**
```text
7 9
```

**Expected output**
```text
63
```

**Purpose:** Coprime inputs.

## Test 9

**Input**
```text
21 6
```

**Expected output**
```text
42
```

**Purpose:** One input is not smaller than the other; order must not matter.

## Test 10

**Input**
```text
100 75
```

**Expected output**
```text
300
```

**Purpose:** Multiple shared factors.

## Test 11

**Input**
```text
2147483646 2147483647
```

**Expected output**
```text
4611686011984936962
```

**Purpose:** Large adjacent inputs; result exceeds 32-bit range but fits in long.

## Test 12

**Input**
```text
2147483647 2147483647
```

**Expected output**
```text
2147483647
```

**Purpose:** Maximum equal inputs.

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
