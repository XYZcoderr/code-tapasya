# Complete Explanation — The Volcanic Observatory: Number Fingerprint

## 1. First-principles model

A candidate must satisfy a conjunction:

`isPrime(X) AND NOT isPerfect(X) AND gcd(X, K) == 1`

Primality is a property of one number. Coprimality is a relationship between two numbers. The conditions must not be confused.

The prime test checks divisors only through the square root: if X = a × b, at least one factor is no greater than √X. The implementation uses `divisor <= number / divisor` to avoid multiplication overflow.

The perfect-number test enumerates divisor pairs (d, X / d). It adds both proper divisors, adds a square-root divisor only once, and excludes X itself. A prime cannot be perfect because its only positive proper divisor is 1. The perfect-number check is therefore logically redundant after primality, but it is retained as an explicit learning objective.

The Euclidean algorithm computes gcd(X, K). A candidate qualifies only when the result is one.

Check primality first: composite candidates can be rejected before divisor-sum and gcd work.

## 2. Prerequisites

Learners should understand divisibility, remainders, square-root primality testing, divisor pairs, proper divisors, perfect numbers, the Euclidean algorithm, Boolean conditions, and inclusive range traversal.

## 3. Detailed dry run

## Trace: L = 1, R = 20, K = 6

| Candidate | Prime? | Not perfect? | gcd(candidate, 6) | Counted? | Running count |
|---:|---|---|---:|---|---:|
| 1 | No | — | — | No | 0 |
| 2 | Yes | Yes | 2 | No | 0 |
| 3 | Yes | Yes | 3 | No | 0 |
| 4 | No | — | — | No | 0 |
| 5 | Yes | Yes | 1 | Yes | 1 |
| 6 | No | — | — | No | 1 |
| 7 | Yes | Yes | 1 | Yes | 2 |
| 8 | No | — | — | No | 2 |
| 9 | No | — | — | No | 2 |
| 10 | No | — | — | No | 2 |
| 11 | Yes | Yes | 1 | Yes | 3 |
| 12 | No | — | — | No | 3 |
| 13 | Yes | Yes | 1 | Yes | 4 |
| 14 | No | — | — | No | 4 |
| 15 | No | — | — | No | 4 |
| 16 | No | — | — | No | 4 |
| 17 | Yes | Yes | 1 | Yes | 5 |
| 18 | No | — | — | No | 5 |
| 19 | Yes | Yes | 1 | Yes | 6 |
| 20 | No | — | — | No | 6 |

Output: `6`.

## Divisor-pair trace: perfect-number test for 28

The proper divisors are 1, 2, 4, 7, and 14. Start sum at 1. Divisor 2 pairs with 14; divisor 4 pairs with 7. The total is 28, so 28 is perfect. The square-root bound stops the scan, and 28 itself is never added.


## 4. Java implementation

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

## 5. Correctness proof

The loop visits each integer in [L, R] exactly once. The primality routine accepts exactly values greater than one with no divisor from 2 through the square root, because every composite has a factor no greater than its square root. The perfect-number routine enumerates all proper divisors in pairs, adds the square-root divisor only once for a square, and excludes the number itself. It therefore computes the proper-divisor sum exactly. The Euclidean algorithm returns gcd(X, K). The candidate is counted if and only if all three predicates are true. Since each candidate is visited once, the final count is exactly the requested count.

## 6. Complexity analysis

Let W = R − L + 1. Primality and divisor-pair enumeration each take O(√R) per candidate. The greatest common divisor takes O(log K) as a convenient upper bound. Total time is O(W(√R + log K)), or O(W√R) under these constraints. Auxiliary space is O(1).

## 7. Common mistakes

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

## 8. Transferable lessons

- Translate stories into precise predicates.
- Reuse proven mathematical primitives.
- Order checks to reject impossible candidates early.
- Prove that an optimization preserves every valid solution.
- Distinguish practical performance improvements from worst-case complexity.
