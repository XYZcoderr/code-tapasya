# Solution — The Odometer Rewind

## Core observation

`number % 10` extracts the final decimal digit. `number / 10` removes that digit because Java integer division truncates toward zero.

To append an extracted digit to a result, shift the result one decimal place left (`result * 10`) and add the digit.

For example, processing `482`:
- Extract `2`: result becomes `0 * 10 + 2 = 2`.
- Extract `8`: result becomes `2 * 10 + 8 = 28`.
- Extract `4`: result becomes `28 * 10 + 4 = 284`.

Negative numbers work with the same operations. Java gives a signed remainder: `-35 % 10` is `-5`, and `-35 / 10` is `-3`. Appending signed digits preserves the negative sign.

## Algorithm

1. Read the integer.
2. Initialize the reversed result to zero.
3. While the remaining number is nonzero:
   - Extract its final digit using `% 10`.
   - Check whether appending that digit would exceed the Java `int` range.
   - If it would overflow, report `OVERFLOW`.
   - Otherwise append it using multiplication by 10 and addition.
   - Remove the processed digit using `/ 10`.
4. Print the reversed result.

## Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        int reversed = 0;
        boolean overflow = false;

        while (number != 0) {
            int digit = number % 10;

            if (reversed > Integer.MAX_VALUE / 10
                    || (reversed == Integer.MAX_VALUE / 10 && digit > 7)
                    || reversed < Integer.MIN_VALUE / 10
                    || (reversed == Integer.MIN_VALUE / 10 && digit < -8)) {
                overflow = true;
                break;
            }

            reversed = reversed * 10 + digit;
            number = number / 10;
        }

        System.out.println(overflow ? "OVERFLOW" : reversed);
        scanner.close();
    }
}
```

## Why the overflow check works

The maximum `int` is `2147483647`. Before appending a digit, a positive result cannot exceed `214748364`; if it equals that boundary, the final digit cannot exceed `7`.

The minimum `int` is `-2147483648`. At the corresponding negative boundary, the final digit cannot be smaller than `-8`.

The check happens before multiplication and addition, so Java never performs an overflowing operation.

## Correctness argument

Each iteration extracts exactly the final unprocessed digit and appends it to the reversed result. The working number is then divided by ten, so that digit is not processed again. Thus, after each iteration, the result contains exactly the digits already removed, in reverse order. When no digits remain, the result is the reversed integer. The precondition check prevents any step from exceeding the `int` range; if a step would overflow, the algorithm correctly prints `OVERFLOW`.

For input zero, the loop is skipped and the result remains zero.

## Complexity

Let `d` be the number of decimal digits.

- Time: `O(d)`, one iteration per digit.
- Auxiliary space: `O(1)`, a fixed number of variables.

A Java `int` has at most ten decimal digits.
