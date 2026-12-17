# Solution — The Lighthouse Ledger: Perfect Number Audit

## Approach

1. Read N.
2. Initialize `sum = 0` using `long`.
3. If N is 1, the sum of its proper divisors is 0, so it is not perfect.
4. Otherwise, start divisor candidate d at 1 and test while d <= N / d.
5. If N is divisible by d, then d and N / d form a divisor pair.
6. Add d if d < N. Add N / d if it is different from d and N / d < N.
7. After all factor pairs are processed, compare the sum with N.
8. Print `PERFECT` if equal; otherwise print `NOT PERFECT`.

## Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        long sum = 0;

        for (int divisor = 1; divisor <= n / divisor; divisor++) {
            if (n % divisor == 0) {
                int pairedDivisor = n / divisor;

                if (divisor < n) {
                    sum += divisor;
                }

                if (pairedDivisor != divisor && pairedDivisor < n) {
                    sum += pairedDivisor;
                }
            }
        }

        if (sum == n) {
            System.out.println("PERFECT");
        } else {
            System.out.println("NOT PERFECT");
        }
    }
}
```

## Explanation of the implementation

The loop examines one side of each divisor pair. When a candidate divides N, the paired divisor is N / candidate. The two strict comparisons exclude N itself, and the inequality between the pair members prevents a square-root divisor from being counted twice.

The sum is a `long` because the total of proper divisors can exceed the range of `int`. The loop condition uses division instead of multiplying the candidate by itself, avoiding overflow.

## Correctness proof

Every positive divisor d of N belongs to a factor pair (d, N / d). At least one member of each pair is no greater than the square root of N, so checking candidates through the square root discovers every pair. When N % d == 0, both members are divisors and are added if they are proper divisors. The strict checks against N exclude N itself. If d equals N / d, the pair represents a square-root divisor and must be added only once; the algorithm's inequality check prevents double counting. Thus every positive proper divisor is added exactly once and no improper divisor is added. The accumulated sum is therefore exactly the sum of all positive proper divisors. Comparing it with N correctly classifies the number.

## Complexity analysis

Time: O(√N), because only divisor candidates through the square root are tested. Space: O(1) auxiliary space. The divisor sum uses `long` so the accumulation is not restricted to the 32-bit input range.

## Implementation pitfalls

- A proper divisor must be strictly smaller than N. Do not include N in the sum.
- The number 1 is not perfect: it has no positive proper divisors, so its proper-divisor sum is 0.
- Divisors occur in pairs d and N / d. Add both when they are distinct.
- For a perfect square, the square root pairs with itself. Add it once, not twice.
- Use `d <= N / d` rather than `d * d <= N` to avoid multiplication overflow.
- Use `long` for the divisor sum. The sum can exceed the range of a Java int even though N itself is an int.
- Do not assume a number is perfect because it has many divisors; the sum must equal N exactly.
- A number can be abundant (proper-divisor sum greater than N), deficient (less than N), or perfect (equal). This task accepts only the equality case.
