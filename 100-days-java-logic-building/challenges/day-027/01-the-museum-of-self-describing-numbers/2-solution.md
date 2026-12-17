# Solution — The Museum of Self-Describing Numbers

## Approach

1. Read the non-negative integer N.
2. Count its decimal digits. Treat 0 as a one-digit number.
3. Keep a separate variable `remaining` so the original N is preserved for the final comparison.
4. Repeatedly extract the last digit using `remaining % 10`.
5. Raise that digit to the digit count using integer multiplication, not floating-point `Math.pow`.
6. Add the result to a `long` sum.
7. Remove the processed digit using integer division by 10.
8. For N = 0, the loop has no iterations, and the sum remains 0; this correctly matches N.
9. Compare the sum with the original N and print the required classification.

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

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();

        int digitCount = countDigits(number);
        int remaining = number;
        long sum = 0;

        if (number == 0) {
            sum = 0;
        } else {
            while (remaining > 0) {
                int digit = remaining % 10;
                sum += integerPower(digit, digitCount);
                remaining /= 10;
            }
        }

        if (sum == number) {
            System.out.println("ARMSTRONG");
        } else {
            System.out.println("NOT ARMSTRONG");
        }
    }
}
```

## Explanation of the implementation

`countDigits` handles zero explicitly because a loop that repeatedly divides zero by ten would execute zero times even though its decimal representation has one digit.

`integerPower` uses repeated multiplication. This keeps the calculation in integer arithmetic. `remaining` is a working copy; the original `number` is never changed.

The accumulator is a `long`: for the maximum input, a digit contribution can be as large as 9¹⁰, which does not fit in a signed 32-bit integer.

## Correctness proof

Let the decimal representation of N contain k digits d₁ through dₖ. The digit-count routine returns k for every positive input and returns 1 for zero, matching the stated convention. The extraction loop repeatedly obtains the last remaining decimal digit with remainder modulo 10 and removes it with integer division by 10. Therefore, every decimal digit is processed exactly once. For each extracted digit d, integerPower(d, k) computes d multiplied by itself k times, which is precisely dᵏ. The `sum` variable consequently contains the sum of the k required digit powers. The program prints ARMSTRONG exactly when this sum equals the unchanged original input N. That is the definition of an Armstrong number, so the classification is correct. For N = 0, the sum is 0 and the comparison is true, also matching the definition.

## Complexity analysis

Let k be the number of decimal digits. Counting digits takes O(k). Each of the k digits is extracted once, and each power is computed using k multiplications, so the total time is O(k²). Since N ≤ 1,000,000,000, k ≤ 10 and the work is tiny. Auxiliary space is O(1): only a fixed number of variables are used.

## Implementation pitfalls

- The exponent is the number of digits, not a fixed value of 3. For example, 9474 uses fourth powers.
- Count digits before destructively extracting them. Preserve the original number for the final equality check.
- Zero must be treated as a one-digit number. Its digit-power sum is 0¹ = 0.
- Every single-digit non-negative integer is Armstrong under this definition.
- Use integer multiplication for powers. Floating-point exponentiation can introduce rounding concerns when an exact integer equality is required.
- Use `long` for the sum. With the stated bound, a digit power such as 9¹⁰ is larger than the maximum signed 32-bit integer.
- Do not reverse the number as part of this problem. Digit extraction is enough and does not depend on digit order.
- Do not accidentally add the original number to the sum or compare against the shrinking `remaining` variable.
- The input is non-negative, so there is no need to handle a minus sign in the digit loop.
