# Related Questions and Interview Follow-ups — The Museum of Self-Describing Numbers

## 1. Why is the exponent equal to the number of digits?

That is the defining rule for Armstrong numbers in base ten. The exponent changes with the length of the representation.

## 2. Why is 153 Armstrong?

It has three digits and 1³ + 5³ + 3³ = 1 + 125 + 27 = 153.

## 3. Why is 9474 Armstrong?

It has four digits and 9⁴ + 4⁴ + 7⁴ + 4⁴ = 9474.

## 4. Why is zero treated as a one-digit number?

Its ordinary decimal representation contains one digit, 0. Therefore its digit-power sum is 0¹ = 0.

## 5. Are all single-digit non-negative integers Armstrong?

Yes. For any digit d, the digit count is one and d¹ equals d.

## 6. Why preserve the original input?

The extraction process repeatedly divides a working copy by ten. The original value is needed for the final equality comparison.

## 7. Why avoid Math.pow for this task?

The comparison is exact integer arithmetic. Floating-point calculations can produce approximation or rounding behavior. Repeated multiplication is exact for the bounded values here.

## 8. Why use long for the sum?

The input is bounded by one billion, but 9 raised to the tenth power exceeds the maximum int value. The sum must therefore use a wider type.

## 9. What is the difference between an Armstrong number and a palindrome?

A palindrome reads the same in reverse. An Armstrong number is defined by the sum of digit powers. The properties are independent.

## 10. How would the definition change in another number base?

For a base-b representation, use its digits and raise each digit to the number of base-b digits. The digit extraction divisor and remainder would use b instead of 10.

