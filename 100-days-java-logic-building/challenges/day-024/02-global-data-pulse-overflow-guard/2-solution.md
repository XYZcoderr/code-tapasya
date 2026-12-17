# Solution — The Global Data Pulse Overflow Guard

## Approach

1. Read A and B using `nextLong()`.
2. Compute G = gcd(A, B) with iterative Euclid's algorithm. Both values are positive, so `%` is safe.
3. Compute reducedA = A / G. This division is exact.
4. Before multiplying reducedA by B, check whether `reducedA > Long.MAX_VALUE / B`.
5. If the condition is true, the mathematical product would exceed Long.MAX_VALUE. Print `OVERFLOW` and stop.
6. Otherwise calculate `reducedA * B` and print the result.

The check is performed before multiplication. It uses positive operands, so integer division gives the exact safe threshold.

## Java implementation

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

## Explanation of the implementation

The program uses `long` for both inputs and all GCD variables. After computing the GCD, it divides A by the GCD. It then checks whether multiplying the reduced value by B would exceed `Long.MAX_VALUE`.

The comparison is performed before multiplication. If the reduced value is greater than `Long.MAX_VALUE / B`, the exact product cannot fit. Otherwise, multiplication is safe.

## Correctness proof

Euclid's algorithm returns G = gcd(A, B). By the GCD/LCM identity, the exact LCM is (A / G) × B. Let X = A / G. Both X and B are positive. A positive product X × B fits in a signed 64-bit long exactly when X ≤ Long.MAX_VALUE / B. Therefore, if X > Long.MAX_VALUE / B, the product is strictly greater than Long.MAX_VALUE and cannot be represented; printing `OVERFLOW` is correct. If X ≤ Long.MAX_VALUE / B, then X × B ≤ Long.MAX_VALUE, so the multiplication is safe and its exact result is the LCM. The check happens before multiplication, so no overflow is needed to discover overflow.

## Complexity analysis

Time: O(log(min(A, B))) for Euclid's algorithm, followed by O(1) overflow checking and multiplication. Space: O(1).

## Implementation pitfalls

- The inputs are positive long values. Do not parse them with `nextInt()`.
- Do not compute A × B before dividing by the GCD.
- Do not multiply first and then check whether the result became negative. Overflow has already corrupted the value.
- The safe precondition for positive X and B is `X <= Long.MAX_VALUE / B`.
- Since B is positive, division by B is safe.
- The GCD loop must preserve the old B before assigning the remainder.
- The maximum signed long value is 9,223,372,036,854,775,807. Do not write a larger numeric literal as a Java long; use `Long.MAX_VALUE`.
- The result may equal Long.MAX_VALUE exactly. That is valid and must not be reported as overflow.
- The output string for an unrepresentable answer must be exactly `OVERFLOW`.
