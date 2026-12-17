# Solution — The Deep-Space Relay: Binary Power Engine

## Approach

Initialize result = 1 % M and reduce the base modulo M. While exponent is positive: if it is odd, multiply result by base modulo M; square base modulo M; then divide exponent by two. Print result. Halving the exponent each iteration makes the algorithm logarithmic.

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
        while (exponent > 0) {
            if (exponent % 2 == 1) {
                result = (result * base) % modulus;
            }
            base = (base * base) % modulus;
            exponent /= 2;
        }
        System.out.println(result);
    }
}
```

## Explanation of implementation

The exponent is repeatedly halved. Its parity tells us whether the current base contributes an unpaired factor to the answer. If it does, multiply it into result. Then square the base and halve the exponent. The loop invariant is that result × base^exponent represents the original power modulo M.

## Correctness proof

Maintain the invariant that result × base^exponent is congruent to the original A^B modulo M. Initially result is 1 and base is A modulo M, so the invariant holds. If exponent = 2q, replacing base by base² and exponent by q preserves the represented power. If exponent = 2q + 1, first multiply result by base, then replace base by base² and exponent by q; the represented product is unchanged. Modular reduction preserves congruence. The exponent is halved each iteration and eventually reaches zero. At termination the invariant gives result congruent to A^B modulo M.

## Complexity analysis

Time O(log B), because the exponent is halved on each iteration. Auxiliary space O(1). Both multiplication operands are below M ≤ 10^9, so their product fits in Java long.

## Common implementation mistakes

- Store exponent as long; the constraint exceeds int.
- Initialize result with 1 % M.
- If exponent is odd, multiply the current base into result before halving.
- Square the base on every iteration.
- Halve using integer division.
- Reduce after every multiplication and square.
- Use long for multiplication.
- The modulus need not be prime; no modular inverse is required.
- For exponent zero, return 1 mod M.
