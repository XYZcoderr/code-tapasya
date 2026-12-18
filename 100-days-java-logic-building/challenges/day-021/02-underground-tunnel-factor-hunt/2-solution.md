# Solution — The Underground Tunnel Factor Hunt

## Approach

1. If N ≤ 1, print `NOT PRIME` and stop.
2. Start d at 2.
3. While d ≤ N / d, test whether N % d equals 0. This is the integer-safe form of d² ≤ N for positive N.
4. When a divisor is found, compute the paired factor B = N / d. Print `COMPOSITE`, then d and B. Since divisors are checked in increasing order, d ≤ B.
5. If the loop finishes without finding a divisor, print `PRIME`.

## Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();

        if (number <= 1) {
            System.out.println("NOT PRIME");
            return;
        }

        int divisor = 2;
        while (divisor <= number / divisor) {
            if (number % divisor == 0) {
                System.out.println("COMPOSITE");\n                System.out.println(divisor + " " + (number / divisor));
                return;
            }
            divisor++;
        }

        System.out.println("PRIME");
    }
}
```

## Why this implementation is correct

For a composite positive integer N, there are integers a and b such that N = a × b and both are greater than 1. Without loss of generality, let a ≤ b. If a were greater than √N, then b would also be at least a and therefore greater than √N. Their product would then be greater than N, contradicting a × b = N. Thus a ≤ √N. An increasing search from 2 through √N must encounter a non-trivial divisor. Once d is found, N / d is its matching factor and their product is exactly N. If no divisor exists in that interval, no factor pair can exist at all, so N is prime. The equality boundary matters: for N = 49, d = 7 and d² = N; excluding equality would miss this factor.

## Complexity analysis

Time: O(√N) in the worst case. Space: O(1). The first divisor may be found early for many composite inputs, but a prime input requires the full search.

## Implementation note

The condition `divisor <= number / divisor` is evaluated only after `number > 1`. It avoids the possible overflow of `divisor * divisor` and expresses the same mathematical boundary for positive integers. The loop variable is an integer, so every candidate divisor is checked exactly.
