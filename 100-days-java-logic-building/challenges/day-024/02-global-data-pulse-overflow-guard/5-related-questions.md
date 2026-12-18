# Related Questions and Interview Follow-ups — The Global Data Pulse Overflow Guard

## 1. Why does the challenge use long instead of int?

The input values may be as large as Long.MAX_VALUE, so a 32-bit integer cannot represent them.

## 2. Why does dividing by GCD first reduce overflow risk?

The GCD is a shared factor. Removing it from one operand before multiplying avoids an unnecessarily large intermediate product.

## 3. How do you know whether X × B will overflow?

For positive X and B, the product fits if and only if X ≤ Long.MAX_VALUE / B.

## 4. Why is checking after multiplication too late?

Java's fixed-width multiplication has already wrapped to an incorrect value. A post-multiplication sign check is not a reliable general overflow detector.

## 5. What if the product is exactly Long.MAX_VALUE?

It is representable. The comparison must use `>` for overflow, not `>=`.

## 6. Why is B guaranteed to be non-zero in the overflow check?

The problem constraints require both inputs to be positive.

## 7. Can Euclid's algorithm itself overflow for positive long inputs?

No multiplication is used. The remainder of two positive long values is within the representable range, and the operands decrease.

## 8. Why can the LCM be larger than both inputs?

A common multiple must be divisible by both. For coprime inputs, their product is the least common multiple.

## 9. Can the LCM be smaller than the product A × B?

Yes, when A and B share a factor. The identity divides the product by their GCD.

## 10. How would you extend the solution to arbitrary-precision integers?

Use Java BigInteger, whose multiply, gcd, and divide operations support values larger than the primitive long range.

