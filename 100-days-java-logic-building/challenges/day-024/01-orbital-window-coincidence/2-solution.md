# Solution — The Orbital Window Coincidence

## Approach

1. Read A and B as integers.
2. Compute G = gcd(A, B) using Euclid's algorithm.
3. Use the identity lcm(A, B) = (A / G) × B.
4. Convert to long before multiplication so the product is evaluated using 64-bit arithmetic.
5. Print the LCM.

Divide before multiplying. The expression `(A / G) * B` is mathematically equivalent to `(A * B) / G`, but it reduces the intermediate value and avoids overflowing a 32-bit integer.

## Java implementation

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

## Explanation of the implementation

The variables `first` and `second` are working copies used by Euclid's algorithm. The original `a` and `b` remain unchanged because they are needed in the LCM formula.

The cast to `long` happens before multiplication. The division by the GCD happens first, reducing the intermediate value. Under the problem constraints, the final answer is guaranteed to fit in `long`.

## Correctness proof

Let G = gcd(A, B). Write A = G × x and B = G × y, where x and y are positive integers. Since G is the greatest common divisor, x and y are coprime. The least common multiple must contain the shared factor G once, together with every factor needed to make both A and B divide it. Because x and y are coprime, their product is the smallest number divisible by both x and y. Therefore L = G × x × y = G × (A / G) × (B / G) = (A / G) × B. This value is divisible by A because it equals A × (B / G), and divisible by B because it equals B × (A / G). Any common multiple must contain the factors represented by both coprime values x and y, so no smaller positive common multiple exists. Thus the formula returns the least common multiple.

## Complexity analysis

Time: O(log(min(A, B))) for the greatest common divisor computation, followed by O(1) arithmetic. Space: O(1), using a fixed number of variables.

## Implementation pitfalls

- A common multiple is not necessarily the least common multiple. The answer must be the smallest positive common multiple.
- Do not calculate `A * B` in `int` and divide afterward. The multiplication may overflow before the division occurs.
- Divide by the GCD first, then promote to `long` before multiplication: `((long) (A / gcd)) * B`.
- The answer can be larger than the maximum signed 32-bit integer even though both inputs fit in `int`.
- The stated constraints guarantee that the answer fits in `long`. This guarantee matters; without it, overflow detection would be required.
- If either input is 1, the LCM is the other input.
- If the inputs are equal, their LCM is that common value.
