# Solution — The Snowflake's Diamond Trail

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

        for (int row = n - 1; row >= 1; row--) {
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

The solution has two outer loops.

### Phase 1: Expanding upper half

The first outer loop runs from `row = 1` through `row = N`.

For each row:

- Print `N - row` leading spaces.
- Print `2 * row - 1` asterisks.
- Print a newline.

This produces the top half and the widest middle row.

### Phase 2: Contracting lower half

The second outer loop starts at `N - 1` and decreases to `1`.

It uses the same formulas:

- Print `N - row` leading spaces.
- Print `2 * row - 1` asterisks.
- Print a newline.

Starting from `N - 1` is important. It prevents the middle row from being printed a second time.

## Why Reuse the Same Formulas?

The diamond is symmetric. Its lower half is the upper half in reverse order.

Instead of inventing a separate formula for the lower half, the program reuses the same relationship between row number, spaces, and asterisks. Only the direction of the outer loop changes.

This is a valuable way to solve symmetric problems: identify the repeated structure and reverse its progression.

## Complexity Analysis

Let `N` be the number of rows in the upper half, including the middle row.

The total number of output rows is:

`N + (N - 1) = 2N - 1`

The number of characters printed across all rows grows proportionally to `N^2`.

Therefore:

- Time complexity: `O(N^2)`.
- Auxiliary space complexity: `O(1)`.

The output is printed directly and is not stored.

## Correctness Argument

The first outer loop prints rows `1` through `N`. For each row `r`, it prints exactly `N - r` spaces and `2r - 1` asterisks. Thus, it creates the expanding upper half and includes the widest middle row.

The second outer loop prints rows `N - 1` down through `1`. It applies the same formulas, so it reproduces the upper-half rows in reverse order.

Because the second loop begins at `N - 1`, the middle row is not repeated.

The total number of rows is `N + N - 1 = 2N - 1`. The resulting pattern expands to the center and contracts symmetrically, with no trailing spaces.
