# Solution — The Metro Station Staircase Display

## Approach: Inner loop bounded by the current row

The outer loop selects rows from `1` through `N`.

For a selected row `row`, the inner loop runs from `1` through `row`. Therefore, row 1 prints one star, row 2 prints two stars, and so on.

### Java solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        for (int row = 1; row <= n; row++) {
            for (int column = 1; column <= row; column++) {
                if (column > 1) {
                    System.out.print(" ");
                }

                System.out.print("*");
            }

            System.out.println();
        }

        scanner.close();
    }
}
```

## Why the inner condition is `column <= row`

The current row number is also the required number of stars in that row.

- When `row = 1`, the inner loop executes once.
- When `row = 2`, it executes twice.
- When `row = 3`, it executes three times.

The inner loop's upper bound changes as the outer loop advances.

## Complexity analysis

The inner-loop executions are:

$
1 + 2 + 3 + \cdots + N
$

Using the arithmetic-series formula:

$
\frac{N(N+1)}{2}
$

Therefore:

- **Time complexity:** `O(N^2)`.
- **Auxiliary space complexity:** `O(1)`, because the output is printed directly and no pattern is stored.

## Correctness argument

The outer loop visits each row number `i` from `1` through `N`. For a fixed row `i`, the inner loop visits columns `1` through `i`, printing one star per iteration. Thus, exactly `i` stars are printed on row `i`.

After the inner loop ends, a newline is printed. Therefore, each row is placed on its own line and contains exactly the required number of stars. Since the outer loop executes exactly `N` times, the program prints exactly `N` rows.

## Key difference from a rectangle

In a rectangle, the inner-loop bound is constant: `columns`.

In this triangle, the inner-loop bound is the current row: `row`.

That one change creates a different shape.
