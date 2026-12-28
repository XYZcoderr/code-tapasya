# Solution — Greenhouse Grid: The Four-Digit Calibration Code

## Approach A: Exhaustive enumeration baseline

The baseline tries every four-digit number from `1000` through `9999`.

For each number:

1. Extract its four digits.
2. Check that all digits are distinct.
3. Check whether their sum equals `S`.
4. Check whether the number is divisible by four.
5. Print it if every condition is satisfied.

This is intentionally straightforward. It is valuable because it gives us a simple reference implementation against which the optimized approach can be compared.

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int targetSum = scanner.nextInt();
        boolean found = false;

        for (int number = 1000; number <= 9999; number++) {
            int a = number / 1000;
            int b = (number / 100) % 10;
            int c = (number / 10) % 10;
            int d = number % 10;

            boolean distinct = a != b && a != c && a != d
                    && b != c && b != d && c != d;

            int digitSum = a + b + c + d;

            if (distinct && digitSum == targetSum && number % 4 == 0) {
                System.out.println(number);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No solution");
        }

        scanner.close();
    }
}
```

## Approach B: Mathematically reduced enumeration

The digit-sum condition gives:

\[
a+b+c+d=S
\]

Therefore:

\[
d=S-a-b-c
\]

Instead of trying all ten possibilities for the final digit, calculate it directly after choosing the first three digits.

The final two digits must form a number divisible by four. The complete number is:

\[
1000a+100b+10c+d
\]

Because `1000a` and `100b` are divisible by four, the divisibility condition reduces to:

\[
(10c+d)\bmod 4=0
\]

The optimized implementation is:

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int targetSum = scanner.nextInt();
        boolean found = false;

        for (int a = 1; a <= 9; a++) {
            for (int b = 0; b <= 9; b++) {
                if (b == a) {
                    continue;
                }

                for (int c = 0; c <= 9; c++) {
                    if (c == a || c == b) {
                        continue;
                    }

                    int d = targetSum - a - b - c;

                    if (d < 0 || d > 9) {
                        continue;
                    }

                    if (d == a || d == b || d == c) {
                        continue;
                    }

                    if ((10 * c + d) % 4 != 0) {
                        continue;
                    }

                    int number = 1000 * a + 100 * b + 10 * c + d;

                    System.out.println(number);
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No solution");
        }

        scanner.close();
    }
}
```

## Which implementation should be submitted?

Use **Approach B**, the mathematically reduced enumeration, as the final solution.

Approach A is included as a baseline for learning and comparison. It is not necessary to submit both implementations under the same class name.

## Why does the optimized approach produce ascending output?

The loops visit:

1. `a` in ascending order.
2. For each `a`, `b` in ascending order.
3. For each pair, `c` in ascending order.

The final digit `d` is uniquely determined by the digit-sum equation. Therefore, each `(a,b,c)` produces at most one number, and the generated four-digit numbers are in ascending numeric order.

## Complexity analysis

**Exhaustive baseline**

There are 9,000 four-digit integers from 1000 through 9999.

- Time: `O(9000)`, or `O(1)` with respect to fixed-width decimal input.
- Auxiliary space: `O(1)`.
- Output cost: proportional to the number of valid codes.

**Reduced enumeration**

There are at most:

\[
9 \times 10 \times 10=900
\]

choices for the first three digits. The fourth digit is calculated in constant time.

- Time: `O(9 × 10 × 10)`, or `O(1)` for this fixed four-digit domain.
- Auxiliary space: `O(1)`.
- Output cost: proportional to the number of valid codes.

The meaningful improvement is the candidate-space reduction from 9,000 numbers to at most 900 first-three-digit choices. The optimized version also avoids extracting four digits from every possible integer.

## Correctness proof

**Every printed number is valid.**

The first digit is selected from one through nine. The remaining digits are each selected or derived within zero through nine. The explicit checks ensure all four digits are distinct. The final digit is calculated so the digit sum equals `S`. The final divisibility check ensures the last two digits, and therefore the whole number, are divisible by four.

**Every valid number is generated.**

Consider any valid number with digits `a`, `b`, `c`, and `d`. The loops eventually choose its first three digits because they examine every permitted `a`, `b`, and `c` combination. Since the number satisfies the digit-sum condition, its final digit must equal `S - a - b - c`, which is exactly the value calculated by the algorithm. The number passes all checks and is printed.

**No valid number is printed twice.**

A four-digit number has exactly one first digit, second digit, and third digit. Each such triple is visited once. The final digit is uniquely determined by the target sum. Therefore, each valid number is printed once.

## Edge cases

- `S = 4`: no valid number exists.
- `S = 6`: the smallest possible distinct digit set is considered.
- `S = 30`: the upper end of the supplied target range is handled.
- A derived final digit below zero or above nine is rejected.
- A repeated final digit is rejected.
- Divisibility by four is checked using the final two digits.
