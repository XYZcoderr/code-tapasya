# Solution — The Rescue Beacon Synchronization

## Approach

Use Euclid's algorithm. Repeatedly replace the pair (A, B) with (B, A % B) until the second value becomes zero.

1. Read A and B.
2. While B is not zero, calculate remainder = A % B.
3. Assign A = B and B = remainder.
4. When B becomes zero, A is the greatest common divisor. Print A.

## Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();

        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }

        System.out.println(a);
    }
}
```

## Explanation of the implementation

The loop maintains the pair whose greatest common divisor is unchanged. Before each update, the remainder is saved. The old second value becomes the new first value, and the remainder becomes the new second value. When the second value reaches zero, the first value is the answer.

## Correctness proof

Let A = qB + r, where q is the integer quotient and r = A % B. A number divides both A and B if and only if it divides both B and r:

- If d divides A and B, then d divides A − qB = r.
- If d divides B and r, then d divides qB + r = A.

Therefore the common divisors of (A, B) are exactly the common divisors of (B, r). In particular, their greatest common divisor is unchanged: gcd(A, B) = gcd(B, A % B). Each non-final remainder is smaller than B, so the second value strictly decreases until it reaches zero. When the second value is zero, every integer divides zero, and the common divisors of (A, 0) are precisely the positive divisors of A. The greatest one is A. Thus the algorithm terminates and returns the required greatest common divisor.

## Complexity analysis

Time: O(log(min(A, B))) for Euclid's algorithm. The remainders decrease rapidly; in the worst case, consecutive Fibonacci numbers produce the maximum number of iterations for a given magnitude. Space: O(1), because the iterative implementation uses a fixed number of variables.

## Common implementation pitfalls

- Do not confuse greatest common divisor with least common multiple.
- The remainder operation is the key transformation; subtracting repeatedly is correct in principle but can be much slower.
- The input is positive, so the initial values are valid. If a future problem permits zero, gcd(A, 0) = A for positive A.
- The loop must update both variables in the correct order. Save the remainder before overwriting A or B.
- Do not stop when the remainder is 1. A remainder of 1 means the current pair is coprime only if it is the next second value; the algorithm still needs the next iteration to reach zero.
- Use `while (b != 0)`, not a loop that assumes a fixed number of iterations.
- A and B fit in Java `int` under the stated constraints, and the remainder also fits in `int`.
