# 6. Examples and Dry Runs

## Digit count: 50802
| Remaining before | Removed digit | Count after | Remaining after |
|---:|---:|---:|---:|
| 50802 | 2 | 1 | 5080 |
| 5080 | 0 | 2 | 508 |
| 508 | 8 | 3 | 50 |
| 50 | 0 | 4 | 5 |
| 5 | 5 | 5 | 0 |
Output: 5.

## Digit sum: 58304
| Remaining | Digit | Sum after | Remaining after |
|---:|---:|---:|---:|
| 58304 | 4 | 4 | 5830 |
| 5830 | 0 | 4 | 583 |
| 583 | 3 | 7 | 58 |
| 58 | 8 | 15 | 5 |
| 5 | 5 | 20 | 0 |
Output: 20.

## Reverse: -120
Magnitude processing: 120 → extract 0, reversed 0; remaining 12 → extract 2, reversed 2; remaining 1 → extract 1, reversed 21. Apply negative sign: -21.

## Palindrome: 1221
Reverse steps: 1 → 12 → 122 → 1221. Reversed value equals original, so true.

## Stabilizer: 9875
```text
9875 → 29 → 11 → 2
```
Output: 2.

## Maximum integer reverse
Input `2147483647` reverses mathematically to `7463847412`, outside the Java int range. Output `OVERFLOW`.

## Minimum integer safety
`-2147483648` cannot be made positive as an `int`. Convert to `long` before calculating its magnitude.
