# Solution — The Forest Canopy: Coprime Population Count

## Approach

1. Read L, R, and K.
2. Initialize count to zero.
3. Visit every candidate X from L through R, inclusive.
4. Calculate gcd(X, K) using the Euclidean algorithm.
5. If the gcd is 1, increment count.
6. Print count.

## Java implementation

```java
import java.util.Scanner;

public class Main {
    private static long gcd(long first, long second) {
        while (second != 0) {
            long remainder = first % second;
            first = second;
            second = remainder;
        }

        return first;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int left = scanner.nextInt();
        int right = scanner.nextInt();
        long reference = scanner.nextLong();

        long count = 0;

        for (int candidate = left; candidate <= right; candidate++) {
            if (gcd(candidate, reference) == 1) {
                count++;
            }
        }

        System.out.println(count);
    }
}
```

## Correctness proof

The outer loop visits every integer X in the inclusive interval [L, R] exactly once. For each candidate, the Euclidean algorithm returns gcd(X, K), as established by the preservation of common divisors and termination at a zero remainder. The program increments count exactly when this gcd equals 1, which is precisely the definition of X being coprime with K. Thus every qualifying candidate contributes exactly one to count, and no non-qualifying candidate contributes. After the loop, count is exactly the number of integers in the requested interval that are coprime with K.

## Complexity analysis

Let W = R − L + 1. Each of the W candidates requires O(log(min(X, K))) time for the Euclidean algorithm. Overall time is O(W log K), using K as an upper bound on the smaller Euclidean input. Auxiliary space is O(1).

## Common mistakes

- The interval is inclusive: process both L and R.
- K is fixed; do not accidentally compare candidates with the previous candidate.
- Count a candidate only when gcd(candidate, K) equals exactly 1.
- A candidate does not need to be prime to be coprime with K.
- Do not count K itself as coprime with K unless K is 1.
- K = 1 is an important edge case: every positive candidate is coprime with 1.
- Use a long for the count even though the interval bound fits in int; this keeps the accumulator independent from future constraint changes.
- The outer loop variable can be int under the stated range, but ensure it processes R before stopping.
- The Euclidean helper should use long parameters because K can be as large as 2,147,483,647.
- Avoid recomputing a divisor list or testing every possible divisor; use gcd directly.
