# 1. Problem Statement — DeepSpace Numeric Intelligence Toolkit

## Background
A deep-space telemetry station receives integer diagnostic readings. For this learning project, the station needs a compact console utility that can inspect the decimal digits of a reading and apply simple transformations.

## Problem
Build a menu-driven Java program with these operations:
1. Count decimal digits.
2. Calculate the sum of decimal digits.
3. Reverse the digits of a signed 32-bit integer, preserving its sign and detecting overflow.
4. Check whether a non-negative integer is a decimal palindrome.
5. Repeatedly calculate digit sums until a single digit remains.

## Users
A telemetry trainee enters a numeric reading and chooses the analysis operation.

## Success criteria
- Zero is treated as a one-digit number.
- Digit operations use arithmetic, not string conversion.
- Leading zeroes created by reversal disappear naturally as part of integer representation.
- Reverse overflow is detected before an unsafe multiplication/addition.
- Negative palindrome inputs are rejected by the stated rule.
- Repeated digit sum stops at a value from 0 through 9.
- Every loop has a clear progress condition.

## Out of scope
Parsing raw telemetry text, network protocols, persistence, cryptography, real satellite hardware, and advanced number theory implementation.
