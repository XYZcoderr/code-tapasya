# Complete Explanation — The Global Data Pulse Overflow Guard

## 1. Why this is a numeric correctness problem

A periodic synchronization service needs the least common multiple of two intervals. But when inputs use the full signed 64-bit range, the exact answer may be larger than the largest value a Java `long` can represent.

A program that silently wraps a product can return a plausible-looking but incorrect timestamp. The task therefore has two responsibilities:
1. Compute the mathematical LCM.
2. Determine whether that exact result is representable.

## 2. Start with the GCD/LCM relationship

Let G = gcd(A, B). The exact LCM is:

```text
LCM(A, B) = (A / G) × B
```

Euclid's algorithm returns G = gcd(A, B). By the GCD/LCM identity, the exact LCM is (A / G) × B. Let X = A / G. Both X and B are positive. A positive product X × B fits in a signed 64-bit long exactly when X ≤ Long.MAX_VALUE / B. Therefore, if X > Long.MAX_VALUE / B, the product is strictly greater than Long.MAX_VALUE and cannot be represented; printing `OVERFLOW` is correct. If X ≤ Long.MAX_VALUE / B, then X × B ≤ Long.MAX_VALUE, so the multiplication is safe and its exact result is the LCM. The check happens before multiplication, so no overflow is needed to discover overflow.

## 3. Why divide first?

The expression `A * B / G` is mathematically valid, but it is not safe to evaluate in that order using fixed-width integer arithmetic. The multiplication may overflow before the division reduces the result.

The divide-first expression reduces the first factor while preserving the exact result.

## 4. Derive the overflow check

After division, let X = A / G. We need to calculate X × B, where both values are positive.

We want:

```text
X × B <= Long.MAX_VALUE
```

Dividing both sides by positive B gives:

```text
X <= Long.MAX_VALUE / B
```

Therefore:
- If `X > Long.MAX_VALUE / B`, the result cannot fit.
- Otherwise, the multiplication is safe.

The check must happen before the multiplication.

## 5. Why a post-multiplication check is not enough

Java integer arithmetic does not automatically expand the result to a larger type. If a `long` multiplication exceeds its range, the result wraps according to fixed-width arithmetic. Checking the sign afterward is not a reliable proof of overflow for every possible input combination. A precondition check avoids performing an unsafe operation at all.

## 6. Detailed dry run

## Trace: A = 12, B = 18

Euclid's algorithm produces G = 6.

```text
reducedA = 12 / 6 = 2
Long.MAX_VALUE / 18 is much larger than 2
```

The overflow condition is false. The program calculates 2 × 18 = 36 and prints `36`.

## Trace: A = 9223372036854775807, B = 2

The GCD is 1, so reducedA is Long.MAX_VALUE.

The safety check asks whether:

```text
Long.MAX_VALUE > Long.MAX_VALUE / 2
```

This is true. The multiplication would exceed the maximum representable long value, so the program prints `OVERFLOW` without performing the multiplication.

## Trace: A = 9223372036854775807, B = 1

The GCD is 1 and reducedA is Long.MAX_VALUE.

The check becomes:

```text
Long.MAX_VALUE > Long.MAX_VALUE / 1
```

This is false because both sides are equal. The product is exactly Long.MAX_VALUE, which is valid. The program prints the maximum signed long value.

## Trace: A = 4000000000, B = 6000000000

The GCD is 2,000,000,000.

```text
reducedA = 4000000000 / 2000000000 = 2
LCM = 2 × 6000000000 = 12000000000
```

The large shared factor makes the result much smaller than the raw product. The program prints `12000000000`.


## 7. Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long a = scanner.nextLong();
        long b = scanner.nextLong();

        long first = a;
        long second = b;

        while (second != 0) {
            long remainder = first % second;
            first = second;
            second = remainder;
        }

        long gcd = first;
        long reducedA = a / gcd;

        if (reducedA > Long.MAX_VALUE / b) {
            System.out.println("OVERFLOW");
            return;
        }

        long lcm = reducedA * b;
        System.out.println(lcm);
    }
}
```

## 8. Correctness proof

Euclid's algorithm returns G = gcd(A, B). By the GCD/LCM identity, the exact LCM is (A / G) × B. Let X = A / G. Both X and B are positive. A positive product X × B fits in a signed 64-bit long exactly when X ≤ Long.MAX_VALUE / B. Therefore, if X > Long.MAX_VALUE / B, the product is strictly greater than Long.MAX_VALUE and cannot be represented; printing `OVERFLOW` is correct. If X ≤ Long.MAX_VALUE / B, then X × B ≤ Long.MAX_VALUE, so the multiplication is safe and its exact result is the LCM. The check happens before multiplication, so no overflow is needed to discover overflow.

## 9. Common mistakes

- The inputs are positive long values. Do not parse them with `nextInt()`.
- Do not compute A × B before dividing by the GCD.
- Do not multiply first and then check whether the result became negative. Overflow has already corrupted the value.
- The safe precondition for positive X and B is `X <= Long.MAX_VALUE / B`.
- Since B is positive, division by B is safe.
- The GCD loop must preserve the old B before assigning the remainder.
- The maximum signed long value is 9,223,372,036,854,775,807. Do not write a larger numeric literal as a Java long; use `Long.MAX_VALUE`.
- The result may equal Long.MAX_VALUE exactly. That is valid and must not be reported as overflow.
- The output string for an unrepresentable answer must be exactly `OVERFLOW`.

## 10. Complexity

Time: O(log(min(A, B))) for Euclid's algorithm, followed by O(1) overflow checking and multiplication. Space: O(1).

## 11. Transferable lessons

1. Distinguish mathematical correctness from machine representability.
2. Reduce a product before evaluating it.
3. Derive overflow checks algebraically instead of guessing.
4. Check before performing an operation that may overflow.
5. Make the output contract explicit for values outside the numeric type's range.
