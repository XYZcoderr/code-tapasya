# Solution — The Quantum Vault: Power Signature Decoder

## Approach

Initialize result to 1 modulo M and reduce the base modulo M. Repeat B times: multiply result by base and immediately reduce modulo M. Print the final result. When B is zero, the loop is skipped and the answer remains 1 modulo M.

## Java implementation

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

## Explanation of implementation

The result begins at the multiplicative identity modulo M. The base is reduced before the loop. Each iteration appends one factor of A to the current product and immediately reduces modulo M. A long value is used because multiplication occurs before the remainder operation.

## Correctness proof

After i iterations, result is congruent to A raised to i modulo M. Initially this is true because result is 1 modulo M. If it is true after i iterations, multiplying by A modulo M makes it true after i + 1 iterations. Therefore, after B iterations, result is congruent to A^B modulo M. Since result is always between zero and M − 1, it is the required remainder.

## Complexity analysis

Time O(B), because exactly B modular multiplications are performed. Auxiliary space O(1). The product of two values below M ≤ 10^9 fits in Java long.

## Common implementation mistakes

- M must be positive; modulo zero is undefined.
- Initialize with 1 % M so M = 1 works.
- Reduce the base before the loop.
- Reduce after every multiplication; never construct the full power.
- B = 0 must return 1 mod M.
- The problem explicitly defines 0^0 as 1.
- Use long: multiplication can approach 10^18, beyond int.
- The modulus does not need to be prime.
