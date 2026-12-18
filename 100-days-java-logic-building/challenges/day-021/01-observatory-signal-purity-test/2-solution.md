# Solution — The Observatory's Signal Purity Test

## Approach

1. If N is less than or equal to 1, it is not prime. This handles all negative integers, 0, and 1.
2. Try candidate divisors d beginning at 2 while d × d ≤ N.
3. If N is divisible by any candidate d, a divisor other than 1 and N exists, so N is not prime.
4. If no candidate divisor is found, N is prime.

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
                System.out.println("NOT PRIME");
                return;
            }
            divisor++;
        }

        System.out.println("PRIME");
    }
}
```

## Why this implementation is correct

Suppose N is composite. Then N = a × b for integers a and b with 1 < a ≤ b < N (the factors can be reordered so the smaller one is first). If both a and b were greater than √N, their product would be greater than N, which is impossible because a × b = N. Therefore at least one non-trivial factor is at most √N. The loop checks every integer divisor from 2 through √N, so it must find a divisor whenever N is composite. Conversely, if the loop finds d such that N % d = 0, d is a non-trivial divisor and N is composite. If it finds none, N cannot be composite and, because N > 1, it is prime.

## Complexity analysis

Time: O(√N) in the worst case, where N is positive. Space: O(1), because only a constant number of variables are used.

## Implementation note

The condition `divisor <= number / divisor` is evaluated only after `number > 1`. It avoids the possible overflow of `divisor * divisor` and expresses the same mathematical boundary for positive integers. The loop variable is an integer, so every candidate divisor is checked exactly.
