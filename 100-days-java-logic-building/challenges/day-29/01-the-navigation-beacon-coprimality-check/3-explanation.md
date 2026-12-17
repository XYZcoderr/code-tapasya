# Complete Explanation — The Navigation Beacon: Coprimality Check

## 1. Understand the definition

Two positive integers are coprime when their greatest common divisor is exactly 1.

Examples:
- 14 and 25 are coprime.
- 18 and 24 are not coprime because their gcd is 6.
- 8 and 9 are coprime even though neither is prime.

Coprime is a relationship between two numbers. It is not a statement that either number must be prime.

## 2. Prerequisites and topic hierarchy

This problem belongs to number theory and builds directly on Day 23, Greatest Common Divisor. The required ideas are divisibility, remainders, the Euclidean algorithm, loops, and conditions.

## 3. Why not test every possible divisor?

A direct method could test every integer from 1 through the smaller input and remember the largest common divisor. That wastes work.

The Euclidean algorithm computes the gcd in logarithmic time by repeatedly replacing a pair with a smaller equivalent pair.

## 4. The key Euclidean observation

For positive a and b:

\[
\gcd(a,b)=\gcd(b,a\bmod b)
\]

More conventionally, the second expression is gcd(b, a % b). Any common divisor of a and b also divides their difference a − qb, which is the remainder. Conversely, a divisor common to b and the remainder also divides a. Therefore the common divisors are unchanged.

## 5. The stopping condition

When the second value becomes zero, the first value is the gcd:

\[
\gcd(a,0)=a
\]

The algorithm therefore returns the first working variable.

## 6. Decide coprimality

Once the gcd is known:
- gcd = 1 means COPRIME.
- gcd greater than 1 means NOT COPRIME.

## 7. Detailed dry run

## Trace 1: A = 18, B = 24

Apply the Euclidean algorithm:

| Step | a | b | a % b | Next pair |
|---:|---:|---:|---:|---|
| 1 | 18 | 24 | 18 | (24, 18) |
| 2 | 24 | 18 | 6 | (18, 6) |
| 3 | 18 | 6 | 0 | (6, 0) |

The algorithm stops when b becomes zero. The gcd is 6, so the output is `NOT COPRIME`.

## Trace 2: A = 14, B = 25

- 14 % 25 = 14, so the pair becomes (25, 14).
- 25 % 14 = 11, so the pair becomes (14, 11).
- 14 % 11 = 3, so the pair becomes (11, 3).
- 11 % 3 = 2, so the pair becomes (3, 2).
- 3 % 2 = 1, so the pair becomes (2, 1).
- 2 % 1 = 0, so the pair becomes (1, 0).

The gcd is 1. Output: `COPRIME`.

## Trace 3: A = 17, B = 17

17 % 17 = 0. The algorithm stops with gcd = 17. Equal positive values greater than one are not coprime.


## 8. Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long first = scanner.nextLong();
        long second = scanner.nextLong();

        long a = first;
        long b = second;

        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }

        if (a == 1) {
            System.out.println("COPRIME");
        } else {
            System.out.println("NOT COPRIME");
        }
    }
}
```

## 9. Correctness proof

The Euclidean algorithm repeatedly transforms a pair (a, b) into (b, a mod b). This transformation preserves the set of common divisors: a number divides both a and b if and only if it divides both b and a mod b. Therefore, the greatest common divisor remains unchanged throughout the loop. The remainder is always non-negative and strictly smaller than b when b is positive, so the second value eventually becomes zero. At termination, the first value is the greatest common divisor of the original inputs. By definition, the inputs are coprime exactly when this value is 1. The program prints COPRIME precisely in that case.

## 10. Complexity analysis

Time: O(log(min(A, B))) using the Euclidean algorithm; the remainders decrease rapidly. Auxiliary space: O(1), because only a fixed number of variables are used.

## 11. Common mistakes

- Coprime does not mean both numbers are prime. For example, 8 and 9 are coprime even though both are composite.
- A pair is coprime exactly when its greatest common divisor is 1, not when it has no divisors individually.
- A number is not coprime with itself unless it is 1, because gcd(N, N) = N.
- The constraints require positive integers, so zero and negative-number conventions do not need to be handled.
- Preserve the original input values if they are needed later; the Euclidean loop mutates working variables.
- Do not stop at the first common divisor greater than 1 unless you have actually found one. Euclid's algorithm is simpler and gives the exact gcd.
- Use the remainder update in the correct order: new pair is (b, a % b).
- The final gcd is stored in a when b becomes zero.

## 12. Transferable lessons

1. Convert a relationship into a precise mathematical predicate.
2. Reuse a proven primitive such as gcd instead of rebuilding it.
3. Preserve correctness through a loop invariant or equivalence.
4. Distinguish properties of individual values from relationships between values.
