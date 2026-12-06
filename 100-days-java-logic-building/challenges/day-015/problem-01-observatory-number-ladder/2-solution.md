# Solution — The Observatory's Number Ladder

## Java Solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        for (int row = 1; row <= n; row++) {
            for (int count = 1; count <= row; count++) {
                if (count > 1) {
                    System.out.print(" ");
                }
                System.out.print(row);
            }
            System.out.println();
        }

        scanner.close();
    }
}
```

## How the Program Works

1. Read `N`, the required number of rows.
2. The outer loop selects each row from `1` through `N`.
3. The inner loop runs from `1` through the current row number.
4. Before printing a value, check whether it is the first value in the row.
5. Print a space only when the value is not the first one.
6. Print the current `row` value.
7. After the inner loop finishes, print a newline.

## Why Does the Inner Loop Depend on `row`?

The problem says row `i` must contain `i` values. Therefore, the number of inner-loop iterations is not a fixed input-independent number. It changes with the current row.

For row `1`, the inner loop executes once. For row `2`, it executes twice. For row `3`, it executes three times.

The outer loop variable is therefore used as the inner loop's upper bound.

## Why Is the Space Printed Conditionally?

The output requires exactly one space between adjacent numbers and no trailing space.

The first value in a row has no value before it, so it must not be preceded by a space. For every later value, print one separator first.

This condition achieves that:

```java
if (count > 1) {
    System.out.print(" ");
}
```

It avoids the common mistake of printing a space after every number and then leaving an unwanted trailing space.

## Complexity Analysis

Let `N` be the number of rows.

### Time Complexity: `O(N^2)`

The inner loop executes:

`1 + 2 + 3 + ... + N`

times across the complete program.

This sum equals:

`N * (N + 1) / 2`

The number of operations grows proportionally to `N^2`, so the time complexity is `O(N^2)`.

### Auxiliary Space Complexity: `O(1)`

Only a fixed number of integer variables are used. The program prints directly and does not store the triangle in an array or collection.

## Correctness Argument

The outer loop visits each row number from `1` through `N`, so exactly `N` rows are produced.

For a particular row `r`, the inner loop takes the values `1` through `r`. It therefore executes exactly `r` times. On every iteration, the program prints `r`.

The separator condition prints a space before every value except the first one. Thus, values are separated by exactly one space, with no leading or trailing space.

After the inner loop completes, a newline ends the row.

Therefore, row `r` contains exactly `r` copies of the integer `r`, and the complete output satisfies the required number triangle.
