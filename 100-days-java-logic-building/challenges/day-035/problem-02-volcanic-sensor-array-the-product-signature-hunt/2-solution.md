# Solution — Volcanic Sensor Array: The Product-Signature Hunt

## Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int length = scanner.nextInt();
        long multiplier = scanner.nextLong();

        long start = powerOfTen(length - 1);
        long end = powerOfTen(length) - 1;

        boolean found = false;

        for (long candidate = start; candidate <= end; candidate++) {
            long remaining = candidate;
            long digitProduct = 1;

            while (remaining > 0) {
                int digit = (int) (remaining % 10);
                digitProduct *= digit;
                remaining /= 10;
            }

            long expectedValue = multiplier * digitProduct;

            if (candidate == expectedValue) {
                System.out.println(candidate);
                found = true;
            }
        }

        if (!found) {
            System.out.println(-1);
        }

        scanner.close();
    }

    private static long powerOfTen(int exponent) {
        long result = 1;

        for (int i = 0; i < exponent; i++) {
            result *= 10;
        }

        return result;
    }
}
```

## Algorithm

1. Read the required length `L` and positive multiplier `K`.
2. Compute the smallest `L`-digit positive integer: `10^(L - 1)`.
3. Compute the largest `L`-digit integer: `10^L - 1`.
4. Enumerate every candidate in this range.
5. Initialize `digitProduct` to one.
6. Extract each digit using `% 10`.
7. Multiply the extracted digit into `digitProduct`.
8. Remove the processed digit using `/ 10`.
9. Multiply the final digit product by `K`.
10. If the result equals the original candidate, print it and mark that a solution was found.
11. Print `-1` if no candidate satisfies the equation.

## Why initialize the product to one?

Multiplication uses one as its identity element:

\[
x\times 1=x
\]

Starting from one ensures that the first extracted digit is incorporated correctly.

Starting from zero would make every product zero, because:

\[
0\times x=0
\]

That would destroy the intended calculation.

## Why use `long`?

The candidate range for `L <= 6` is at most `999999`.

The largest possible product of six decimal digits is:

\[
9^6=531441
\]

The multiplier is at most 1000, so the largest right-hand side is:

\[
1000\times531441=531441000
\]

This fits in a Java `int`, but `long` is used consistently for the candidate, digit product, and multiplication to make the arithmetic robust and easier to extend.

## Complexity analysis

Let `C` be the number of `L`-digit candidates.

Each candidate has exactly `L` digits, so the algorithm performs at most `L` digit extractions.

- **Time complexity:** `O(C × L)`.
- **Auxiliary space:** `O(1)`.

For `L > 1`, `C = 9 × 10^(L - 1)`. For `L = 1`, there are nine positive one-digit candidates.

The algorithm stores only the current candidate, the current digit product, and a boolean result flag.

## Correctness proof

**Every printed number satisfies the required equation.**

A candidate is printed only when `candidate == multiplier * digitProduct`. The digit-extraction loop processes every decimal digit of the candidate exactly once, so `digitProduct` is the product of all its digits. The candidate loop contains only `L`-digit positive integers. Therefore every printed value satisfies the complete specification.

**Every valid number is printed.**

The loop visits every positive `L`-digit integer in increasing order. Any valid number is therefore examined. Its digits are all processed, producing the exact digit product. Since it satisfies the equation, the equality check succeeds and it is printed.

**No valid number is printed more than once.**

Each candidate is visited once, and the equality check can print it at most once during that iteration. Therefore no duplicate output is possible.

**The output is in increasing order.**

Candidates are visited from the smallest `L`-digit number to the largest. Valid candidates are printed immediately. Hence output order is increasing.

## Edge cases

- `L = 1`, `K = 1`: all digits from 1 through 9 are solutions.
- A candidate contains zero: its digit product becomes zero, so it cannot equal a positive candidate.
- No candidate satisfies the equation: print `-1`.
- The multiplier is 1000: arithmetic remains safe under the given constraints.
- Repeated digits: every occurrence contributes separately to the product.
