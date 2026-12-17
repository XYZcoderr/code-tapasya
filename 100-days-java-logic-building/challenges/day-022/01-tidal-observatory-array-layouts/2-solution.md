# Solution — The Tidal Observatory's Array Layouts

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

        boolean firstPrinted = false;
        int divisor = 1;

        while (divisor <= number / divisor) {
            if (number % divisor == 0) {
                if (firstPrinted) {
                    System.out.print(" ");
                }
                System.out.print(divisor);
                firstPrinted = true;
            }
            divisor++;
        }

        divisor--;
        while (divisor >= 1) {
            if (number % divisor == 0) {
                int pairedDivisor = number / divisor;
                if (pairedDivisor != divisor) {
                    if (firstPrinted) {
                        System.out.print(" ");
                    }
                    System.out.print(pairedDivisor);
                    firstPrinted = true;
                }
            }
            divisor--;
        }

        System.out.println();
    }
}
```

## Explanation of the implementation

The first loop prints the smaller member of each factor pair. After it ends, `divisor` is one greater than the last candidate checked, so `divisor--` moves it back to the last candidate. The second loop walks those candidates backward and prints their paired values. This creates ascending output without storing the divisors.

The `firstPrinted` flag controls spaces. It is false before the first value and true after a value has been printed, so spaces appear only between values.

## Correctness proof

For every positive divisor d of N, there is a paired positive divisor q = N / d, and d × q = N. At least one member of the pair is at most √N; otherwise both would be greater than √N and their product would exceed N. Therefore the first pass finds every divisor on the smaller side of the factor pairs. Because d increases, those divisors are printed in increasing order.

The second pass visits the same small-side divisors in decreasing order. Their paired values N / d consequently increase. It prints exactly the larger member of each factor pair, so the second group is also in increasing order and every value is greater than or equal to the square-root boundary. When N is a perfect square, the root is paired with itself; the condition d != N / d excludes that duplicate. Thus every positive divisor is printed exactly once, in strictly increasing order.

## Complexity analysis

Time: O(√N), because each of the two passes visits at most floor(√N) candidates. Space: O(1), because the solution prints values as it discovers them and uses only a fixed number of variables. It does not store the divisors.

## Edge cases and implementation pitfalls

- N is guaranteed to be positive, so the divisor list is finite and well-defined.
- Include 1 and N. Both are always positive divisors.
- A perfect square has one unpaired midpoint in the factor-pair list. Print its square root once, not twice.
- The second pass must traverse candidate small divisors in descending order; this makes their paired values appear in ascending order.
- Do not print N / d for every divisor in the first pass without controlling order; that can produce unsorted output.
- Avoid `d * d <= N` when the multiplication could overflow. `d <= N / d` is safe for positive integers.
- Use a print flag rather than appending a space after every value, so output has no trailing space.
