# Complete Explanation — The Rescue Beacon Synchronization

## 1. What is the greatest common divisor?

A common divisor divides every input exactly. The greatest common divisor is the largest positive integer with that property.

For example, the positive divisors of 18 are 1, 2, 3, 6, 9, and 18. The positive divisors of 30 are 1, 2, 3, 5, 6, 10, 15, and 30. Their common divisors are 1, 2, 3, and 6. Therefore gcd(18, 30) = 6.

## 2. Start with the straightforward solution

One possible method is to try every integer from 1 through min(A, B), remember the largest value that divides both, and print it. This is easy to reason about, but it can require billions of checks when the inputs are large.

We need a way to reduce the problem while preserving the answer.

## 3. Euclid's key observation

Divide A by B:

```text
A = q × B + r
```

Here q is the quotient and r is the remainder. The important question is not whether the numbers themselves remain unchanged. It is whether their common divisors remain unchanged when we replace (A, B) with (B, r).

Let A = qB + r, where q is the integer quotient and r = A % B. A number divides both A and B if and only if it divides both B and r:

- If d divides A and B, then d divides A − qB = r.
- If d divides B and r, then d divides qB + r = A.

Therefore the common divisors of (A, B) are exactly the common divisors of (B, r). In particular, their greatest common divisor is unchanged: gcd(A, B) = gcd(B, A % B). Each non-final remainder is smaller than B, so the second value strictly decreases until it reaches zero. When the second value is zero, every integer divides zero, and the common divisors of (A, 0) are precisely the positive divisors of A. The greatest one is A. Thus the algorithm terminates and returns the required greatest common divisor.

This is the invariant behind Euclid's algorithm: the greatest common divisor stays the same after every transformation.

## 4. Why the algorithm makes progress

When B is positive, the remainder A % B is always in the range 0 through B − 1. Therefore the next second value is smaller than the current second value. The algorithm cannot cycle or continue forever. Eventually the remainder becomes zero.

## 5. Why the final non-zero value is the answer

When the algorithm reaches (A, 0), the common divisors are the positive divisors of A. The greatest of those is A itself. So the first value at termination is the greatest common divisor.

## 6. Detailed dry run

## Trace: A = 18, B = 30

| Iteration | A | B | A % B | Updated pair |
|---:|---:|---:|---:|---|
| Start | 18 | 30 | — | (18, 30) |
| 1 | 18 | 30 | 18 | (30, 18) |
| 2 | 30 | 18 | 12 | (18, 12) |
| 3 | 18 | 12 | 6 | (12, 6) |
| 4 | 12 | 6 | 0 | (6, 0) |

The loop stops because B is zero. The program prints 6.

## Trace: A = 17, B = 29

| Iteration | A | B | A % B | Updated pair |
|---:|---:|---:|---:|---|
| Start | 17 | 29 | — | (17, 29) |
| 1 | 17 | 29 | 17 | (29, 17) |
| 2 | 29 | 17 | 12 | (17, 12) |
| 3 | 17 | 12 | 5 | (12, 5) |
| 4 | 12 | 5 | 2 | (5, 2) |
| 5 | 5 | 2 | 1 | (2, 1) |
| 6 | 2 | 1 | 0 | (1, 0) |

The final non-zero value is 1, so the inputs are coprime.

## Trace: A = 25, B = 25

The first remainder is 25 % 25 = 0. The pair becomes (25, 0), so the answer is 25.


## 7. Java implementation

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

## 8. Common mistakes

- Do not confuse greatest common divisor with least common multiple.
- The remainder operation is the key transformation; subtracting repeatedly is correct in principle but can be much slower.
- The input is positive, so the initial values are valid. If a future problem permits zero, gcd(A, 0) = A for positive A.
- The loop must update both variables in the correct order. Save the remainder before overwriting A or B.
- Do not stop when the remainder is 1. A remainder of 1 means the current pair is coprime only if it is the next second value; the algorithm still needs the next iteration to reach zero.
- Use `while (b != 0)`, not a loop that assumes a fixed number of iterations.
- A and B fit in Java `int` under the stated constraints, and the remainder also fits in `int`.

## 9. Complexity

Time: O(log(min(A, B))) for Euclid's algorithm. The remainders decrease rapidly; in the worst case, consecutive Fibonacci numbers produce the maximum number of iterations for a given magnitude. Space: O(1), because the iterative implementation uses a fixed number of variables.

## 10. Transferable lessons

1. A problem can often be reduced to a smaller problem without changing its answer.
2. Search for an invariant: a property that remains true after a transformation.
3. Use the remainder to make measurable progress.
4. Prove both preservation and termination; an algorithm needs both.
5. Prefer a mathematical reduction over a large brute-force scan when constraints demand it.
