# Test Cases — Harborlight Fleet Operations

## Test 1 — Standard reporting window

Input:
```text
5 100
80 120 0 150 100
```

Expected output:
```text
=== HARBORLIGHT DAILY FLEET REPORT ===
DAY 1 | VEHICLES 80 | RUNNING TOTAL 80
DAY 2 | VEHICLES 120 | RUNNING TOTAL 200
DAY 3 | VEHICLES 0 | RUNNING TOTAL 200
DAY 4 | VEHICLES 150 | RUNNING TOTAL 350
DAY 5 | VEHICLES 100 | RUNNING TOTAL 450
TOTAL VEHICLES: 450
AVERAGE PER DAY (INTEGER): 90
DAYS ABOVE THRESHOLD: 2
ZERO-ACTIVITY DAYS: 1
MAXIMUM DAILY COUNT: 150
MINIMUM DAILY COUNT: 0
```

## Test 2 — All equal to threshold

Input:
```text
3 10
10 10 10
```

Expected properties:
- Above-threshold days: 0.
- Zero-activity days: 0.
- Maximum and minimum: 10.

## Test 3 — All zero

Input:
```text
4 0
0 0 0 0
```

Expected properties:
- Total: 0.
- Average: 0.
- Above-threshold days: 0.
- Zero-activity days: 4.
- Maximum and minimum: 0.

## Test 4 — One day

Input:
```text
1 5
8
```

Expected properties:
- Total: 8.
- Average: 8.
- Above-threshold days: 1.
- Minimum and maximum: 8.

## Test 5 — Invalid day count

Input:
```text
0 10
```

Expected output:
```text
INVALID INPUT
```

## Test 6 — Negative reading

Input:
```text
2 10
5 -1
```

Expected output ends with:
```text
INVALID INPUT
```
