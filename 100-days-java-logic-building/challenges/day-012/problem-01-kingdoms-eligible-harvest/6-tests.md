# Test Cases — The Kingdom's Eligible Harvest

## Test strategy

The cases cover:

- a range with several qualifying values,
- a range with no qualifying values,
- a one-value range,
- a divisor larger than the range values,
- endpoint inclusion,
- a range where the first and last values qualify,
- the maximum supported values.

## Test 1 — Multiple qualifying values

**Input**
```text
1 10 2
```

**Expected output**
```text
5
```

**Reason:** `2, 4, 6, 8, 10` qualify.

## Test 2 — No qualifying values

**Input**
```text
8 12 20
```

**Expected output**
```text
0
```

**Reason:** No value in the range reaches a positive multiple of 20.

## Test 3 — Single value qualifies

**Input**
```text
6 6 3
```

**Expected output**
```text
1
```

**Reason:** The only inspected value is divisible by 3.

## Test 4 — Single value does not qualify

**Input**
```text
7 7 3
```

**Expected output**
```text
0
```

**Reason:** `7 % 3` is not zero.

## Test 5 — Divisor equals the first value

**Input**
```text
5 12 5
```

**Expected output**
```text
2
```

**Reason:** `5` and `10` qualify.

## Test 6 — Divisor larger than every value

**Input**
```text
1 9 10
```

**Expected output**
```text
0
```

**Reason:** No positive multiple of 10 lies in the range.

## Test 7 — Both endpoints qualify

**Input**
```text
12 24 6
```

**Expected output**
```text
3
```

**Reason:** `12`, `18`, and `24` qualify. This catches accidental exclusion of an endpoint.

## Test 8 — Maximum input values

**Input**
```text
1 1000000000 1000000000
```

**Expected output**
```text
1
```

**Reason:** Only one multiple of one billion lies in the range.

## Test 9 — Sample-range check

**Input**
```text
7 20 3
```

**Expected output**
```text
4
```

**Reason:** `9`, `12`, `15`, and `18` qualify.

## Output contract check

For every test, output exactly one integer and a newline. Do not print prompts, labels, or the qualifying values themselves.
