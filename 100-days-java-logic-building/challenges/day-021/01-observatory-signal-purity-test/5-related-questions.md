# Related Questions and Interview Follow-ups — The Observatory's Signal Purity Test

These questions check whether you understand the reasoning rather than merely remembering the loop.

## 1. Why is 1 not prime?

A prime number has exactly two distinct positive divisors. The number 1 has only one positive divisor: 1.

## 2. Why is 2 prime even though it is even?

It has exactly two positive divisors, 1 and 2. Every larger even integer is divisible by 2 and has at least one additional divisor.

## 3. Why is checking through N − 1 correct but inefficient?

Any divisor other than 1 and N proves compositeness, so checking all values through N − 1 is correct. But factor pairs show that at least one factor is at most √N, so checking beyond that point is redundant.

## 4. Prove the square-root boundary.

For composite N, write N = a × b with 1 < a ≤ b. If a > √N, then b ≥ a > √N, so ab > N, a contradiction. Hence a ≤ √N.

## 5. Why use divisor <= number / divisor in Java?

It represents divisor² ≤ number for positive values without multiplying divisor by itself, avoiding multiplication overflow.

## 6. Why must equality be included?

A perfect square has a factor pair √N × √N. For example, 49 = 7 × 7. A strict inequality would skip the only smallest factor.

## 7. What is the time and space complexity?

Worst-case time is O(√N), and auxiliary space is O(1).

## 8. How would you answer many primality queries up to a fixed maximum M?

Precompute primality for all values up to M with the Sieve of Eratosthenes, then answer each query in O(1) after preprocessing.

## 9. What if N is a Java long?

Use long for N and the divisor, and retain the division-based condition divisor <= N / divisor after checking N > 1. Ensure parsing and output contracts support the full long range.

## 10. Does finding one factor pair give the prime factorization?

No. A non-trivial factor pair only splits N into two factors. Either factor may itself be composite. Prime factorization repeatedly splits until every factor is prime.

