# Solution — The Signal Tower's Counting Cascade

## Java Solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int number = 1;

        for (int row = 1; row <= n; row++) {
            for (int count = 1; count <= row; count++) {
                if (count > 1) {
                    System.out.print(" ");
                }
                System.out.print(number);
                number++;
            }
            System.out.println();
        }

        scanner.close();
    }
}
```

## How the Program Works

1. Read `N`, the number of rows.
2. Initialize `number` to `1`, because the sequence begins at `1`.
3. The outer loop selects rows from `1` through `N`.
4. For row `r`, the inner loop executes exactly `r` times.
5. Print the current value of `number`.
6. Increase `number` by one so the next position receives the next consecutive value.
7. After finishing a row, print a newline.
8. Do not reset `number` when the next row begins.

## Why Is `number` Separate from `row` and `count`?

Each variable has a different responsibility:

- `row` decides which row is being generated.
- `count` decides how many positions have been filled in the current row.
- `number` stores the next sequence value to print.

The row number and position count cannot replace the running number because the sequence continues across row boundaries.

## Why Must `number` Not Be Reset Inside the Outer Loop?

If `number` were reset to `1` at the beginning of every row, every row would restart the sequence. That would violate the requirement that counting continues across rows.

The variable is initialized before the outer loop and updated after every printed value. This preserves its state across all rows.

## Complexity Analysis

Let `N` be the number of rows.

### Time Complexity: `O(N^2)`

The inner loop executes:

`1 + 2 + 3 + ... + N`

times.

The total number of printed values is:

`N * (N + 1) / 2`

Therefore, the time complexity is `O(N^2)`.

### Auxiliary Space Complexity: `O(1)`

The program uses only a fixed number of variables: `n`, `number`, `row`, and `count`. No array or collection is used to store the sequence.

## Correctness Argument

Before the first row, `number` is initialized to `1`.

For each row `r`, the inner loop executes exactly `r` times. During each execution, the program prints the current `number` and then increments it by one.

Therefore:

- The first printed value is `1`.
- Every subsequent printed value is exactly one greater than the previous value.
- The running value is not reset between rows, so the sequence continues across row boundaries.
- The inner loop prints exactly `r` values in row `r`.
- The newline after the inner loop separates consecutive rows.

The outer loop executes for rows `1` through `N`. Thus, exactly `N` rows are printed, with the required triangular row lengths and a globally consecutive sequence beginning at `1`.
