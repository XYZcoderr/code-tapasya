# Complete Explanation

## 1. Why repeated multiplication is not enough

Repeated multiplication performs B iterations. For a huge exponent this is infeasible. We need to reuse powers.

## 2. Binary representation

Every non-negative integer is a sum of powers of two. For example:

\[
13=8+4+1=1101_2
\]

Therefore A^13 = A^8 × A^4 × A. Repeated squaring generates A, A², A⁴, A⁸, and so on.

## 3. Maintain three values

- `result`: product of powers already selected.
- `base`: current power of the original A, reduced modulo M.
- `exponent`: remaining exponent bits.

If exponent is odd, multiply base into result. Then square base and halve exponent.

## 4. Why odd and even cases work

If exponent = 2q, then base^(2q) = (base²)^q.

If exponent = 2q + 1, then base^(2q+1) = base × (base²)^q. The extra factor is multiplied into result before halving.

## 5. Loop invariant

At the beginning of each iteration, result × base^exponent is congruent to the original A^B modulo M. Each transformation preserves this relationship. When exponent becomes zero, result is the answer.

## 6. Dry run

## Trace: A = 3, B = 13, M = 17

13 is 1101 in binary, representing 8 + 4 + 1.

| Iteration | Exponent | Odd? | Result after optional multiplication | Base after squaring | New exponent |
|---:|---:|---|---:|---:|---:|
| 1 | 13 | Yes | 3 | 9 | 6 |
| 2 | 6 | No | 3 | 13 | 3 |
| 3 | 3 | Yes | 5 | 16 | 1 |
| 4 | 1 | Yes | 12 | 1 | 0 |

The final answer is 12.

## Trace: A = 2, B = 10, M = 1000

| Iteration | Exponent | Odd? | Result | Squared base modulo 1000 | New exponent |
|---:|---:|---|---:|---:|---:|
| 1 | 10 | No | 1 | 4 | 5 |
| 2 | 5 | Yes | 4 | 16 | 2 |
| 3 | 2 | No | 4 | 256 | 1 |
| 4 | 1 | Yes | 24 | 536 | 0 |

The final answer is 24.

## Why odd exponents multiply first

An odd exponent can be written as 2q + 1. One factor of the current base is therefore unpaired and must be included in result before the remaining exponent is halved.

## 7. Java implementation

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

## 8. Correctness proof

Maintain the invariant that result × base^exponent is congruent to the original A^B modulo M. Initially result is 1 and base is A modulo M, so the invariant holds. If exponent = 2q, replacing base by base² and exponent by q preserves the represented power. If exponent = 2q + 1, first multiply result by base, then replace base by base² and exponent by q; the represented product is unchanged. Modular reduction preserves congruence. The exponent is halved each iteration and eventually reaches zero. At termination the invariant gives result congruent to A^B modulo M.

## 9. Complexity

Time O(log B), because the exponent is halved on each iteration. Auxiliary space O(1). Both multiplication operands are below M ≤ 10^9, so their product fits in Java long.

## 10. Common mistakes

- Store exponent as long; the constraint exceeds int.
- Initialize result with 1 % M.
- If exponent is odd, multiply the current base into result before halving.
- Square the base on every iteration.
- Halve using integer division.
- Reduce after every multiplication and square.
- Use long for multiplication.
- The modulus need not be prime; no modular inverse is required.
- For exponent zero, return 1 mod M.

## 11. Transferable lessons

- Use binary representation to turn repeated work into logarithmic work.
- Search for invariants that remain true while state changes.
- Separate the accounted-for portion from the remaining work.
- Use parity to decide whether a factor belongs in the accumulated answer.
- Modular arithmetic allows optimization without constructing huge powers.
