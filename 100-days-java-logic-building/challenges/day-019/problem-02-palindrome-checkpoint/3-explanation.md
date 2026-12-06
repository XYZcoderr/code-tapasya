# Detailed explanation — The Palindrome Checkpoint

## 1. What is a numeric palindrome?

A decimal number is a palindrome when its digit sequence is identical from left to right and right to left.

Examples:
- `7337` is a palindrome.
- `121` is a palindrome.
- `7307` is not a palindrome.
- `10` is not a palindrome because its reverse is `01`, whose integer value is `1`.

The problem explicitly defines negative values as invalid. This avoids ambiguity about whether a minus sign should participate in a textual palindrome test.

## 2. Where this topic fits

This problem belongs to **repeated digit transformations**. It applies the digit extraction loop to a comparison problem. It follows digit counting and number reversal, and prepares learners for optimized palindrome checks and more advanced numeric algorithms.

Prerequisites:
- conditions and loops;
- integer division and remainder;
- variables and assignment;
- preserving an original value;
- understanding numeric type ranges.

## 3. Extracting and removing digits

For a non-negative integer:
- `number % 10` returns its final digit.
- `number / 10` removes that final digit.

For example, with `527`:
- remainder is `7`, quotient is `52`;
- next remainder is `2`, quotient is `5`;
- next remainder is `5`, quotient is `0`.

The digits are extracted from right to left.

## 4. Reconstructing the reversed value

Appending a digit to the right of a number requires shifting the existing digits one place left, then adding the new digit:

`reversed = reversed * 10 + digit`

Starting with zero and processing `527`:
- append `7`: reversed becomes `7`;
- append `2`: reversed becomes `72`;
- append `5`: reversed becomes `725`.

The original is a palindrome exactly when this reversed value equals the original.

## 5. Why preserve the original?

The working value is repeatedly divided by ten until it becomes zero. After that, it no longer contains the original number. A separate `original` variable is necessary for the final comparison.

This is a general design pattern: when an algorithm mutates or consumes its input, preserve a reference copy if the final result depends on the initial state.

## 6. Why negative numbers are rejected

The problem statement defines negative values as invalid. A negative sign appears only before the digits, so the numeric code is not symmetric under the stated rule. Rejecting negative values first makes the behavior unambiguous.

## 7. Why the reversed value uses long

A valid non-negative `int` can reverse to a value outside the `int` range. Using `long` prevents this overflow. The maximum input has ten digits, and any ten-digit reversed value is safely within the `long` range.

## 8. Loop invariant

At the beginning of each iteration:
- `remaining` contains the digits that have not yet been processed;
- `reversed` contains the processed digits in reverse order.

Each iteration transfers one digit from `remaining` to the end of `reversed`. Once `remaining` is zero, all digits have been processed and the reversed value is complete.

## 9. Common mistakes

- Forgetting to save the original input.
- Extracting after dividing, which skips the last digit.
- Appending with addition alone instead of multiplying by ten first.
- Using `int` for the reversed value without analyzing its range.
- Accidentally accepting negative values despite the problem's rule.
- Returning `NO` for zero because the loop executes zero times.
- Converting to a string despite the arithmetic-only requirement.

## 10. Transferable lessons

- A palindrome check can be expressed as equality between an original value and its reversal.
- A changing working variable and an unchanged reference variable serve different purposes.
- Numeric type selection is part of algorithm correctness.
- Problem statements must define edge-case behavior, especially for negative values and zero.

## 11. Prerequisites and next steps

**Before this problem:** digit extraction, integer division, remainder, loops, and conditions.

**Next:** reverse only half the digits, compare mirrored digits without constructing a full reverse, count mismatched digit pairs, and solve string palindrome problems with two pointers.
