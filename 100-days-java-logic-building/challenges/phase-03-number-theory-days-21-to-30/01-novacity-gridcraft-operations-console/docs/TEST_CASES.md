# Test Cases — NovaCity GridCraft

## Test 1 — Standard dimensions

Input:
```text
3 4 4 3
```

Expected output:
```text
=== NOVACITY GRIDCRAFT ===
1. CHECKERBOARD
# . # .
. # . #
# . # .
2. HOLLOW CITY BLOCK
* * * *
*     *
*     *
* * * *
3. ROW NUMBER LADDER
1
2 2
3 3 3
4. CENTERED PYRAMID
  *
 ***
*****
5. DIAMOND
  *
 ***
*****
 ***
  *
```

## Test 2 — Single-cell edge cases

Input:
```text
1 1 1 1
```

Expected properties:
- Checkerboard contains one `#`.
- Hollow square contains one `*`.
- Ladder contains one `1`.
- Pyramid contains one `*`.
- Diamond contains one `*`.

## Test 3 — Non-square checkerboard

Input:
```text
2 5 2 2
```

Expected checkerboard:
```text
# . # . #
. # . # .
```

## Test 4 — Two-by-two hollow frame

Input:
```text
2 2 2 1
```

Expected hollow square:
```text
* *
* *
```

## Coverage

- [x] Rectangular dimensions
- [x] Odd and even row-column parity
- [x] Boundary-only frame
- [x] Single-cell frame
- [x] Row-dependent repetition
- [x] Centered pyramid
- [x] Diamond middle row printed once
