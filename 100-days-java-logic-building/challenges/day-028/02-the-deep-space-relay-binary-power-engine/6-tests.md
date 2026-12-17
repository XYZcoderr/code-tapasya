# Test Cases

Run each input independently. The output must match exactly.

## Test 1

**Input**
```text
0 0 9
```

**Expected output**
```text
1
```

**Purpose:** Zero exponent.

## Test 2

**Input**
```text
0 999999999999 11
```

**Expected output**
```text
0
```

**Purpose:** Zero base and positive exponent.

## Test 3

**Input**
```text
1 9000000000000000000 97
```

**Expected output**
```text
1
```

**Purpose:** Maximum exponent and identity base.

## Test 4

**Input**
```text
2 10 1000
```

**Expected output**
```text
24
```

**Purpose:** Known modular power.

## Test 5

**Input**
```text
3 13 17
```

**Expected output**
```text
12
```

**Purpose:** Odd exponent.

## Test 6

**Input**
```text
7 0 13
```

**Expected output**
```text
1
```

**Purpose:** Exponent zero.

## Test 7

**Input**
```text
5 117 19
```

**Expected output**
```text
1
```

**Purpose:** Composite modulus.

## Test 8

**Input**
```text
999999999 9000000000000000000 1000000000
```

**Expected output**
```text
1
```

**Purpose:** Large exponent and composite modulus.

## Test 9

**Input**
```text
123456789 1000000000000000000 1000000007
```

**Expected output**
```text
228100152
```

**Purpose:** Large exponent and prime modulus.

## Test 10

**Input**
```text
999999999 8999999999999999999 999999937
```

**Expected output**
```text
945945475
```

**Purpose:** Near-maximum exponent.

## Coverage checklist

- [ ] Zero base and zero exponent
- [ ] Zero base with positive exponent
- [ ] Exponent zero
- [ ] Modulus one
- [ ] Composite modulus
- [ ] Prime modulus
- [ ] Large base
- [ ] Large exponent
- [ ] Odd exponent
- [ ] Even exponent
- [ ] Maximum constraints
