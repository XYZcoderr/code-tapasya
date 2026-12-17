# Solution — The Volcanic Sample's Prime Signature

## Approach

1. Read N as `remaining`.
2. Start candidate divisor at 2.
3. While candidate ≤ remaining / candidate:
   - While remaining is divisible by candidate, print candidate and replace remaining with remaining / candidate.
   - Increase candidate by 1.
4. After the loop, if remaining > 1, print remaining. At this point it must be prime, because any composite factor would have had a divisor no larger than the square root and would already have been removed.
5. Use a boolean print flag to place spaces only between factors.

## Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int remaining = scanner.nextInt();

        boolean firstPrinted = false;
        int candidate = 2;

        while (candidate <= remaining / candidate) {
            while (remaining % candidate == 0) {
                if (firstPrinted) {
                    System.out.print(" ");
                }
                System.out.print(candidate);
                firstPrinted = true;
                remaining /= candidate;
            }
            candidate++;
        }

        if (remaining > 1) {
            if (firstPrinted) {
                System.out.print(" ");
            }
            System.out.print(remaining);
        }

        System.out.println();
    }
}
```

## Explanation of the implementation

The variable `remaining` is gradually stripped of its prime factors. The inner loop prints every occurrence of the current candidate before the outer loop advances. Since candidates are visited in increasing order, the output is already non-decreasing.

The boolean `firstPrinted` ensures that a space is printed before every factor except the first. The final `remaining` value is printed if it is greater than one.

## Correctness proof

At every point, the original N equals the product of all factors already printed multiplied by `remaining`. Initially, no factors have been printed and remaining = N, so the invariant holds. Whenever candidate divides remaining, printing candidate and dividing remaining by candidate preserves the product invariant. Candidates are tested in increasing order. If candidate divides remaining, it cannot be composite: any composite candidate has a prime divisor smaller than itself, and that smaller prime divisor would already have been tested and removed from remaining. Therefore every printed candidate is prime. Repeated division prints each occurrence of that prime factor, so multiplicity is preserved.

The outer loop stops when candidate > remaining / candidate, meaning candidate² > remaining. If remaining were composite, it would have a non-trivial factor at most its square root. That factor would be a candidate no greater than the current boundary and would already have been removed. Therefore the remaining value is either 1 or prime. If it is greater than 1, printing it completes the factorization. The invariant guarantees that the product of all printed factors is exactly the original N, and the increasing candidate order guarantees non-decreasing output.

## Complexity analysis

Time: O(√N) worst case for the trial-division approach. The inner division loop removes repeated copies of a factor; the outer candidate loop tests possible divisors up to the square-root boundary of the shrinking remainder. Space: O(1) auxiliary space, because factors are printed immediately and never stored.

## Common implementation pitfalls

- Prime factorization includes repeated factors. For example, 72 = 2 × 2 × 2 × 3 × 3.
- Do not stop after finding one factor. Divide repeatedly while the same candidate still divides the remaining value.
- The candidate must be increased in ascending order so the printed factors are non-decreasing.
- A candidate is prime when it is printed because any smaller prime divisor would already have been removed.
- After the loop, a remaining value greater than 1 is itself prime; do not forget to print it.
- Use `candidate <= remaining / candidate` rather than `candidate * candidate <= remaining` to avoid multiplication overflow.
- Do not store the factors; the problem explicitly asks for streaming output.
- The input is at least 2, so the output always contains at least one prime factor.
