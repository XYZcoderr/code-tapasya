# Problem Statement — DeepSpace Numeric Forensics

## Context

A deep-space relay emits a numeric signal identifier. The monitoring console needs to inspect the decimal representation of that identifier without converting it into a string or storing its digits.

## Objective

Given one signed 32-bit integer, report:
- number of decimal digits in its magnitude
- sum of those digits
- reversed magnitude
- whether the original non-negative number is a palindrome
- repeated digit sum until one digit remains

## Functional requirements

- FR-1: Accept one integer in the signed 32-bit range.
- FR-2: Count decimal digits; zero has one digit.
- FR-3: Sum all decimal digits.
- FR-4: Reverse the magnitude using arithmetic.
- FR-5: A negative input is not considered a palindrome in this project's convention.
- FR-6: Repeatedly sum digits of the digit sum until one digit remains.
- FR-7: Reject input outside the signed 32-bit range.

## Business interpretation

The program analyzes the magnitude for digit operations. The sign is preserved in the displayed input, but not included as a digit.

## Non-functional requirements

- Standard Java only.
- Constant auxiliary space.
- Clear output labels.
- Arithmetic digit processing, not string conversion.

## Constraints

Input is read as `long` and accepted only if it lies between `Integer.MIN_VALUE` and `Integer.MAX_VALUE`.
