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

**Purpose:** Zero exponent convention.

## Test 2

**Input**
```text
0 5 7
```

**Expected output**
```text
0
```

**Purpose:** Zero base, positive exponent.

## Test 3

**Input**
```text
1 1000000 97
```

**Expected output**
```text
1
```

**Purpose:** Identity base and large exponent.

## Test 4

**Input**
```text
2 10 1000
```

**Expected output**
```text
24
```

**Purpose:** Standard modular power.

## Test 5

**Input**
```text
7 0 13
```

**Expected output**
```text
1
```

**Purpose:** Exponent zero.

## Test 6

**Input**
```text
10 3 6
```

**Expected output**
```text
4
```

**Purpose:** Composite modulus.

## Test 7

**Input**
```text
5 3 1
```

**Expected output**
```text
0
```

**Purpose:** Modulus one.

## Test 8

**Input**
```text
999999999 2 1000000000
```

**Expected output**
```text
1
```

**Purpose:** Large base and modulus.

## Test 9

**Input**
```text
999999999 100 999999937
```

**Expected output**
```text
860420009
```

**Purpose:** Large exponent.

## Test 10

**Input**
```text
123456789 999 1000000007
```

**Expected output**
```text
278066246
```

**Purpose:** Large exponent and prime modulus.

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
