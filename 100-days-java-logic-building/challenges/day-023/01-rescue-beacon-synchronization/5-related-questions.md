# Related Questions and Interview Follow-ups — The Rescue Beacon Synchronization

## 1. What does greatest common divisor mean?

It is the largest positive integer that divides every supplied integer exactly. For two inputs, it is the largest common positive divisor.

## 2. Why does the remainder preserve the greatest common divisor?

Because the common divisors of A and B are exactly the common divisors of B and A % B, using A = qB + r.

## 3. Why does Euclid's algorithm terminate?

The second operand becomes a remainder smaller than the previous second operand. It is a non-negative integer, so it cannot decrease forever without reaching zero.

## 4. Why is Euclid's algorithm better than checking every integer up to min(A, B)?

It reduces the problem using a mathematical invariant and runs in logarithmic time rather than linear time.

## 5. What is the greatest common divisor of A and 0?

For positive A, gcd(A, 0) = A, because every positive integer divides zero and the greatest common divisor is the largest divisor of A.

## 6. What is gcd(0, 0)?

It is not assigned a unique positive greatest common divisor under the usual definition, because every positive integer divides both zeros. Many programming libraries define it as zero by convention.

## 7. How are coprime numbers recognized?

Two positive integers are coprime exactly when their greatest common divisor is 1.

## 8. Why do consecutive integers always have GCD 1?

Any common divisor of n and n + 1 must divide their difference, which is 1. Therefore their greatest common divisor is 1.

## 9. What is the relationship between GCD and LCM?

For positive A and B, gcd(A, B) × lcm(A, B) = A × B. This relationship is used in Day 24.

## 10. What is the time and space complexity?

Euclid's algorithm takes O(log(min(A, B))) time and O(1) auxiliary space in its iterative form.

