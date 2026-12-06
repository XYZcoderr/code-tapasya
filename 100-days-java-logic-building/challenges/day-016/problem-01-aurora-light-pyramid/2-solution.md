# Solution — The Aurora Light Pyramid

## Java Solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        for (int row = 1; row <= n; row++) {
            for (int space = 1; space <= n - row; space++) {
                System.out.print(" ");
            }

            for (int star = 1; star <= 2 * row - 1; star++) {
                System.out.print("*");
            }

            System.out.println();
        }

        scanner.close();
    }
}
```

## How the Program Works

1. Read `N`, the number of rows.
2. The outer loop selects rows from `1` through `N`.
3. The first inner loop prints `N - row` leading spaces.
4. The second inner loop prints `2 * row - 1` asterisks.
5. Print a newline after both inner loops finish.

## Deriving the Two Inner-Loop Bounds

### Leading spaces

The first row needs `N - 1` leading spaces. Each next row needs one fewer. Therefore, row `r` needs:

`N - r`

leading spaces.

### Asterisks

The rows contain `1, 3, 5, 7, ...` asterisks.

This is the sequence of odd positive integers. The odd number at position `r` is:

`2 * r - 1`

Therefore, row `r` needs `2 * row - 1` asterisks.

## Complexity Analysis

Let `N` be the number of rows.

The total number of spaces printed is:

`(N - 1) + (N - 2) + ... + 1 + 0`

The total number of asterisks printed is:

`1 + 3 + 5 + ... + (2N - 1)`

Both totals grow proportionally to `N^2`. Therefore, the time complexity is `O(N^2)`.

### Auxiliary Space Complexity: `O(1)`

The program uses a fixed number of integer variables and prints directly. It does not store the pattern in a data structure.

## Correctness Argument

The outer loop visits every row `r` from `1` through `N`, so exactly `N` rows are printed.

For each row `r`:

- The first inner loop executes exactly `N - r` times, printing the required leading spaces.
- The second inner loop executes exactly `2r - 1` times, printing the required asterisks.
- A newline is printed after both loops, ending the current row.

Thus, every row has the specified alignment and width, and the program prints exactly the required centered pyramid.
