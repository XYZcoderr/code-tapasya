# Solution — The Archive Vault's Block-Size Audit

## Approach

Use the symmetry of factor pairs to avoid scanning every integer up to N while still printing the divisors in sorted order without an array or collection.

Pass 1 — small divisors: Start d at 1 and increase it while d ≤ N / d. Whenever N % d == 0, print d. These are all divisors up to the square-root boundary, already in increasing order.

Pass 2 — paired large divisors: Start d at the largest integer satisfying d ≤ N / d and decrease d toward 1. Whenever d divides N, print N / d, but skip it when d == N / d. This emits the paired divisors larger than the square root in increasing order. The equality check prevents a perfect-square root from being printed twice.

Use a boolean flag to decide whether a space is needed before the next value. This keeps the output formatting exact.

## Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();

        long divisorCount = 0;
        int divisor = 1;

        while (divisor <= number / divisor) {
            if (number % divisor == 0) {
                int pairedDivisor = number / divisor;

                if (pairedDivisor == divisor) {
                    divisorCount++;
                } else {
                    divisorCount += 2;
                }
            }
            divisor++;
        }

        System.out.println(divisorCount);
    }
}
```

## Explanation of the implementation

The loop visits only the smaller member of each factor pair. When a divisor is found, its paired divisor is also known immediately.

- If both values are different, the pair contributes two distinct divisors.
- If both values are equal, the input is a perfect square at this pair, and it contributes one distinct divisor.

The `long` count makes the accumulator comfortably safe for the stated input range.

## Correctness proof

Every positive divisor belongs to exactly one factor pair (d, N / d). The smaller member d is at most √N, so the loop examines every possible smaller member. If d divides N and d is not equal to N / d, the pair contains two distinct positive divisors, so adding 2 is correct. If d equals N / d, the pair is (d, d), which occurs only when N is a perfect square; it contributes one distinct divisor, so adding 1 is correct. Every divisor appears in one such pair, and no pair is counted more than once because only its smaller member is visited. Therefore the final count equals the number of distinct positive divisors of N.

## Complexity analysis

Time: O(√N), because candidates are checked only through the square-root boundary. Space: O(1), because only the candidate and count variables are required.

## Edge cases and implementation pitfalls

- Do not add 2 for every divisor found. A perfect-square root pairs with itself and must contribute only 1.
- Do not count only candidates up to √N; each non-square factor pair represents two divisors.
- N = 1 must produce 1, not 0.
- The input is positive by constraint. Zero would have infinitely many positive divisors, so it cannot be processed by this finite counting algorithm.
- Use `candidate <= number / candidate` to avoid multiplication overflow.
- The count fits in a Java `int` for the stated 32-bit positive input range, but a `long` count is also a safe and clear choice.
