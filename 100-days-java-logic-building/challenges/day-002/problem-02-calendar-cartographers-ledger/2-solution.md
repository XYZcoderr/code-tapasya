# Solution — The Calendar Cartographer's Ledger

## 1. Approach

We need to count how many years in an inclusive interval satisfy the Gregorian leap-year rule.

1. Read the first and last years.
2. Set a counter to zero.
3. Visit every year from the first through the last.
4. Check each year using the leap-year rule.
5. Increase the counter only when the year qualifies.
6. Print the final counter.

The loop condition must be `year <= endYear` because the ending year is included.

## 2. Java Solution

```java
import java.util.Scanner;

public class Main {

    public static boolean isLeapYear(int year) {
        return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int startYear = scanner.nextInt();
        int endYear = scanner.nextInt();

        int count = 0;

        for (int year = startYear; year <= endYear; year++) {
            if (isLeapYear(year)) {
                count++;
            }
        }

        System.out.println(count);

        scanner.close();
    }
}
```

## 3. Why Use a Method?

`isLeapYear` owns the calendar rule. It receives one year and returns `true` or `false`.

The loop owns a different responsibility: visiting the range and accumulating the number of successful checks.

This separation avoids duplicating a multi-condition expression and makes the rule easier to test independently.

## 4. Dry Run

Input:

```text
2020 2025
```

| Year | Leap year? | Count after checking |
|---:|---|---:|
| 2020 | Yes | 1 |
| 2021 | No | 1 |
| 2022 | No | 1 |
| 2023 | No | 1 |
| 2024 | Yes | 2 |
| 2025 | No | 2 |

Output:

```text
2
```

## 5. Complexity Analysis

Let `N = endYear - startYear + 1`.

- **Time Complexity:** `O(N)` because each year is visited exactly once and each leap-year check takes constant time.
- **Auxiliary Space Complexity:** `O(1)` because the program uses a fixed number of variables and does not store the range.

At most 100,000 years are inspected under the constraints.

## 6. Correctness Argument

The loop begins at `startYear`, advances by one, and continues while `year <= endYear`. Therefore, it visits every year in the inclusive interval exactly once.

For each visited year, `isLeapYear` applies the Gregorian rule. The counter increases if and only if the current year is a leap year. Consequently, after each iteration, the counter equals the number of leap years encountered so far. When the loop ends, every year in the requested interval has been examined, so the counter is exactly the required answer.

## 7. A More Efficient Mathematical Alternative

For positive year `Y`, the number of leap years from year 1 through `Y` under the proleptic Gregorian rule is:

```text
countUpTo(Y) = floor(Y / 4) - floor(Y / 100) + floor(Y / 400)
```

The count in `[startYear, endYear]` is:

```text
countUpTo(endYear) - countUpTo(startYear - 1)
```

This formula runs in `O(1)` time. The loop is the intended solution here because this challenge is designed to teach rule reuse, range traversal, and counting. The formula is an optimization to learn after the basic solution is understood.

## 8. Choosing the Right Approach

The loop is appropriate because the maximum range contains only 100,000 years. If the range extended across an extremely large number of years, inspecting each year would be wasteful and the formula would be preferable.

Algorithm choice depends on both correctness and input size.
