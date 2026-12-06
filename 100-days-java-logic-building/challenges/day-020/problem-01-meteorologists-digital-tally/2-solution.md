# Solution — The Meteorologist's Digital Tally

## Java solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();
        int sum = 0;

        while (number > 0) {
            int digit = number % 10;
            sum = sum + digit;
            number = number / 10;
        }

        System.out.println(sum);
        scanner.close();
    }
}
```

## Why this solution works

The algorithm repeatedly separates the last decimal digit from the unprocessed part of the number.

- `number % 10` gives the last digit.
- Adding that digit to `sum` records its contribution.
- `number / 10` removes the last digit because Java integer division discards the fractional part.

The loop stops when no unprocessed digits remain.

## Complexity analysis

Let `d` be the number of decimal digits in `N`.

- **Time complexity:** `O(d)`. Each iteration processes exactly one digit.
- **Auxiliary space complexity:** `O(1)`. The algorithm uses a fixed number of variables.

Since a Java `int` has at most 10 decimal digits, the loop executes at most 10 times for the given constraints.

## Important zero case

For `N = 0`, the condition `number > 0` is false immediately. The initial value of `sum` is already `0`, which is the correct answer.

This works because the problem defines the digit sum of zero as zero. No special branch is necessary.
