# Solution — The Museum's Pixel Display

## Java Solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        for (int row = 1; row <= n; row++) {
            for (int column = 1; column <= n; column++) {
                System.out.print("*");
            }
            System.out.println();
        }

        scanner.close();
    }
}
```

## How the Program Works

1. Read `N`, the side length of the square.
2. Start the outer loop at row `1` and continue through row `N`.
3. For each row, start the inner loop at column `1` and continue through column `N`.
4. Print one asterisk for every column visited.
5. After the inner loop finishes, print a newline. This moves output to the next row.

## Why Are There Two Loops?

A square is a two-dimensional arrangement. A single loop naturally counts one sequence of positions. A nested loop gives us two independent coordinates:

- `row` identifies the horizontal line being printed.
- `column` identifies a position within that line.

The outer loop controls how many lines exist. The inner loop controls how many symbols appear on each line.

## Complexity Analysis

Let `N` be the side length.

### Time Complexity: `O(N^2)`

The outer loop runs `N` times. For each outer-loop iteration, the inner loop also runs `N` times.

Total asterisk-print operations:

`N * N = N^2`

Therefore, the time complexity is `O(N^2)`.

### Auxiliary Space Complexity: `O(1)`

The program uses a fixed number of variables: `n`, `row`, and `column`. It does not create an array or another data structure whose size grows with `N`.

The output itself is not counted as auxiliary working space.

## Correctness Argument

Consider any valid input `N`.

- The outer loop takes the values `1, 2, ..., N`, so it executes exactly `N` times. Thus, exactly `N` rows are printed.
- During each outer-loop iteration, the inner loop takes the values `1, 2, ..., N`, so it prints exactly `N` asterisks.
- The newline is printed after the inner loop, so each group of `N` asterisks occupies a separate line.
- No other character is printed.

Therefore, the program prints exactly `N` rows, each containing exactly `N` asterisks. This is precisely the required solid square.
