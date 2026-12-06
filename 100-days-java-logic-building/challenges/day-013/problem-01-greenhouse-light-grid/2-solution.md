# Solution — The Greenhouse Light Grid

## Approach: Nested loops

A rectangle has two dimensions:

- The number of rows determines how many lines to print.
- The number of columns determines how many stars appear on each line.

The outer loop handles rows. For every row, the inner loop prints all columns.

### Java solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int rows = scanner.nextInt();
        int columns = scanner.nextInt();

        for (int row = 1; row <= rows; row++) {
            for (int column = 1; column <= columns; column++) {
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

## How the loops cooperate

1. The outer loop selects a row.
2. The inner loop visits every column in that row.
3. Each inner iteration prints one star, adding a separator first except before the first star.
4. Once the inner loop finishes, `println()` moves to the next output line.
5. The outer loop advances to the next row.

The inner loop starts again from column `1` for every new row.

## Complexity analysis

Let `R` be the number of rows and `C` be the number of columns.

- **Time complexity:** `O(R * C)`, because one star is printed for each of the `R × C` positions.
- **Auxiliary space complexity:** `O(1)`, because the program uses a fixed number of variables and does not store the grid.

The output contains `R × C` symbols, so producing the output itself necessarily requires that much output work.

## Correctness argument

The outer loop takes each row value from `1` through `R` exactly once. For each selected row, the inner loop takes each column value from `1` through `C` exactly once and prints one star.

After all `C` stars for a row have been printed, the program prints a newline. Therefore, each row contains exactly `C` stars, and exactly `R` rows are produced.

Thus, the output is precisely an `R`-by-`C` rectangle.

## Common implementation detail

Do not print a newline inside the inner loop. Doing so would put each star on a separate line. The newline belongs after the inner loop, because one complete row must be finished before moving to the next row.
