# Solution — The Palindrome Checkpoint

## Core idea

A non-negative decimal number is a palindrome exactly when its reversed digit value equals its original value.

Save the original input. Repeatedly extract the final digit using `% 10`, append it to a reversed value using `reversed * 10 + digit`, and remove it from the working number using `/ 10`.

Negative values are rejected immediately according to the problem statement.

## Why use `long` for the reversed value?

A non-negative Java `int` can have ten digits. Reversing those digits can produce a value larger than the maximum `int`, even though the original input fits in an `int`. The reversed value is therefore stored in `long`, which safely holds the reversal of every non-negative Java `int`.

## Algorithm

1. Read `N`.
2. If `N < 0`, print `NO`.
3. Save `N` in `original`.
4. Set `remaining = N` and `reversed = 0`.
5. While `remaining != 0`:
   - Extract `digit = remaining % 10`.
   - Append it to `reversed`.
   - Remove the final digit from `remaining`.
6. Compare `reversed` with `original`.
7. Print `YES` if equal; otherwise print `NO`.

## Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();

        if (number < 0) {
            System.out.println("NO");
        } else {
            int original = number;
            int remaining = number;
            long reversed = 0;

            while (remaining != 0) {
                int digit = remaining % 10;
                reversed = reversed * 10 + digit;
                remaining = remaining / 10;
            }

            System.out.println(reversed == original ? "YES" : "NO");
        }

        scanner.close();
    }
}
```

## Correctness argument

Negative inputs are rejected as specified. For a non-negative input, every loop iteration extracts the last unprocessed digit and appends it to the reversed value. Division by ten removes that digit, so each digit is processed exactly once. After the loop, `reversed` is precisely the number formed by reversing the original digits. Comparing it with the saved original therefore returns `YES` exactly when the digits are symmetric.

The `long` type safely stores the reversed value for every non-negative Java `int`. For zero, the loop is skipped and both values remain zero, so the result is `YES`.

## Complexity

Let `d` be the number of decimal digits.

- Time: `O(d)`, one iteration per digit.
- Auxiliary space: `O(1)`, a fixed number of variables.

At most ten iterations are required for the stated input range.
