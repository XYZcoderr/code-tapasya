# Complete Explanation — The Museum of Self-Describing Numbers

## 1. Understand the mathematical rule

An Armstrong number is a non-negative integer that can be reconstructed by this process:

1. Count the decimal digits.
2. Raise every digit to that count.
3. Add the powers.
4. Compare the sum with the original number.

If the number has k digits, the condition is:

\[
N = d_1^k + d_2^k + \cdots + d_k^k
\]

The exponent is not always three. It depends on the number of digits.

## 2. Work through examples before coding

For 153, k = 3:

\[
1^3 + 5^3 + 3^3 = 1 + 125 + 27 = 153
\]

For 9474, k = 4:

\[
9^4 + 4^4 + 7^4 + 4^4 = 9474
\]

For 123:

\[
1^3 + 2^3 + 3^3 = 36 \ne 123
\]

## 3. Prerequisites and where this fits

This problem belongs to digit mathematics and number properties. It builds directly on:
- Counting digits using repeated division by ten.
- Extracting the last digit using remainder by ten.
- Removing the last digit using integer division by ten.
- Repetition with loops.
- Exact integer arithmetic and choosing a safe numeric type.

## 4. Count digits first

The exponent depends on the number of digits. Count digits before starting extraction.

Zero needs an explicit rule: its ordinary decimal representation has one digit. Without the special case, a `while (number > 0)` loop would count zero digits.

## 5. Extract digits using arithmetic

For a positive integer:
- `remaining % 10` gives the last digit.
- `remaining / 10` removes the last digit.

For 153, the extracted sequence is 3, 5, 1. The order does not affect the sum, but each digit must be processed exactly once.

## 6. Compute powers exactly

Use repeated multiplication to compute d raised to k. For example, 5³ is computed as 5 × 5 × 5.

Avoid floating-point exponentiation for an exact equality problem. The upper bound allows the result to fit in Java `long`.

## 7. Preserve the original input

The working variable shrinks as digits are removed. Keep the original number unchanged and compare the final sum against it.

## 8. Detailed dry run

## Trace 1: N = 153

The number has three digits, so every digit is raised to power 3.

| Step | Remaining before extraction | Extracted digit | Digit cube | Running sum |
|---:|---:|---:|---:|---:|
| 1 | 153 | 3 | 27 | 27 |
| 2 | 15 | 5 | 125 | 152 |
| 3 | 1 | 1 | 1 | 153 |

The original input is 153 and the accumulated sum is 153. Output: `ARMSTRONG`.

## Trace 2: N = 123

The digit count is three.

- 3³ = 27; sum becomes 27.
- 2³ = 8; sum becomes 35.
- 1³ = 1; sum becomes 36.

The sum is 36, not 123. Output: `NOT ARMSTRONG`.

## Trace 3: N = 9474

The digit count is four, not three.

- 4⁴ = 256.
- 7⁴ = 2401; running sum becomes 2657.
- 4⁴ = 256; running sum becomes 2913.
- 9⁴ = 6561; final sum becomes 9474.

Output: `ARMSTRONG`.

## Trace 4: N = 0

The digit-count helper returns 1. There are no positive digits to extract, so the sum remains 0. The sum equals the original input. Output: `ARMSTRONG`.


## 9. Java implementation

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

## 10. Correctness proof

Let the decimal representation of N contain k digits d₁ through dₖ. The digit-count routine returns k for every positive input and returns 1 for zero, matching the stated convention. The extraction loop repeatedly obtains the last remaining decimal digit with remainder modulo 10 and removes it with integer division by 10. Therefore, every decimal digit is processed exactly once. For each extracted digit d, integerPower(d, k) computes d multiplied by itself k times, which is precisely dᵏ. The `sum` variable consequently contains the sum of the k required digit powers. The program prints ARMSTRONG exactly when this sum equals the unchanged original input N. That is the definition of an Armstrong number, so the classification is correct. For N = 0, the sum is 0 and the comparison is true, also matching the definition.

## 11. Complexity analysis

Let k be the number of decimal digits. Counting digits takes O(k). Each of the k digits is extracted once, and each power is computed using k multiplications, so the total time is O(k²). Since N ≤ 1,000,000,000, k ≤ 10 and the work is tiny. Auxiliary space is O(1): only a fixed number of variables are used.

## 12. Common mistakes

- The exponent is the number of digits, not a fixed value of 3. For example, 9474 uses fourth powers.
- Count digits before destructively extracting them. Preserve the original number for the final equality check.
- Zero must be treated as a one-digit number. Its digit-power sum is 0¹ = 0.
- Every single-digit non-negative integer is Armstrong under this definition.
- Use integer multiplication for powers. Floating-point exponentiation can introduce rounding concerns when an exact integer equality is required.
- Use `long` for the sum. With the stated bound, a digit power such as 9¹⁰ is larger than the maximum signed 32-bit integer.
- Do not reverse the number as part of this problem. Digit extraction is enough and does not depend on digit order.
- Do not accidentally add the original number to the sum or compare against the shrinking `remaining` variable.
- The input is non-negative, so there is no need to handle a minus sign in the digit loop.

## 13. Transferable lessons

1. Translate a mathematical definition into a sequence of precise operations.
2. When an exponent or rule depends on input structure, compute that structure before processing.
3. Preserve the original value when a working copy is destructively transformed.
4. Use exact arithmetic when the result is compared for equality.
5. Select the accumulator type based on intermediate values, not only the input type.
