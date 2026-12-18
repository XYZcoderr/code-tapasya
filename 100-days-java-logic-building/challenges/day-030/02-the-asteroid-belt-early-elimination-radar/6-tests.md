# Test Cases

Run each input independently. Expected output must match exactly.

## Test 1

**Input**
```text
1 30 10
```

**Expected output**
```text
8
```

**Purpose:** Must match primary solution.

## Test 2

**Input**
```text
1 20 7
```

**Expected output**
```text
7
```

**Purpose:** Reference itself is not coprime with itself.

## Test 3

**Input**
```text
2 3 6
```

**Expected output**
```text
0
```

**Purpose:** Do not skip 2 or 3.

## Test 4

**Input**
```text
5 5 2
```

**Expected output**
```text
1
```

**Purpose:** Single qualifying value.

## Test 5

**Input**
```text
24 36 5
```

**Expected output**
```text
2
```

**Purpose:** Filter plus exact checks.

## Test 6

**Input**
```text
1 1 1
```

**Expected output**
```text
0
```

**Purpose:** One is not prime.

## Test 7

**Input**
```text
2 2 1
```

**Expected output**
```text
1
```

**Purpose:** Preserve exceptional prime two.

## Test 8

**Input**
```text
3 3 1
```

**Expected output**
```text
1
```

**Purpose:** Preserve exceptional prime three.

## Test 9

**Input**
```text
4 4 1
```

**Expected output**
```text
0
```

**Purpose:** Reject multiple of two.

## Test 10

**Input**
```text
9 9 1
```

**Expected output**
```text
0
```

**Purpose:** Reject multiple of three.

## Test 11

**Input**
```text
25 49 1
```

**Expected output**
```text
6
```

**Purpose:** Filter survivors still need primality testing.

## Test 12

**Input**
```text
999990 1000000 1
```

**Expected output**
```text
0
```

**Purpose:** Boundary interval with no primes.

## Coverage checklist

- [ ] Smallest interval
- [ ] Candidate one
- [ ] Prime and composite candidates
- [ ] Perfect-number definition
- [ ] Coprime and non-coprime candidates
- [ ] Reference value one
- [ ] Single-element interval
- [ ] Candidates two and three
- [ ] Multiples of two or three
- [ ] Filter survivors that are composite
- [ ] Upper constraint boundary
