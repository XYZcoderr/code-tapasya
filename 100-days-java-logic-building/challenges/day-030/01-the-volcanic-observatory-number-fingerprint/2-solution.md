# Solution — The Volcanic Observatory: Number Fingerprint

## Approach

Visit every X from L through R. Reject X if it is not prime. Otherwise test whether it is perfect using divisor pairs. Finally calculate gcd(X, K) using the Euclidean algorithm. Increment the count only when X is prime, is not perfect, and has gcd equal to one.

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
            if (qualifies(candidate, reference)) count++;
        }
        System.out.println(count);
    }
}
```

## Correctness proof

The loop visits each integer in [L, R] exactly once. The primality routine accepts exactly values greater than one with no divisor from 2 through the square root, because every composite has a factor no greater than its square root. The perfect-number routine enumerates all proper divisors in pairs, adds the square-root divisor only once for a square, and excludes the number itself. It therefore computes the proper-divisor sum exactly. The Euclidean algorithm returns gcd(X, K). The candidate is counted if and only if all three predicates are true. Since each candidate is visited once, the final count is exactly the requested count.

## Complexity analysis

Let W = R − L + 1. Primality and divisor-pair enumeration each take O(√R) per candidate. The greatest common divisor takes O(log K) as a convenient upper bound. Total time is O(W(√R + log K)), or O(W√R) under these constraints. Auxiliary space is O(1).

## Common mistakes

- All three conditions must hold.
- Prime and coprime are different concepts.
- One is not prime.
- Proper divisors exclude the number itself.
- Add both members of each divisor pair, but add a square-root divisor only once.
- Use divisor <= number / divisor to avoid multiplication overflow.
- Start the proper-divisor sum at one only for number greater than one.
- Check primality first to reject composites early.
- K remains fixed for every candidate.
- Both endpoints are included.
- A prime may share a factor with K, so the gcd test is still required.
- The perfect-number check is logically redundant after primality, but is retained because it is an explicit learning objective.
