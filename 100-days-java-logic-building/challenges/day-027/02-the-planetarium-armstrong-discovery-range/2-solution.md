# Solution — The Planetarium's Armstrong Discovery Range

## Approach

1. Read L and R.
2. Visit every candidate number from L through R, including both endpoints.
3. For each candidate, count its digits independently. Do not reuse the digit count from the previous candidate because the number of digits can change at powers of ten.
4. Extract each digit and add its digit-count-dependent power to a `long` sum.
5. Treat zero as a one-digit Armstrong number.
6. If the sum equals the candidate, print it. Use a boolean flag to place exactly one space between results.
7. If no candidate qualifies, print `NONE`.

## Java implementation

```java
import java.util.Scanner;

public class Main {
    private static int countDigits(int number) {
        if (number == 0) {
            return 1;
        }

        int count = 0;

        while (number > 0) {
            count++;
            number /= 10;
        }

        return count;
    }

    private static long integerPower(int base, int exponent) {
        long result = 1;

        for (int i = 1; i <= exponent; i++) {
            result *= base;
        }

        return result;
    }

    private static boolean isArmstrong(int number) {
        int digitCount = countDigits(number);
        int remaining = number;
        long sum = 0;

        if (number == 0) {
            return true;
        }

        while (remaining > 0) {
            int digit = remaining % 10;
            sum += integerPower(digit, digitCount);
            remaining /= 10;
        }

        return sum == number;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int left = scanner.nextInt();
        int right = scanner.nextInt();

        boolean found = false;

        for (int number = left; number <= right; number++) {
            if (isArmstrong(number)) {
                if (found) {
                    System.out.print(" ");
                }

                System.out.print(number);
                found = true;
            }
        }

        if (!found) {
            System.out.println("NONE");
        } else {
            System.out.println();
        }
    }
}
```

## Explanation of the implementation

`isArmstrong` encapsulates the definition for one candidate. It calculates that candidate's digit count every time it is called, so a transition such as 99 to 100 automatically changes the exponent from two to three.

The outer loop visits the interval in ascending order. The `found` flag controls separators and also tells the program whether it must print `NONE`.

## Correctness proof

The outer loop visits every integer in the inclusive interval [L, R] exactly once and in increasing order. For each candidate x, the helper counts the digits in x (with zero represented by one digit), extracts every digit exactly once, computes its power using that candidate's digit count, and sums the powers. By the correctness argument for the primary problem, the helper returns true exactly when x is Armstrong. Therefore, the outer loop prints every Armstrong number in the interval and no non-Armstrong number. Since candidates are visited in increasing order, the printed values are ascending. The `found` flag prints separators only between values; if no candidate qualifies, the program prints `NONE`. Hence the output satisfies the specification.

## Complexity analysis

Let W = R − L + 1 be the number of candidates and let D be the maximum number of decimal digits in the range. For each candidate, counting digits costs O(D), and processing its digits with a D-step integer-power loop costs O(D²). Total time is O(W × D²). With R ≤ 1,000,000, D ≤ 7, so this direct scan is practical. Auxiliary space is O(1), excluding the scanner and fixed variables.

## Implementation pitfalls

- Recompute the digit count for every candidate. The exponent changes when crossing 9 to 10, 99 to 100, and so on.
- Check both L and R. The interval is inclusive.
- Zero is a valid candidate and is Armstrong under the stated definition.
- Every one-digit number from 0 through 9 qualifies. Do not omit zero.
- Print results in ascending order by scanning from L to R.
- Print `NONE` only if no candidate qualifies.
- Use a `found` flag to avoid leading or trailing spaces.
- Use `long` for each candidate's power sum.
- Do not hard-code known Armstrong numbers. The purpose is to evaluate the definition for every candidate.
- The direct scan is appropriate for the stated upper bound. For a much larger search space, derive mathematical bounds on the possible digit count and generate candidates rather than scanning every integer.
