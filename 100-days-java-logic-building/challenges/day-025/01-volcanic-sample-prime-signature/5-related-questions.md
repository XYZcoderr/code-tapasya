# Related Questions and Interview Follow-ups — The Volcanic Sample's Prime Signature

## 1. What is prime factorization?

It is expressing an integer greater than 1 as a product of prime numbers. By the Fundamental Theorem of Arithmetic, this factorization is unique apart from the order of the factors.

## 2. Why must repeated prime factors be printed?

A prime may occur with an exponent greater than one. For example, 72 = 2³ × 3², so its expanded factor list contains three 2s and two 3s.

## 3. Why are factors printed in non-decreasing order?

Candidates are tested from smallest to largest, and each candidate is completely removed before moving on. This creates a canonical, predictable output.

## 4. Why can a composite candidate never be printed as a factor?

If it were composite, it would have a smaller prime divisor. That smaller prime candidate would already have been tested and divided out of the remaining value.

## 5. Why is the square-root boundary sufficient?

If a remaining number is composite, at least one non-trivial factor is no greater than its square root. A search beyond that boundary is unnecessary.

## 6. Why is a leftover value greater than one prime?

All candidate divisors through the square root have been tested and removed. A composite leftover would still have a factor in that tested range, which is a contradiction.

## 7. What is the difference between a divisor and a prime factor?

A divisor can be composite, such as 6 dividing 60. A prime factor must itself be prime, such as 2 or 3.

## 8. What does the Fundamental Theorem of Arithmetic guarantee?

Every integer greater than 1 has a prime factorization, and that factorization is unique up to the order of its prime factors.

## 9. What is the time and space complexity of trial-division factorization?

Worst-case time is O(√N) for this method, and auxiliary space is O(1) when factors are printed as they are found.

## 10. How could factorization be accelerated for very many queries under a fixed maximum?

Precompute the smallest prime factor for every value up to the maximum. Each query can then be factorized by repeatedly following the stored smallest prime factor.

