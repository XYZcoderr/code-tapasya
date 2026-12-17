# Business Rules — DeepSpace Numeric Forensics

1. The minus sign is not a decimal digit.
2. Digit operations use the absolute magnitude.
3. Zero has exactly one digit.
4. The sum of digits of zero is zero.
5. Reversing zero produces zero.
6. Palindrome classification is defined only for non-negative input in this project; negative inputs produce `NO`.
7. Leading zeroes created by reversal are not represented in the numeric result. For example, reversing 120 produces 21.
8. Repeated digit sum stops when the value is between 0 and 9 inclusive.
9. The input must fit in a signed 32-bit integer.
10. The program uses `long` internally for magnitude and reversal so the magnitude of `Integer.MIN_VALUE` can be represented safely.
