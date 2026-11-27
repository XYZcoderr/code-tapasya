# Test Cases — The Kingdom's Number Oracle

The tests cover all three logical categories, values immediately around zero, and both ends of the stated input range.

| Test | Input | Expected output | Purpose |
|---|---:|---|---|
| 1 | `125` | `SURPLUS` | Ordinary positive value |
| 2 | `-48` | `SHORTFALL` | Ordinary negative value |
| 3 | `0` | `BALANCED` | Exact zero boundary |
| 4 | `1` | `SURPLUS` | Smallest positive integer |
| 5 | `-1` | `SHORTFALL` | Negative integer closest to zero |
| 6 | `1000000000` | `SURPLUS` | Maximum allowed input |
| 7 | `-1000000000` | `SHORTFALL` | Minimum allowed input |

## Test 1

**Input**
```text
125
```
**Expected output**
```text
SURPLUS
```

## Test 2

**Input**
```text
-48
```
**Expected output**
```text
SHORTFALL
```

## Test 3

**Input**
```text
0
```
**Expected output**
```text
BALANCED
```

## Test 4

**Input**
```text
1
```
**Expected output**
```text
SURPLUS
```

## Test 5

**Input**
```text
-1
```
**Expected output**
```text
SHORTFALL
```

## Test 6

**Input**
```text
1000000000
```
**Expected output**
```text
SURPLUS
```

## Test 7

**Input**
```text
-1000000000
```
**Expected output**
```text
SHORTFALL
```

## What These Tests Establish

- All three required outcomes are exercised.
- Zero is tested explicitly.
- Values immediately adjacent to zero are tested.
- Both constraint limits are tested.
- The program produces exactly one permitted uppercase status.

## Suggested Manual Check

Compile and run `Main.java` once for each row. For example, input `0` should produce exactly `BALANCED` on standard output, with no prompt or extra message.
