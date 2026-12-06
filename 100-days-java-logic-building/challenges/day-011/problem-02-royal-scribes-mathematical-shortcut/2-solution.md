# Solution — The Royal Scribe's Mathematical Shortcut

## Approach: Compute independently, then compare

The problem deliberately requires two calculations. They must be implemented independently so that the comparison has meaning.

### Method 1: Iterative sum

Start with `iterativeSum = 0`. Visit every integer from `1` through `N`, adding the current integer to the accumulator.

### Method 2: Arithmetic-series formula

Use:

\[
S = \frac{N(N+1)}{2}
\]

In Java, declare `n` and the sums as `long` so that `(n * (n + 1)) / 2` performs multiplication in the wider type without overflowing `int`.

### Java solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long n = scanner.nextLong();

        long iterativeSum = 0;

        for (long number = 1; number <= n; number++) {
            iterativeSum = iterativeSum + number;
        }

        long formulaSum = (n * (n + 1)) / 2;

        System.out.println(iterativeSum);
        System.out.println(formulaSum);

        if (iterativeSum == formulaSum) {
            System.out.println("MATCH");
        } else {
            System.out.println("MISMATCH");
        }

        scanner.close();
    }
}
```

## Complexity analysis

Let `N` be the input.

### Iterative calculation

- Time complexity: \(O(N)\), because the loop visits each integer from `1` through `N`.
- Auxiliary space complexity: \(O(1)\), because it uses a fixed number of variables.

### Formula calculation

- Time complexity: \(O(1)\), because it performs a fixed number of arithmetic operations, independent of `N`.
- Auxiliary space complexity: \(O(1)\).

### Complete program

The iterative calculation dominates the running time:

- **Overall time complexity:** \(O(N)\).
- **Auxiliary space complexity:** \(O(1)\).

The formula alone is constant time, but the complete program is not, because the problem explicitly requires the iterative calculation too.

## Correctness argument

The iterative loop begins at `1`, adds the current integer, and advances by one until it has included `N`. Therefore, `iterativeSum` is the sum of all integers from `1` through `N`.

The formula method calculates \(N(N+1)/2\), which is the sum of the first `N` positive integers. Therefore, `formulaSum` represents the same mathematical quantity.

The program compares these two values and prints `MATCH` exactly when they are equal. Since both methods correctly calculate the same sum, a correct execution prints `MATCH`.

## Important implementation detail: integer overflow

The maximum input is one billion. The maximum sum is:

\[
\frac{1{,}000{,}000{,}000 \times 1{,}000{,}000{,}001}{2}
= 500{,}000{,}000{,}500{,}000{,}000
\]

This is larger than the maximum value of Java `int`, but smaller than the maximum value of Java `long`.

The program reads `N` as a `long`, stores both sums as `long`, and performs multiplication using `long` operands. This avoids intermediate `int` overflow.

## Why does the complete program still take O(N)?

A common mistake is to say that this program takes constant time because it uses a formula. That ignores the required loop.

The program performs both methods. The loop takes \(O(N)\), while the formula takes \(O(1)\). Their combined cost is:

\[
O(N) + O(1) = O(N)
\]

If the problem asked only for the sum, the formula-only solution would take \(O(1)\). This problem intentionally requires both methods so that the learner can compare them.
