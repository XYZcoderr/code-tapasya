# Complete Explanation

## 1. Why modular arithmetic matters

A power can become enormous very quickly. If the task asks only for the remainder after division by M, constructing the full power wastes time and memory.

## 2. Understand the remainder

For positive M, X mod M is the unique remainder r satisfying X = qM + r and 0 ≤ r < M.

## 3. The key property

\[
(ab)\bmod M = ((a\bmod M)(b\bmod M))\bmod M
\]

This permits reduction after every multiplication.

## 4. Repeated modular multiplication

Start with result = 1. Multiply by the reduced base exactly B times, reducing after every multiplication. After i iterations, result is congruent to A^i modulo M. After B iterations it is the required remainder.

## 5. Identity and boundary cases

One is the multiplicative identity. Initialize with 1 % M so exponent zero and modulus one are both handled. The problem explicitly defines 0^0 as 1.

## 6. Numeric safety

Two operands below one billion can produce a product close to 10^18. Java int is not wide enough; Java long is.

## 7. Dry run

## Trace: A = 2, B = 10, M = 1000

Start with result = 1 and base = 2.

| Iteration | Result before | Base | Result after multiplication modulo 1000 |
|---:|---:|---:|---:|
| 1 | 1 | 2 | 2 |
| 2 | 2 | 2 | 4 |
| 3 | 4 | 2 | 8 |
| 4 | 8 | 2 | 16 |
| 5 | 16 | 2 | 32 |
| 6 | 32 | 2 | 64 |
| 7 | 64 | 2 | 128 |
| 8 | 128 | 2 | 256 |
| 9 | 256 | 2 | 512 |
| 10 | 512 | 2 | 24 |

The answer is 24.

## Trace: A = 10, B = 3, M = 6

The reduced base is 4. The result evolves as 1 → 4 → 4 → 4. Output: `4`.

## Trace: exponent zero

For 7 0 13, the loop is skipped and the initial result 1 modulo 13 is returned.

## 8. Java implementation

```java
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long base = scanner.nextLong();
        long exponent = scanner.nextLong();
        long modulus = scanner.nextLong();
        long result = 1 % modulus;
        base %= modulus;
        for (long i = 0; i < exponent; i++) {
            result = (result * base) % modulus;
        }
        System.out.println(result);
    }
}
```

## 9. Correctness proof

After i iterations, result is congruent to A raised to i modulo M. Initially this is true because result is 1 modulo M. If it is true after i iterations, multiplying by A modulo M makes it true after i + 1 iterations. Therefore, after B iterations, result is congruent to A^B modulo M. Since result is always between zero and M − 1, it is the required remainder.

## 10. Complexity

Time O(B), because exactly B modular multiplications are performed. Auxiliary space O(1). The product of two values below M ≤ 10^9 fits in Java long.

## 11. Common mistakes

- M must be positive; modulo zero is undefined.
- Initialize with 1 % M so M = 1 works.
- Reduce the base before the loop.
- Reduce after every multiplication; never construct the full power.
- B = 0 must return 1 mod M.
- The problem explicitly defines 0^0 as 1.
- Use long: multiplication can approach 10^18, beyond int.
- The modulus does not need to be prime.

## 12. Transferable lessons

- Compute only the information the problem asks for.
- Look for operations that preserve modular equivalence.
- Reduce intermediate values as early as correctness permits.
- Choose numeric types based on intermediate multiplication.
- Define identity and boundary cases explicitly.
