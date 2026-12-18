# Related Questions and Interview Follow-ups — The Lighthouse Ledger: Perfect Number Audit

## 1. What is a proper divisor?

A positive divisor strictly smaller than the number itself. For 12, the proper divisors are 1, 2, 3, 4, and 6; 12 is excluded.

## 2. Why is 1 not a perfect number?

Its only positive divisor is itself, so it has no positive proper divisors. The sum is zero, which is not equal to one.

## 3. Why do we inspect divisors only through the square root?

Every divisor greater than the square root is paired with a divisor smaller than the square root. Checking one side of each pair discovers both.

## 4. Why must the square-root divisor be added only once?

For a perfect square N = k × k, the two members of the pair are the same value. Adding both would double-count k.

## 5. What is the difference between perfect, abundant, and deficient numbers?

A perfect number equals the sum of its proper divisors. An abundant number has a larger sum, and a deficient number has a smaller sum.

## 6. Why is a long used for the divisor sum?

The input fits in int, but the sum of its proper divisors can be larger than the maximum int value. A long safely holds the accumulation for the stated input bound.

## 7. Why is `d <= N / d` safer than `d * d <= N`?

The multiplication d × d can overflow before the comparison. Division avoids that intermediate multiplication.

## 8. What is the smallest perfect number?

6, because its proper divisors 1, 2, and 3 sum to 6.

## 9. Are all perfect numbers even?

All currently known perfect numbers are even, and the Euclid–Euler theorem characterizes even perfect numbers. Whether an odd perfect number exists remains an open mathematical question.

## 10. How could you find every perfect number up to a limit more efficiently?

Use a divisor-sum sieve: for each possible proper divisor d, add d to every multiple 2d, 3d, and so on. Then inspect each number's accumulated sum.

