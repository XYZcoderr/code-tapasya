# Complete Explanation — The Asteroid Belt: Early-Elimination Radar

## 1. First-principles model

The mathematical contract remains exactly the same as the primary problem. The challenge changes only the order of evaluation.

Every prime greater than 3 is divisible by neither 2 nor 3. Therefore, a candidate divisible by 2 or 3 can be rejected unless it is exactly 2 or 3. These two exceptions are essential: blindly skipping all multiples would incorrectly discard valid primes.

Surviving the filter does not prove primality. Values such as 25, 35, and 49 survive but are composite. The exact primality, perfect-number, and coprimality checks must still run.

This is early elimination: apply cheap necessary conditions before expensive exact checks. It reduces practical work, but the worst-case time complexity remains O(W√R).

## 2. Prerequisites

Learners should understand divisibility, remainders, square-root primality testing, divisor pairs, proper divisors, perfect numbers, the Euclidean algorithm, Boolean conditions, and inclusive range traversal.

## 3. Detailed dry run

## Trace: L = 1, R = 20, K = 7

The filter skips multiples of 2 or 3 except 2 and 3.

| Candidate | Filter action | Exact check | Counted? | Running count |
|---:|---|---|---|---:|
| 1 | Full check | Not prime | No | 0 |
| 2 | Preserve exception | Prime; gcd = 1 | Yes | 1 |
| 3 | Preserve exception | Prime; gcd = 1 | Yes | 2 |
| 4 | Skip | Divisible by 2 | No | 2 |
| 5 | Full check | Prime; gcd = 1 | Yes | 3 |
| 6 | Skip | Divisible by 2 and 3 | No | 3 |
| 7 | Full check | Prime; gcd = 7 | No | 3 |
| 8 | Skip | Divisible by 2 | No | 3 |
| 9 | Skip | Divisible by 3 | No | 3 |
| 10 | Skip | Divisible by 2 | No | 3 |
| 11 | Full check | Prime; gcd = 1 | Yes | 4 |
| 12 | Skip | Divisible by 2 and 3 | No | 4 |
| 13 | Full check | Prime; gcd = 1 | Yes | 5 |
| 14 | Skip | Divisible by 2 | No | 5 |
| 15 | Skip | Divisible by 3 | No | 5 |
| 16 | Skip | Divisible by 2 | No | 5 |
| 17 | Full check | Prime; gcd = 1 | Yes | 6 |
| 18 | Skip | Divisible by 2 and 3 | No | 6 |
| 19 | Full check | Prime; gcd = 1 | Yes | 7 |
| 20 | Skip | Divisible by 2 | No | 7 |

Output: `7`.

A number such as 25 survives the filter because it is divisible by neither 2 nor 3. It must still undergo the exact primality test, which rejects it.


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

## 5. Correctness proof

The early filter rejects only candidates divisible by 2 or 3 that are not equal to 2 or 3. Every prime greater than 3 is divisible by neither 2 nor 3, so no prime greater than 3 is removed. The exceptional primes 2 and 3 are retained. Every candidate that could satisfy primality therefore reaches the exact qualification predicate. That predicate is identical to the primary problem. Composite candidates cannot qualify and are either removed by the filter or rejected by primality testing. Thus both algorithms count exactly the same set.

## 6. Complexity analysis

Let W = R − L + 1. The filter costs O(1) per candidate. Worst-case time remains O(W√R), because many candidates may still reach the full checks. In practice, fewer expensive primality and divisor-sum checks are performed. Auxiliary space is O(1).

## 7. Common mistakes

- Do not skip 2 or 3.
- Reject multiples of 2 or 3 only when the candidate is neither 2 nor 3.
- Surviving the filter does not prove primality: 25, 35, and 49 survive but are composite.
- Keep the exact primality check.
- Do not change the three qualification conditions.
- The optimization does not improve the worst-case asymptotic complexity.
- K = 1 makes every candidate coprime with K, but primality is still required.
- The interval includes both endpoints.
- Keep the perfect-number predicate explicit as required, even though it is logically redundant after primality.

## 8. Transferable lessons

- Translate stories into precise predicates.
- Reuse proven mathematical primitives.
- Order checks to reject impossible candidates early.
- Prove that an optimization preserves every valid solution.
- Distinguish practical performance improvements from worst-case complexity.
