# Related questions and extensions — The Deep-Space Telemetry Decoder

1. Why does integer division by 10 remove the last decimal digit?
2. Why does the loop work for negative values in Java?
3. Why is `Math.abs(Integer.MIN_VALUE)` unsafe?
4. How would you count the zero digits in an integer?
5. How would you calculate the sum of all digits without strings?
6. How would you reverse an integer while checking for overflow?
7. How would the method change for binary or hexadecimal digits?

## Suggested progression

1. **Digit sum:** add `number % 10` before removing the digit.
2. **Digit frequency:** compare the extracted digit with a target and increment a frequency.
3. **Largest digit:** maintain the largest digit seen so far.
4. **Reverse integer:** append extracted digits to a result, checking overflow before multiplication and addition.
5. **Palindrome integer:** compare the original value with its reversed value and define how negative values behave.

For every extension, decide how zero and negative inputs should behave before coding. Check whether intermediate results can exceed the selected integer type.
