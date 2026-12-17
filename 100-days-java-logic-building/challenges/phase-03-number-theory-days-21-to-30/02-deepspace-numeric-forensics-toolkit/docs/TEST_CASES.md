# Test Cases — DeepSpace Numeric Forensics

## Test 1 — Standard input

Input:
```text
5832
```

Expected output:
```text
=== DEEPSPACE NUMERIC FORENSICS ===
INPUT: 5832
DIGITS: 4
DIGIT SUM: 18
REVERSED MAGNITUDE: 2385
PALINDROME: NO
REPEATED DIGIT SUM: 9
```

## Test 2 — Palindrome

Input: `1221`

Expected:
- DIGITS: 4
- DIGIT SUM: 6
- REVERSED MAGNITUDE: 1221
- PALINDROME: YES
- REPEATED DIGIT SUM: 6

## Test 3 — Zero

Input: `0`

Expected:
- DIGITS: 1
- DIGIT SUM: 0
- REVERSED MAGNITUDE: 0
- PALINDROME: YES
- REPEATED DIGIT SUM: 0

## Test 4 — Negative input

Input: `-120`

Expected:
- DIGITS: 3
- DIGIT SUM: 3
- REVERSED MAGNITUDE: 21
- PALINDROME: NO
- REPEATED DIGIT SUM: 3

## Test 5 — Minimum signed 32-bit integer

Input: `-2147483648`

Expected:
- DIGITS: 10
- DIGIT SUM: 47
- REVERSED MAGNITUDE: 8463847412
- PALINDROME: NO
- REPEATED DIGIT SUM: 2

## Test 6 — Out of range

Input: `2147483648`

Expected output:
```text
INPUT OUT OF RANGE
```
