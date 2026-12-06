# Solution — The Lighthouse Checkerboard

## Java Solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        for (int row = 1; row <= n; row++) {
            for (int column = 1; column <= n; column++) {
                if ((row + column) % 2 == 0) {
                    System.out.print("X");
                } else {
                    System.out.print("O");
                }
            }
            System.out.println();
        }

        scanner.close();
    }
}
```

## How the Program Works

1. Read `N`, the side length of the square grid.
2. The outer loop visits rows from `1` through `N`.
3. The inner loop visits columns from `1` through `N`.
4. For each cell, calculate `row + column`.
5. If the sum is even, print `X`.
6. Otherwise, print `O`.
7. After all columns in a row have been processed, print a newline.

## Why Does Coordinate Parity Work?

The top-left cell has coordinates `(1, 1)`. Its sum is `2`, which is even, so it receives `X`.

Moving one step right increases the column by one. Moving one step down increases the row by one. Either move changes the parity of the coordinate sum, so the symbol switches.

Moving diagonally down and right increases both coordinates by one. The sum increases by two, so its parity stays the same. That is why diagonal cells can have the same symbol.

## Complexity Analysis

Let `N` be the side length.

### Time Complexity: `O(N^2)`

The outer loop runs `N` times, and the inner loop runs `N` times for each outer-loop iteration. Each cell performs a constant amount of arithmetic and comparison.

Therefore, the total work is proportional to `N * N`, giving `O(N^2)` time complexity.

### Auxiliary Space Complexity: `O(1)`

The program uses only a fixed number of variables and prints each symbol immediately. It does not store the grid.

## Correctness Argument

The outer loop visits every row from `1` to `N`, and the inner loop visits every column from `1` to `N`. Thus, every grid position is visited exactly once.

At a position `(row, column)`, the program prints `X` exactly when the coordinate sum is even and `O` otherwise.

The top-left coordinate sum is even, so the first symbol is `X`. Moving horizontally or vertically changes exactly one coordinate by one, which changes the parity of the sum and therefore changes the symbol. Thus, every horizontal and vertical pair of neighboring cells has opposite symbols.

Each inner-loop iteration prints exactly one character, and the newline after the inner loop ends the row. Therefore, the program prints exactly an `N` by `N` checkerboard with the required starting symbol.
