# Related Questions and Interview Follow-ups

## 1. Prime versus coprime

Prime is a property of one integer. Coprime is a relationship between two integers: their gcd is one.

## 2. Can two composite numbers be coprime?

Yes. Eight and nine are composite, but gcd(8, 9) is one.

## 3. Why test primality through the square root?

If X = a × b, at least one factor is no greater than √X.

## 4. Why use proper divisors?

The number itself is excluded from the perfect-number sum.

## 5. Why use divisor pairs?

Every divisor d pairs with X / d. Scanning d through the square root finds both.

## 6. Why add a square-root divisor once?

For a perfect square, (√X, √X) is one divisor, not two.

## 7. Why is one not prime?

A prime has exactly two distinct positive divisors; one has only one.

## 8. What does gcd(X, K) = 1 mean?

The candidate and reference share no positive divisor other than one.

## 9. Is the perfect-number check redundant?

Yes, a prime cannot be perfect. It remains explicit to teach the stated three-predicate contract.

## 10. How can many interval queries be optimized?

Precompute primality with a sieve and use suitable prefix counts when the reference value and query pattern permit it.

