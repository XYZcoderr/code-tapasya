# Solution — The Greenhouse Window Frame

## Java Solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        for (int row = 1; row <= n; row++) {
            for (int column = 1; column <= n; column++) {
                if (row == 1 || row == n || column == 1 || column == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        scanner.close();
    }
}
```

## The Core Decision

The program visits every position in the square. At each position, it asks whether the position lies on at least one boundary.

```java
row == 1 || row == n || column == 1 || column == n
```

The four parts mean:

- `row == 1`: top boundary.
- `row == n`: bottom boundary.
- `column == 1`: left boundary.
- `column == n`: right boundary.

The logical OR operator is used because satisfying any one of these conditions is enough to make a cell part of the boundary.

If the condition is true, print `*`. Otherwise, print one space.

## Why the Traversal Does Not Change

The square still contains `N` rows and `N` columns. We must inspect every one of its `N * N` positions.

The outer and inner loops are therefore the same structure used for the solid square. The difference is the conditional decision inside the inner loop.

This is a powerful pattern-building principle:

**Keep traversal and cell selection separate.**

- Traversal answers: Which position are we visiting?
- Selection answers: What should be printed at this position?

## Complexity Analysis

Let `N` be the side length.

### Time Complexity: `O(N^2)`

The outer loop executes `N` times. The inner loop executes `N` times for each outer-loop iteration. Each position performs a constant number of comparisons.

Therefore, the total work is proportional to `N * N`, giving `O(N^2)` time complexity.

### Auxiliary Space Complexity: `O(1)`

The program uses only a fixed number of variables and does not store the grid in memory. Its auxiliary space usage is constant.

The output is streamed directly to standard output.

## Correctness Argument

Consider any cell `(row, column)` in the `N` by `N` grid.

- If `row == 1`, the cell is on the top edge.
- If `row == N`, the cell is on the bottom edge.
- If `column == 1`, the cell is on the left edge.
- If `column == N`, the cell is on the right edge.

The condition joins these cases using logical OR. Thus, it is true exactly when the cell belongs to at least one boundary.

Every other cell has `row` strictly between `1` and `N` and `column` strictly between `1` and `N`. Such a cell is interior, so the `else` branch prints a space.

The nested loops visit every valid cell exactly once and print exactly one character for it. The newline after each row separates the rows.

Therefore, the program prints a hollow square with asterisks on all four boundaries and spaces in every interior position.
