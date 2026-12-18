# Solution — The Asteroid Belt: Early-Elimination Radar

## Approach

For each candidate in [L, R], first check divisibility by 2 or 3. If divisible, skip it unless it is exactly 2 or 3. For each survivor, apply the exact qualification predicate: prime, not perfect, and gcd(candidate, K) equal to one. Count candidates that pass all checks.

## Java implementation

```java
import java.util.Scanner;
public class Main {

    private static long gcd(long a, long b) {
        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    private static boolean isPrime(int number) {
        if (number < 2) return false;
        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) return false;
        }
        return true;
    }

    private static boolean isPerfect(int number) {
        if (number <= 1) return false;
        int sum = 1;
        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                sum += divisor;
                int pair = number / divisor;
                if (pair != divisor) sum += pair;
            }
        }
        return sum == number;
    }

    private static boolean qualifies(int number, int reference) {
        return isPrime(number) && !isPerfect(number)
                && gcd(number, reference) == 1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int left = scanner.nextInt();
        int right = scanner.nextInt();
        int reference = scanner.nextInt();
        int count = 0;
        for (int candidate = left; candidate <= right; candidate++) {
            if ((candidate % 2 == 0 || candidate % 3 == 0)
                    && candidate != 2 && candidate != 3) {
                continue;
            }
            if (qualifies(candidate, reference)) count++;
        }
        System.out.println(count);
    }
}
```

## Correctness proof

The early filter rejects only candidates divisible by 2 or 3 that are not equal to 2 or 3. Every prime greater than 3 is divisible by neither 2 nor 3, so no prime greater than 3 is removed. The exceptional primes 2 and 3 are retained. Every candidate that could satisfy primality therefore reaches the exact qualification predicate. That predicate is identical to the primary problem. Composite candidates cannot qualify and are either removed by the filter or rejected by primality testing. Thus both algorithms count exactly the same set.

## Complexity analysis

Let W = R − L + 1. The filter costs O(1) per candidate. Worst-case time remains O(W√R), because many candidates may still reach the full checks. In practice, fewer expensive primality and divisor-sum checks are performed. Auxiliary space is O(1).

## Common mistakes

- Do not skip 2 or 3.
- Reject multiples of 2 or 3 only when the candidate is neither 2 nor 3.
- Surviving the filter does not prove primality: 25, 35, and 49 survive but are composite.
- Keep the exact primality check.
- Do not change the three qualification conditions.
- The optimization does not improve the worst-case asymptotic complexity.
- K = 1 makes every candidate coprime with K, but primality is still required.
- The interval includes both endpoints.
- Keep the perfect-number predicate explicit as required, even though it is logically redundant after primality.
