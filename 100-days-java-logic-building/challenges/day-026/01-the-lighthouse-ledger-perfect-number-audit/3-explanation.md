# Complete Explanation — The Lighthouse Ledger: Perfect Number Audit

## 1. Understand the definition before writing code

A positive divisor divides a number without leaving a remainder. A proper divisor is a positive divisor that is strictly smaller than the number itself.

For 12:
- Positive divisors: 1, 2, 3, 4, 6, 12.
- Proper divisors: 1, 2, 3, 4, 6.
- Proper-divisor sum: 16.

A number is perfect only when its proper-divisor sum equals the number. The word *exactly* matters: a sum that is one smaller or one larger is not perfect.

## 2. Classify the relationship

Let S(N) be the sum of all positive proper divisors of N.

- If S(N) = N, the number is perfect.
- If S(N) < N, the number is deficient.
- If S(N) > N, the number is abundant.

This problem asks only whether the equality case holds.

## 3. Start with a direct approach

The simplest approach checks every integer from 1 to N − 1 and adds it when it divides N. This is easy to understand but takes O(N) time.

Day 22 introduced a more powerful observation: divisors arrive in pairs.

## 4. Use divisor pairs

If d divides N, then N / d is also a divisor. For example, for 28:
- 1 pairs with 28.
- 2 pairs with 14.
- 4 pairs with 7.

At least one member of every pair is no greater than the square root. Therefore the algorithm needs to test candidates only through that boundary.

## 5. Handle perfect squares carefully

When N is a perfect square, one divisor pairs with itself. For 36, the pair is (6, 6). Add 6 once, not twice.

## 6. Exclude N itself

The problem asks for proper divisors. If the candidate is 1, its paired divisor is N, and N must be excluded. The same strict comparison makes the rule explicit for every pair.

## 7. Why use long for the sum?

The input is a 32-bit integer, but the sum of its proper divisors can exceed the maximum signed 32-bit value. Accumulation therefore uses Java `long`.

## 8. Detailed dry run

## Trace 1: N = 28

The divisor pairs are (1, 28), (2, 14), and (4, 7).

| Candidate | Divides 28? | Paired divisor | Values added | Running sum |
|---:|---|---:|---|---:|
| 1 | Yes | 28 | 1; 28 is excluded | 1 |
| 2 | Yes | 14 | 2 and 14 | 17 |
| 3 | No | — | — | 17 |
| 4 | Yes | 7 | 4 and 7 | 28 |
| 5 | Search ends because 5 > 28 / 5 | — | — | 28 |

The final sum is 28, equal to N. Output: `PERFECT`.

## Trace 2: N = 12

The divisor pairs are (1, 12), (2, 6), and (3, 4).

- Add 1; exclude 12.
- Add 2 and 6.
- Add 3 and 4.

The sum is 1 + 2 + 6 + 3 + 4 = 16. Since 16 is not 12, output: `NOT PERFECT`.

## Trace 3: N = 36 — square-root pair

The divisor pair for candidate 6 is (6, 6). The first member is added, but the paired member is not added again because both values are equal. This prevents double counting. The proper-divisor sum is 55, so 36 is not perfect.

## Trace 4: N = 1

The candidate loop checks divisor 1, but 1 is not strictly smaller than N. No value is added. The sum is zero, so the output is `NOT PERFECT`.


## 9. Java implementation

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

## 10. Correctness proof

Every positive divisor d of N belongs to a factor pair (d, N / d). At least one member of each pair is no greater than the square root of N, so checking candidates through the square root discovers every pair. When N % d == 0, both members are divisors and are added if they are proper divisors. The strict checks against N exclude N itself. If d equals N / d, the pair represents a square-root divisor and must be added only once; the algorithm's inequality check prevents double counting. Thus every positive proper divisor is added exactly once and no improper divisor is added. The accumulated sum is therefore exactly the sum of all positive proper divisors. Comparing it with N correctly classifies the number.

## 11. Common mistakes

- A proper divisor must be strictly smaller than N. Do not include N in the sum.
- The number 1 is not perfect: it has no positive proper divisors, so its proper-divisor sum is 0.
- Divisors occur in pairs d and N / d. Add both when they are distinct.
- For a perfect square, the square root pairs with itself. Add it once, not twice.
- Use `d <= N / d` rather than `d * d <= N` to avoid multiplication overflow.
- Use `long` for the divisor sum. The sum can exceed the range of a Java int even though N itself is an int.
- Do not assume a number is perfect because it has many divisors; the sum must equal N exactly.
- A number can be abundant (proper-divisor sum greater than N), deficient (less than N), or perfect (equal). This task accepts only the equality case.

## 12. Complexity

Time: O(√N), because only divisor candidates through the square root are tested. Space: O(1) auxiliary space. The divisor sum uses `long` so the accumulation is not restricted to the 32-bit input range.

## 13. Transferable lessons

1. Translate a mathematical definition literally before optimizing it.
2. Exploit paired structure to reduce a search space.
3. Separate the input value from the quantity being accumulated.
4. Handle a self-pair exactly once.
5. Choose an accumulator type based on the possible sum, not just the input type.
