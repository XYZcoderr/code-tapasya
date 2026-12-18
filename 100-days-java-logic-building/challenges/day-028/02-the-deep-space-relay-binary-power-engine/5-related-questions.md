# Related Questions and Interview Follow-ups

## 1. Why is binary exponentiation logarithmic?

Each iteration halves the exponent, removing one binary digit.

## 2. Why multiply result when exponent is odd?

An odd exponent is 2q + 1, leaving one unpaired factor of the current base.

## 3. What is the loop invariant?

result multiplied by base raised to exponent remains congruent to the original A^B modulo M.

## 4. Why square the base?

The exponent is halved; squaring the base preserves the represented power.

## 5. Why can M be composite?

The method uses multiplication and modular reduction, not modular inverses.

## 6. Why must exponent be long?

The maximum exponent is 9 × 10^18, larger than int.

## 7. Can multiplication overflow long?

No under these constraints: both factors are below 10^9, so the product is below 10^18.

## 8. What is the complexity improvement?

Repeated multiplication is O(B); binary exponentiation is O(log B).

