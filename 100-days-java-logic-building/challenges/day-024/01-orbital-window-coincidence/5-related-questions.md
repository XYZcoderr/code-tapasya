# Related Questions and Interview Follow-ups — The Orbital Window Coincidence

## 1. What does least common multiple mean?

It is the smallest positive integer divisible by every supplied integer. For two inputs, it is the first positive point where their repeating schedules coincide.

## 2. Why is A × B always a common multiple?

A × B is divisible by A and B, but it may not be the smallest common multiple when the inputs share factors.

## 3. Why do we divide by the GCD before multiplying?

The GCD represents the factor shared by both numbers. Multiplying the reduced value by the other original input includes that shared factor only once.

## 4. Why is LCM(A, B) = (A / GCD(A, B)) × B?

After dividing A by the GCD, the remaining factor is coprime to B. Their product is the smallest value containing all factors required by both inputs.

## 5. Why must the multiplication use long?

The LCM of two 32-bit positive integers can exceed the maximum 32-bit integer, even though it fits in a signed 64-bit integer under these constraints.

## 6. Why is `(A * B) / gcd` unsafe in Java int arithmetic?

Java evaluates the multiplication before division. If the multiplication overflows, dividing the already corrupted result cannot repair it.

## 7. Does the order of A and B matter?

No. GCD and LCM are commutative: swapping the inputs does not change the result.

## 8. What is the LCM when one input is 1?

It is the other input, because every integer is divisible by 1.

## 9. What is the relationship between GCD and LCM?

For positive A and B, gcd(A, B) × lcm(A, B) = A × B. The divide-first formula is usually safer in fixed-width integer arithmetic.

## 10. How would you handle inputs whose LCM might exceed long?

Use checked multiplication: after dividing by the GCD, test whether reducedA > Long.MAX_VALUE / B before multiplying. If true, report overflow according to the problem's output contract.

