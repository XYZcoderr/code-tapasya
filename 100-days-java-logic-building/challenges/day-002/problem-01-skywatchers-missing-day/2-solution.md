# Solution — The Skywatcher's Missing Day

## Approach

There are two valid ways for a year to qualify:

1. It is divisible by 400.
2. It is divisible by 4 and is not divisible by 100.

In Boolean form:

```text
divisible by 400 OR (divisible by 4 AND not divisible by 100)
```

## Java Solution

```java
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int year = scanner.nextInt();

        if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
            System.out.println("LEAP_YEAR");
        } else {
            System.out.println("COMMON_YEAR");
        }

        scanner.close();
    }
}
```

## Understanding the Operators

- `year % 400 == 0`: divisible by 400.
- `year % 4 == 0`: divisible by 4.
- `year % 100 != 0`: not divisible by 100.
- `&&`: both neighboring conditions must be true.
- `||`: at least one alternative must be true.

Parentheses make the intended grouping explicit.

## Alternative Decision-Tree Solution

```java
if (year % 400 == 0) {
    System.out.println("LEAP_YEAR");
} else if (year % 100 == 0) {
    System.out.println("COMMON_YEAR");
} else if (year % 4 == 0) {
    System.out.println("LEAP_YEAR");
} else {
    System.out.println("COMMON_YEAR");
}
```

This checks the most specific exception first. A year divisible by 400 is also divisible by 100, so rejecting century years before checking divisibility by 400 would incorrectly reject years such as 2000.

## Complexity

- **Time:** `O(1)` — a fixed number of remainder checks.
- **Auxiliary space:** `O(1)` — a fixed number of variables.

## Correctness Argument

A year divisible by 400 satisfies the first valid path. A year divisible by 100 but not 400 fails both valid paths and is rejected. A year divisible by 4 but not 100 satisfies the second path. A year not divisible by 4 cannot satisfy either path. These cases implement the complete Gregorian rule, so every valid input receives the required classification.
