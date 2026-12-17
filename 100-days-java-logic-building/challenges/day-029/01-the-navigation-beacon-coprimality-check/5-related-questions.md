# Related Questions and Interview Follow-ups — The Navigation Beacon: Coprimality Check

## 1. What does coprime mean?

Two integers are coprime when their greatest common divisor is exactly 1. Their only shared positive divisor is 1.

## 2. Must both coprime numbers be prime?

No. For example, 8 and 9 are both composite but have gcd 1.

## 3. Can a prime number be coprime with a composite number?

Yes. For example, 7 and 20 have gcd 1.

## 4. What is gcd(N, N) for positive N?

It is N. Therefore a positive number greater than 1 is not coprime with itself.

## 5. Why does the Euclidean algorithm preserve the gcd?

The common divisors of a and b are exactly the common divisors of b and a mod b.

## 6. Why is the Euclidean algorithm efficient?

The remainder is smaller than the divisor, and the values shrink quickly. Its time complexity is logarithmic in the smaller input.

## 7. Are consecutive positive integers always coprime?

Yes. Any common divisor of N and N + 1 must divide their difference, which is 1.

## 8. What is the relationship between coprimality and prime factors?

Two integers are coprime precisely when their prime factorizations share no prime factor.

## 9. Can gcd be used for more than two numbers?

Yes. gcd(a, b, c) can be computed as gcd(gcd(a, b), c), and the same idea extends to more values.

## 10. Where is coprimality useful?

It appears in modular arithmetic, reduced fractions, modular inverses, cryptography, cycle lengths, and number-theoretic algorithms.

