# Solution — The Orbit Grid Switchboard

## Java Solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int rows = scanner.nextInt();
        int columns = scanner.nextInt();

        for (int row = 1; row <= rows; row++) {
            for (int column = 1; column <= columns; column++) {
                if ((row + column) % 2 == 0) {
                    System.out.print("A");
                } else {
                    System.out.print("S");
                }
            }
            System.out.println();
        }

        scanner.close();
    }
}
```

## How the Program Works

1. Read the number of rows and columns.
2. The outer loop visits rows from `1` through `R`.
3. The inner loop visits columns from `1` through `C`.
4. For each position, calculate `row + column`.
5. If the sum is even, print `A`.
6. Otherwise, print `S`.
7. Print a newline after completing each row.

## What Is Different from a Square Checkerboard?

The selection rule is identical. Only the dimensions change.

- The outer loop ends at `rows`.
- The inner loop ends at `columns`.

This is the correct way to generalize a square-grid solution. Do not use `rows` as the inner-loop limit or `columns` as the outer-loop limit.

## Why Does the Same Parity Rule Work?

The top-left position `(1, 1)` has an even sum and receives `A`.

Moving right increases the column by one. Moving down increases the row by one. Either change flips the parity of the coordinate sum, so the state changes.

This reasoning does not depend on the grid being square.

## Complexity Analysis

Let `R` be the number of rows and `C` be the number of columns.

### Time Complexity: `O(R * C)`

The outer loop runs `R` times. For each row, the inner loop runs `C` times. Each cell requires constant work.

Therefore, the time complexity is `O(R * C)`.

### Auxiliary Space Complexity: `O(1)`

Only a fixed number of variables are used. The grid is printed directly rather than stored.

## Correctness Argument

The outer loop visits every row from `1` through `R`, and the inner loop visits every column from `1` through `C`. Thus, every cell in the rectangular grid is visited exactly once.

For each cell `(row, column)`, the program prints `A` when the coordinate sum is even and `S` when it is odd.

The top-left cell has coordinate sum `2`, so it receives `A`. Moving one step horizontally or vertically changes exactly one coordinate by one, flipping the parity and therefore the symbol. This guarantees that every horizontal and vertical pair of neighboring cells has opposite symbols.

Each cell contributes exactly one character, and each row is terminated by a newline. Therefore, the output contains exactly `R` rows and `C` characters per row, satisfying the specification.
