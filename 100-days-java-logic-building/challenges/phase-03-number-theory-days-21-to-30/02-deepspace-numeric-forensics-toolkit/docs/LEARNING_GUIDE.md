# Learning Guide — DeepSpace Numeric Forensics

## Prerequisites

- Integer division
- Remainder operator
- `while` loops
- Conditions
- Numeric types and range awareness

## Transferable mental model

A number can be processed as a stream of digits. Remainder reveals the next digit from the right; integer division advances the remaining prefix.

## Common mistakes

- Forgetting that zero has one digit.
- Using `% 10` without updating the number.
- Updating the number before extracting the current digit.
- Building the reverse in the wrong direction.
- Treating the minus sign as a digit.
- Using `int` for a magnitude that can be 2,147,483,648.
- Failing to make progress in a repeated transformation.
- Stopping repeated digit sum too early.

## Why `long` matters

The absolute value of the minimum 32-bit integer cannot be represented as a positive `int`. Reading into `long` allows the magnitude to be represented safely.

## Exercises

1. Count even digits.
2. Count occurrences of a target digit.
3. Find the largest digit.
4. Find the smallest digit.
5. Check whether digits are strictly increasing from left to right.
6. Reverse while preserving a negative sign.
7. Compare repeated digit sum with the digital-root formula, after learning modular arithmetic.

## Interview questions

1. Why does `% 10` extract the last digit?
2. Why does `/ 10` remove the last digit?
3. Why is zero a special case in digit counting?
4. Why can reversing a number remove trailing zeroes?
5. What is the loop's termination condition?
6. Why is `long` required for the minimum 32-bit integer's magnitude?
