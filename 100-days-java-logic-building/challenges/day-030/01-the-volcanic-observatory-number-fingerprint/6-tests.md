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

**Purpose:** Mixed classifications.

## Test 2

**Input**
```text
1 10 6
```

**Expected output**
```text
2
```

**Purpose:** Shared factors.

## Test 3

**Input**
```text
10 20 1
```

**Expected output**
```text
4
```

**Purpose:** K equals one.

## Test 4

**Input**
```text
2 2 3
```

**Expected output**
```text
1
```

**Purpose:** Single qualifying candidate.

## Test 5

**Input**
```text
4 4 7
```

**Expected output**
```text
0
```

**Purpose:** Single composite candidate.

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
6 6 5
```

**Expected output**
```text
0
```

**Purpose:** Six is perfect and not prime.

## Test 8

**Input**
```text
2 10 2
```

**Expected output**
```text
3
```

**Purpose:** Only 3 and 5 qualify.

## Test 9

**Input**
```text
20 30 7
```

**Expected output**
```text
2
```

**Purpose:** Two qualifying primes.

## Test 10

**Input**
```text
90 100 11
```

**Expected output**
```text
1
```

**Purpose:** Only 97 qualifies.

## Test 11

**Input**
```text
99990 100000 1
```

**Expected output**
```text
1
```

**Purpose:** Only 99991 is prime in this interval.

## Test 12

**Input**
```text
1 100 30
```

**Expected output**
```text
22
```

**Purpose:** Coprimality excludes primes 2, 3, and 5.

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
