# Related Questions and Interview Follow-ups — The Archive Vault's Block-Size Audit

## 1. Why does every divisor contribute either one or two to the count?

A divisor pairs with N / d. The pair has two distinct members unless both values are equal.

## 2. When does a divisor pair contain only one distinct value?

When d = N / d, which means d² = N. This happens exactly at the square root of a perfect square.

## 3. Why is counting by pairs safer than counting only the small divisors?

Each small divisor represents its paired large divisor too. Adding two for distinct pairs accounts for both sides.

## 4. Why is an array unnecessary?

The task asks only for a count. The algorithm can update the count as each factor pair is found, so storing every divisor adds no value.

## 5. What is the time complexity?

O(√N), since the algorithm checks candidate values only up to the square root.

## 6. What is the space complexity?

O(1), since the number of variables does not grow with N.

## 7. Can two different candidate values produce the same factor pair?

No. The loop visits only the smaller member of each pair, and each positive divisor below or equal to √N is unique.

## 8. How is the number of divisors related to prime factorization?

If N = p₁ᵃ¹ × p₂ᵃ² × ... × pₖᵃᵏ, its divisor count is (a₁ + 1)(a₂ + 1)...(aₖ + 1). This is a different method that becomes useful after prime factorization is learned.

## 9. How could you count divisors for many values under a fixed maximum?

Depending on the query volume and maximum, precompute divisor counts or use a sieve-like divisor accumulation method.

## 10. Why is zero excluded?

Every positive integer divides zero, so zero has infinitely many positive divisors. A finite count does not exist.

