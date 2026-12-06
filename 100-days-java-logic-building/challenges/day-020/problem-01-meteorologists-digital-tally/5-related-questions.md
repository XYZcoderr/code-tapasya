# Related Questions and Follow-up Practice

These questions extend the exact digit-processing idea used in this problem.

## Level 1 — Strengthen the basics

1. **Count the Digits:** Given a non-negative integer, count how many decimal digits it contains. Define the answer for zero as one digit.
2. **Find the Largest Digit:** Print the largest digit present in the number.
3. **Find the Smallest Digit:** Print the smallest digit present in the number.
4. **Count Zeroes:** Count how many zero digits occur in the number, including zero itself as one zero digit.
5. **Count Occurrences:** Given `N` and a digit `D`, count how many times `D` appears in `N`.

## Level 2 — Combine conditions and accumulation

6. **Even Digit Sum:** Calculate the sum of only the even digits.
7. **Odd Digit Count:** Count the digits whose values are odd.
8. **Digit Product:** Multiply all digits. Define how zero affects the result.
9. **Sum of Digits at Alternate Positions:** Starting from the rightmost digit, sum digits at positions 1, 3, 5, and so on.
10. **Difference of Alternating Digit Sums:** Calculate the difference between the sum of digits at odd positions and even positions.

## Level 3 — Reason about transformations

11. **Reverse an Integer:** Reconstruct the number in reverse digit order.
12. **Integer Palindrome:** Determine whether a non-negative integer reads identically from both directions.
13. **Repeated Digit Sum:** Continue calculating digit sums until one digit remains.
14. **Digital Root:** Derive a constant-time mathematical formula for the final repeated digit sum, then compare it with the loop-based solution.
15. **Digit Frequency Table:** Count the frequency of every digit from zero through nine.

## Interview follow-up questions

### Why does `% 10` return the last digit?

Because an integer divided by 10 can be represented as `10 × quotient + remainder`, and the remainder is exactly the units digit in base 10.

### Why does `/ 10` remove the last digit?

For non-negative integers, integer division by 10 discards the final decimal digit.

### Can the same idea work in another number base?

Yes. In base `b`, the last digit is `number % b`, and removing it is `number / b`. The digit range becomes zero through `b - 1`.

### What is the loop invariant?

The accumulated sum plus the digit sum of the remaining number equals the digit sum of the original number.

### What is the time complexity?

If the input has `d` decimal digits, the loop takes `O(d)` time and `O(1)` auxiliary space.
