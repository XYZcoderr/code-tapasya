# Detailed explanation — The Deep-Space Telemetry Decoder

## 1. Define the thing being counted

We count decimal digits in the ordinary written form of the integer:

- `583` has three digits.
- `5003` has four digits, including both zeroes.
- `-91` has two digits; the minus sign is excluded.
- `0` has one digit.

## 2. Where this topic fits

This is a foundational **digit-processing** problem. It combines variables, conditions, `while` loops, integer division, and signed integer behavior. It prepares you for digit sum, digit frequency, largest digit, number reversal, and integer palindrome problems.

## 3. First-principles observation

In base ten, integer division by 10 discards the final decimal digit. For example:

`5837 → 583 → 58 → 5 → 0`

Each transition removes exactly one digit. Counting transitions therefore counts digits. Imagine peeling the rightmost tile from a row of numbered tiles: each peel contributes one.

## 4. Why a while loop?

The number of digits is not known before processing the input. A `while` loop repeats the same operation until the remaining value becomes zero. The loop body must both divide the number and increment the counter. If division is omitted, the loop does not progress; if the increment is omitted, removed digits are not counted.

## 5. Why zero is special

For input `0`, the condition `number != 0` is false immediately. The loop executes zero times, but the representation `0` contains one digit. Return one before the loop.

This is a general problem-solving habit: inspect the smallest or empty-looking input and decide whether it contributes a result even when no loop iteration occurs.

## 6. Negative values and integer boundaries

Java integer division truncates toward zero:

- `-583 / 10` becomes `-58`;
- `-58 / 10` becomes `-5`;
- `-5 / 10` becomes `0`.

The same loop therefore works for positive and negative inputs. The minus sign is not counted.

Avoid `Math.abs(number)` as a universal preprocessing step. The minimum Java `int`, `-2147483648`, has a positive magnitude that cannot fit in an `int` (the maximum is `2147483647`). Keeping the signed value and dividing it avoids this overflow problem.

## 7. Loop invariant

At the beginning of each iteration, `count` equals the number of digits already removed from the original value. The current `number` is the remaining prefix. One iteration removes exactly one digit and increments the count once, preserving this relationship. When the remaining value reaches zero, all original digits have been removed and `count` is the answer.

## 8. Common mistakes

- Returning zero for input zero.
- Counting the minus sign.
- Forgetting that internal zeroes are digits.
- Calling `Math.abs` on the minimum `int`.
- Using floating-point division instead of integer division.
- Forgetting to update the number inside the loop, creating an infinite loop.
- Assuming a zero digit is not meaningful.

## 9. Reusable digit-processing pattern

For later problems, use this structure:

1. Inspect the final digit with `number % 10` when the task needs the digit.
2. Remove it with `number / 10`.
3. Repeat until the remaining number is zero.

Today, we count removals. In later exercises, the same loop can sum digits, count a target digit, find the largest digit, or construct a reversed number.

## 10. Prerequisites and next steps

**Before this problem:** integer variables, conditions, `while` loops, integer division, and remainder.

**After this problem:** digit sum, digit frequency, largest digit, reversing an integer, palindrome checks, and overflow-safe arithmetic.
