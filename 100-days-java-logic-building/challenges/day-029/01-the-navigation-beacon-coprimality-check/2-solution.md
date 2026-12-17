# Solution — The Navigation Beacon: Coprimality Check

## Approach

1. Read the two positive integers A and B.
2. Copy them into working variables a and b so the original inputs remain unchanged.
3. While b is not zero, calculate remainder = a % b, then move a into b and the remainder into the new b.
4. When b becomes zero, a is the greatest common divisor.
5. If a equals 1, print COPRIME. Otherwise, print NOT COPRIME.

## Java implementation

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

## Correctness proof

The Euclidean algorithm repeatedly transforms a pair (a, b) into (b, a mod b). This transformation preserves the set of common divisors: a number divides both a and b if and only if it divides both b and a mod b. Therefore, the greatest common divisor remains unchanged throughout the loop. The remainder is always non-negative and strictly smaller than b when b is positive, so the second value eventually becomes zero. At termination, the first value is the greatest common divisor of the original inputs. By definition, the inputs are coprime exactly when this value is 1. The program prints COPRIME precisely in that case.

## Complexity analysis

Time: O(log(min(A, B))) using the Euclidean algorithm; the remainders decrease rapidly. Auxiliary space: O(1), because only a fixed number of variables are used.

## Common mistakes

- Coprime does not mean both numbers are prime. For example, 8 and 9 are coprime even though both are composite.
- A pair is coprime exactly when its greatest common divisor is 1, not when it has no divisors individually.
- A number is not coprime with itself unless it is 1, because gcd(N, N) = N.
- The constraints require positive integers, so zero and negative-number conventions do not need to be handled.
- Preserve the original input values if they are needed later; the Euclidean loop mutates working variables.
- Do not stop at the first common divisor greater than 1 unless you have actually found one. Euclid's algorithm is simpler and gives the exact gcd.
- Use the remainder update in the correct order: new pair is (b, a % b).
- The final gcd is stored in a when b becomes zero.
