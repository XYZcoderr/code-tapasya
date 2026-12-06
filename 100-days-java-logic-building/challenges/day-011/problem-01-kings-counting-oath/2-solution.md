# Solution — The King's Counting Oath

## Approach: One counting loop with an accumulator

We need to perform two actions for each integer from `1` through `N`:

1. Print the current integer.
2. Add the current integer to a running sum.

Both actions depend on the same sequence, so one loop is sufficient.

### Java solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int sum = 0;

        for (int number = 1; number <= n; number++) {
            if (number > 1) {
                System.out.print(" ");
            }

            System.out.print(number);
            sum = sum + number;
        }

        System.out.println();
        System.out.println(sum);

        scanner.close();
    }
}
```

## How the solution works

- `number = 1` initializes the loop at the first natural number.
- `number <= n` keeps the loop running while the current number is within the required inclusive range.
- `number++` advances to the next integer after each iteration.
- `sum` starts at zero because no values have been added yet.
- `sum = sum + number` adds the current value to the accumulated total.
- The `number > 1` check prints a separator before every number except the first. This prevents leading and trailing spaces.
- After the loop, a newline ends the sequence line, and the accumulated sum is printed on the second line.

## Complexity analysis

Let `N` be the input value.

- **Time complexity:** `O(N)`. The loop executes exactly `N` times, and each iteration performs constant-time work.
- **Auxiliary space complexity:** `O(1)`. The program maintains only a fixed number of variables, regardless of `N`.

The output itself contains `N` numbers. Output storage is not accumulated in a data structure; values are printed as the loop proceeds.

## Correctness argument

At the beginning of the iteration for a particular value `number = k`, where $1$:

- All integers from `1` through `k - 1` have already been printed.
- `sum` equals $1$.

During the iteration:

- The program prints `k`.
- It updates `sum` to the previous sum plus `k`, making it $1$.

Therefore, after the final iteration, all integers from `1` through `N` have been printed and `sum` equals their total. The loop then stops because the next value is `N + 1`, which does not satisfy `number <= n`.

Thus, the program produces exactly the required output.

## Why not use a formula here?

The goal of this first problem is to practise iteration: visiting each value in a range and updating state. A mathematical formula is a useful alternative, but it would bypass the central learning objective of this exercise. The challenge problem explores that alternative explicitly.
