# Complete Explanation — The Orbital Window Coincidence

## 1. Understand the repeating-event problem

A periodic event repeats at multiples of its interval. If one instrument repeats every 6 minutes, its completion times are 6, 12, 18, 24, and so on. If another repeats every 8 minutes, its completion times are 8, 16, 24, and so on.

The first time both schedules meet again is the smallest positive number in both multiple sequences. That is the least common multiple.

## 2. The straightforward approach

One possible method is to generate multiples of one input until a multiple is also divisible by the other input. This is correct, but it can take a long time for large or coprime values.

The GCD provides a direct mathematical formula.

## 3. Reuse the greatest common divisor

Let G = gcd(A, B). The relationship is:

```text
LCM(A, B) = (A / G) × B
```

Let G = gcd(A, B). Write A = G × x and B = G × y, where x and y are positive integers. Since G is the greatest common divisor, x and y are coprime. The least common multiple must contain the shared factor G once, together with every factor needed to make both A and B divide it. Because x and y are coprime, their product is the smallest number divisible by both x and y. Therefore L = G × x × y = G × (A / G) × (B / G) = (A / G) × B. This value is divisible by A because it equals A × (B / G), and divisible by B because it equals B × (A / G). Any common multiple must contain the factors represented by both coprime values x and y, so no smaller positive common multiple exists. Thus the formula returns the least common multiple.

The important point is that the GCD is not just another number to calculate. It identifies the shared factor that should not be counted twice in the common multiple.

## 4. Why divide before multiplying?

The equivalent expression `(A × B) / G` may create a large intermediate product. In Java, integer overflow happens during multiplication, before the division is applied. Once the value has overflowed, dividing it cannot restore the correct answer.

Instead, calculate `(A / G) × B`. Since G divides A exactly, the division is exact and reduces the first operand before multiplication.

## 5. Why use long?

The inputs fit in a signed 32-bit integer, but their LCM may not. For example, the LCM of two adjacent large integers is their product, which can exceed 2,147,483,647. A Java `long` provides a wider signed integer range.

## 6. Detailed dry run

## Trace: A = 6, B = 8

First compute the GCD:

| Iteration | first | second | remainder | Updated pair |
|---:|---:|---:|---:|---|
| Start | 6 | 8 | — | (6, 8) |
| 1 | 6 | 8 | 6 | (8, 6) |
| 2 | 8 | 6 | 2 | (6, 2) |
| 3 | 6 | 2 | 0 | (2, 0) |

So G = 2.

Now calculate the LCM:

```text
LCM = (A / G) × B
    = (6 / 2) × 8
    = 3 × 8
    = 24
```

The program prints `24`.

## Trace: A = 12, B = 18

Euclid's algorithm produces (6, 0), so G = 6.

```text
LCM = (12 / 6) × 18
    = 2 × 18
    = 36
```

The program prints `36`.

## Trace: A = 2147483646, B = 2147483647

The values are adjacent, so their GCD is 1. The LCM is their product:

```text
2147483646 × 2147483647
= 4611686011984936962
```

This exceeds the maximum 32-bit signed integer, but it fits in a signed 64-bit long. This is why the code must promote before multiplying.


## 7. Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();

        int first = a;
        int second = b;

        while (second != 0) {
            int remainder = first % second;
            first = second;
            second = remainder;
        }

        int gcd = first;
        long lcm = ((long) (a / gcd)) * b;

        System.out.println(lcm);
    }
}
```

## 8. Correctness proof

Let G = gcd(A, B). Write A = G × x and B = G × y, where x and y are positive integers. Since G is the greatest common divisor, x and y are coprime. The least common multiple must contain the shared factor G once, together with every factor needed to make both A and B divide it. Because x and y are coprime, their product is the smallest number divisible by both x and y. Therefore L = G × x × y = G × (A / G) × (B / G) = (A / G) × B. This value is divisible by A because it equals A × (B / G), and divisible by B because it equals B × (A / G). Any common multiple must contain the factors represented by both coprime values x and y, so no smaller positive common multiple exists. Thus the formula returns the least common multiple.

## 9. Common mistakes

- A common multiple is not necessarily the least common multiple. The answer must be the smallest positive common multiple.
- Do not calculate `A * B` in `int` and divide afterward. The multiplication may overflow before the division occurs.
- Divide by the GCD first, then promote to `long` before multiplication: `((long) (A / gcd)) * B`.
- The answer can be larger than the maximum signed 32-bit integer even though both inputs fit in `int`.
- The stated constraints guarantee that the answer fits in `long`. This guarantee matters; without it, overflow detection would be required.
- If either input is 1, the LCM is the other input.
- If the inputs are equal, their LCM is that common value.

## 10. Complexity

Time: O(log(min(A, B))) for the greatest common divisor computation, followed by O(1) arithmetic. Space: O(1), using a fixed number of variables.

## 11. Transferable lessons

1. Translate repeated schedules into common multiples.
2. Reuse a previously solved mathematical primitive such as GCD.
3. Reduce operands before multiplication.
4. Choose numeric types based on intermediate and final values, not only input constraints.
5. Treat overflow as a correctness problem, not merely a performance concern.
