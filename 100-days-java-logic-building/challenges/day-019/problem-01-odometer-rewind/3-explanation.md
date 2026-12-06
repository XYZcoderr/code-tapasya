# Detailed explanation — The Odometer Rewind

## 1. The underlying task

We are not reversing text. We are transforming a numeric value by repeatedly extracting its rightmost decimal digit and constructing a new number.

For example, the digits of `48270` are processed in this order: `0`, `7`, `2`, `8`, `4`. Appending them one by one constructs `7284`.

## 2. Where this topic fits

This is a **repeated digit transformation** problem. It builds directly on digit counting and prepares you for digit sums, palindrome checks, digit frequency, and number manipulation.

Prerequisites:
- integer variables and assignment;
- `while` loops;
- integer division;
- remainder;
- signed integer representation;
- basic range analysis.

## 3. The two fundamental operations

For a decimal integer `number`:

- `number % 10` extracts the final digit.
- `number / 10` removes the final digit.

For `527`, the remainder is `7` and the quotient is `52`. The same principle applies repeatedly until the quotient becomes zero.

Think of a number as a row of digit tiles. The remainder reveals the rightmost tile; division removes it from the working number.

## 4. Appending a digit

Suppose the reversed result currently contains `34`, and the next extracted digit is `7`.

Multiplying by ten shifts `34` left by one decimal position: `340`. Adding `7` produces `347`.

Therefore:

`newResult = oldResult * 10 + digit`

This formula is the core of arithmetic number reversal.

## 5. Why the original input can be changed

For this problem, the only required output is the reversed value. We do not need to compare against the original later, so the input variable itself can serve as the shrinking working value.

Contrast this with palindrome checking, where the original must be preserved for a final comparison.

## 6. Negative values

Java's remainder has the sign of the dividend. For example:
- `-350 % 10` is `0`;
- `-35 % 10` is `-5`;
- `-3 % 10` is `-3`.

Appending these signed digits produces `-53`. No absolute-value conversion is needed. This also avoids the unsafe attempt to negate `Integer.MIN_VALUE`.

## 7. Overflow is part of correctness

A valid input does not guarantee that its reversed value fits in the same type. Reversing a ten-digit number can produce a value larger than `2,147,483,647`.

Java integer overflow does not automatically produce an error. It wraps to another value, which would silently produce an incorrect answer.

The solution checks the boundary before multiplying and adding. The positive final digit limit is `7`; the negative final digit limit is `-8`, because the signed `int` range is asymmetric.

## 8. Loop invariant

At the start of every iteration:
- `number` contains exactly the digits not yet processed;
- `reversed` contains the processed digits in reverse order.

One iteration transfers one digit from the working number to the reversed result. This preserves the relationship. When `number` becomes zero, every original digit has been processed.

## 9. Common mistakes

- Adding the extracted digit without multiplying the result by ten first.
- Dividing the number before extracting its last digit.
- Forgetting that trailing zeroes become leading zeroes and disappear in the integer result.
- Taking the absolute value of the minimum integer.
- Checking overflow after the unsafe multiplication.
- Assuming the reversed result always fits because the input fits.

## 10. Transferable lessons and next steps

The reusable pattern is: extract with `% 10`, process the digit, remove it with `/ 10`.

Next, use this pattern for digit sum, digit frequency, largest digit, palindrome checking, and reversing only half a number. For every numeric transformation, define overflow behavior explicitly.
