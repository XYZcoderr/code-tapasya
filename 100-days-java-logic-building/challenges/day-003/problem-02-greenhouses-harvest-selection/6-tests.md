# Test Cases — The Greenhouse's Harvest Selection

Input format: `L R A B`. Output every value in the inclusive range divisible by both A and B, or `NONE`.

## Test Matrix

| Test | Input | Expected output | Purpose |
|---|---|---|---|
| 1 | `1 50 3 5` | `15 30 45` | Several matches |
| 2 | `10 20 4 7` | `NONE` | No matches |
| 3 | `20 30 5 6` | `30` | One match |
| 4 | `12 12 3 4` | `12` | Single-value range |
| 5 | `1 10 1 3` | `3 6 9` | Divisor one |
| 6 | `1 20 2 4` | `4 8 12 16 20` | One divisor is a multiple of the other |
| 7 | `1 30 4 6` | `12 24` | Common multiples |
| 8 | `14 14 2 7` | `14` | Identical endpoints |
| 9 | `15 30 5 6` | `30` | Upper endpoint qualifies |
| 10 | `16 30 5 6` | `30` | Upper endpoint must be included |
| 11 | `1 10 11 13` | `NONE` | Divisors exceed range values |
| 12 | `99990 100000 2 5` | `99990 100000` | Large values |

## Detailed Cases

```text
Input:
1 50 3 5
Expected:
15 30 45
```

```text
Input:
10 20 4 7
Expected:
NONE
```

```text
Input:
20 30 5 6
Expected:
30
```

```text
Input:
12 12 3 4
Expected:
12
```

```text
Input:
1 10 1 3
Expected:
3 6 9
```

```text
Input:
1 20 2 4
Expected:
4 8 12 16 20
```

```text
Input:
1 30 4 6
Expected:
12 24
```

```text
Input:
14 14 2 7
Expected:
14
```

```text
Input:
15 30 5 6
Expected:
30
```

```text
Input:
16 30 5 6
Expected:
30
```

```text
Input:
1 10 11 13
Expected:
NONE
```

```text
Input:
99990 100000 2 5
Expected:
99990 100000
```

## Test-Design Lesson

Tests should distinguish AND from OR, inclusive from exclusive traversal, one match from many, and an empty result from a nonempty result. Include a match at the upper endpoint to expose an off-by-one loop error.
