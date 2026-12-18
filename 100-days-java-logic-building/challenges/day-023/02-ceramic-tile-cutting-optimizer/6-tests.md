# Test Cases — The Ceramic Tile Cutting Optimizer

Run each input independently. The expected output must match exactly.

## Test 1

**Input**
```text
1 1
```

**Expected output**
```text
1 1 1
```

**Purpose:** Minimum equal inputs.

## Test 2

**Input**
```text
1 100
```

**Expected output**
```text
1 1 100
```

**Purpose:** One dimension is one.

## Test 3

**Input**
```text
84 60
```

**Expected output**
```text
12 7 5
```

**Purpose:** Standard shared tile size.

## Test 4

**Input**
```text
18 30
```

**Expected output**
```text
6 3 5
```

**Purpose:** Common factors with different counts.

## Test 5

**Input**
```text
17 29
```

**Expected output**
```text
1 17 29
```

**Purpose:** Coprime inputs.

## Test 6

**Input**
```text
25 25
```

**Expected output**
```text
25 1 1
```

**Purpose:** Equal dimensions.

## Test 7

**Input**
```text
144 96
```

**Expected output**
```text
48 3 2
```

**Purpose:** Larger shared divisor.

## Test 8

**Input**
```text
100 75
```

**Expected output**
```text
25 4 3
```

**Purpose:** Both dimensions divisible by 25.

## Test 9

**Input**
```text
2147483647 1
```

**Expected output**
```text
1 2147483647 1
```

**Purpose:** Upper boundary with one.

## Test 10

**Input**
```text
2147483646 2147483647
```

**Expected output**
```text
1 2147483646 2147483647
```

**Purpose:** Adjacent large dimensions.

## Test 11

**Input**
```text
48 180
```

**Expected output**
```text
12 4 15
```

**Purpose:** Non-trivial factor structure.

## Test 12

**Input**
```text
270 192
```

**Expected output**
```text
6 45 32
```

**Purpose:** GCD with different prime-factor composition.

## Coverage checklist

- [ ] Minimum positive values
- [ ] Equal inputs
- [ ] One input divides the other
- [ ] Coprime inputs
- [ ] Multiple common divisors
- [ ] Large values
- [ ] Fibonacci-style Euclidean chain
- [ ] Exact output formatting
