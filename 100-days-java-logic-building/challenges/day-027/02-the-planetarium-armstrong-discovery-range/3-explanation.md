# Complete Explanation — The Planetarium's Armstrong Discovery Range

## 1. Why this is more than repeating the primary problem

The primary problem evaluates one input. This challenge evaluates every candidate in an inclusive interval.

The mathematical definition remains unchanged, but the algorithm now needs to:
- Traverse a range correctly.
- Recompute the digit count for every candidate.
- Collect all qualifying values in ascending order.
- Handle an empty result without printing malformed output.

## 2. The crucial observation: digit count belongs to each candidate

Consider a range that crosses 99 and 100.

- 99 has two digits, so its digits are raised to power 2.
- 100 has three digits, so its digits are raised to power 3.

Never calculate the exponent once for the entire range. It is a property of each candidate.

## 3. Design the solution in two layers

### Layer A: classify one number

The helper `isArmstrong(number)` implements the exact mathematical definition. It counts digits, extracts digits, computes digit-count-dependent powers, and compares the sum with the candidate.

### Layer B: enumerate the range

The main loop visits every integer from L through R. It calls the classifier and prints only matching values.

This separation makes the code easier to reason about and test.

## 4. Why the output is already sorted

The candidates are visited in increasing order. Therefore, accepted values are printed in increasing order without an additional sorting step.

## 5. Exact output formatting

The first result must not have a leading space. Later results need one separator before them. A boolean `found` flag handles this cleanly. If it remains false after the loop, print `NONE`.

## 6. Detailed dry run

## Trace 1: L = 100, R = 500

The outer loop tests each integer from 100 through 500.

Selected candidates:

| Candidate | Digit count | Digit-power sum | Result |
|---:|---:|---:|---|
| 100 | 3 | 1³ + 0³ + 0³ = 1 | Reject |
| 153 | 3 | 1 + 125 + 27 = 153 | Accept |
| 370 | 3 | 27 + 343 + 0 = 370 | Accept |
| 371 | 3 | 27 + 343 + 1 = 371 | Accept |
| 407 | 3 | 64 + 0 + 343 = 407 | Accept |
| 500 | 3 | 125 | Reject |

All other candidates in the interval are evaluated by the same rule. The program prints `153 370 371 407`.

## Trace 2: L = 150, R = 153

The loop checks 150, 151, 152, and 153. Only 153 satisfies the condition. Because the upper endpoint is included, the output is `153`.

## Trace 3: L = 154, R = 369

The interval starts after 153 and ends before 370. No candidate satisfies the condition, so the program prints `NONE`.

## Trace 4: L = 0, R = 9

Every candidate is a single digit. For every digit d, its digit count is one and d¹ = d. Therefore the output is `0 1 2 3 4 5 6 7 8 9`.


## 7. Java implementation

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

## 8. Correctness proof

The outer loop visits every integer in the inclusive interval [L, R] exactly once and in increasing order. For each candidate x, the helper counts the digits in x (with zero represented by one digit), extracts every digit exactly once, computes its power using that candidate's digit count, and sums the powers. By the correctness argument for the primary problem, the helper returns true exactly when x is Armstrong. Therefore, the outer loop prints every Armstrong number in the interval and no non-Armstrong number. Since candidates are visited in increasing order, the printed values are ascending. The `found` flag prints separators only between values; if no candidate qualifies, the program prints `NONE`. Hence the output satisfies the specification.

## 9. Complexity analysis

Let W = R − L + 1 be the number of candidates and let D be the maximum number of decimal digits in the range. For each candidate, counting digits costs O(D), and processing its digits with a D-step integer-power loop costs O(D²). Total time is O(W × D²). With R ≤ 1,000,000, D ≤ 7, so this direct scan is practical. Auxiliary space is O(1), excluding the scanner and fixed variables.

## 10. Common mistakes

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

## 11. Transferable lessons

1. Separate single-item classification from collection traversal.
2. Recompute derived properties when they belong to each candidate.
3. Inclusive boundaries are a frequent source of off-by-one errors.
4. Ordered traversal can eliminate the need for sorting.
5. A small state flag can solve output-formatting problems without storing all answers.
6. Choose a direct scan when the constraints make it efficient; do not optimize without a reason.
