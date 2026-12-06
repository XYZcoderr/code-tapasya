# Test Cases — The Royal Festival's Double-Qualified Days

## Test strategy

The tests cover all important logical combinations:

- neither condition is true,
- only the first is true,
- only the second is true,
- both are true,
- equal divisors,
- one divisor is a multiple of the other,
- no qualifying values,
- inclusive endpoints.

## Test 1 — Several values satisfy both

**Input**
```text
1 30 2 3
```

**Expected output**
```text
5
```

**Reason:** `6, 12, 18, 24, 30` qualify.

## Test 2 — Only one qualifying value

**Input**
```text
1 10 2 5
```

**Expected output**
```text
1
```

**Reason:** Only `10` is divisible by both 2 and 5.

## Test 3 — Range begins and ends around qualifying values

**Input**
```text
5 15 2 3
```

**Expected output**
```text
2
```

**Reason:** `6` and `12` qualify.

## Test 4 — No qualifying values

**Input**
```text
1 10 4 6
```

**Expected output**
```text
0
```

**Reason:** The first positive value divisible by both is 12, outside the range.

## Test 5 — Equal divisors

**Input**
```text
1 20 4 4
```

**Expected output**
```text
5
```

**Reason:** `4, 8, 12, 16, 20` satisfy both identical requirements.

## Test 6 — One divisor is a multiple of the other

**Input**
```text
1 20 2 4
```

**Expected output**
```text
5
```

**Reason:** The values divisible by both are the multiples of 4: `4, 8, 12, 16, 20`.

## Test 7 — Single-value range qualifies

**Input**
```text
12 12 3 4
```

**Expected output**
```text
1
```

**Reason:** 12 is divisible by both 3 and 4.

## Test 8 — Single-value range does not qualify

**Input**
```text
10 10 2 3
```

**Expected output**
```text
0
```

**Reason:** 10 is divisible by 2 but not by 3.

## Test 9 — One divisor is larger than the range

**Input**
```text
1 100 101 2
```

**Expected output**
```text
0
```

**Reason:** No value in the range is divisible by 101.

## Test 10 — Maximum range and divisors

**Input**
```text
1 1000000000 1000000000 1
```

**Expected output**
```text
1
```

**Reason:** Only one billion is divisible by one billion; every integer is divisible by one.

## Test 11 — Both endpoints qualify

**Input**
```text
6 30 2 3
```

**Expected output**
```text
5
```

**Reason:** `6, 12, 18, 24, 30` all qualify. The first and last values must both be included.

## Output contract check

Every test must produce exactly one integer. Do not print which values qualified, labels, prompts, or intermediate condition results.
