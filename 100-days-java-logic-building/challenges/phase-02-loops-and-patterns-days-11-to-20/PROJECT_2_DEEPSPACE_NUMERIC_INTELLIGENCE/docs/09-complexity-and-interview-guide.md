# 9. Complexity and Interview Guide

Let d be the number of decimal digits.

| Operation | Time | Auxiliary space |
|---|---:|---:|
| Count digits | O(d) | O(1) |
| Sum digits | O(d) | O(1) |
| Reverse | O(d) | O(1) |
| Palindrome | O(d) | O(1) |
| Repeated digit sum | O(d) | O(1) |

For a Java int, d is at most 10. More generally, each digit-processing pass consumes one digit, and repeated digit-sum passes quickly reduce the digit count.

## Interview questions
1. Why use `% 10`? It extracts the units digit.
2. Why use `/ 10`? Integer division removes the units digit for a non-negative magnitude.
3. Why use `do-while` for digit count? Zero still has one digit.
4. Why use `long` for the magnitude? The absolute value of Integer.MIN_VALUE is not representable as an int.
5. Why can reversing a valid int overflow? Reversing changes place values and can create a larger magnitude.
6. What is the digit-sum invariant? Processed sum plus remaining digit sum equals the original digit sum.
7. Why does the stabilizer terminate? Each multi-digit positive value is greater than its digit sum.
8. Can digital root be computed by a formula? Yes, but this capstone intentionally implements the repeated process with loops.

## Common mistakes
Updating before extracting, failing to reduce the remaining number, counting zero as zero digits, using `Math.abs` on an int minimum, accumulating reverse in an int, not resetting sum between passes, and stopping after only one digit-sum pass.
