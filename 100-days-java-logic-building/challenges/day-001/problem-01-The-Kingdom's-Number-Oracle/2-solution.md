# Solution — The Kingdom's Number Oracle

## Approach

Compare the net change with zero:

1. If `netChange > 0`, print `SURPLUS`.
2. Otherwise, if `netChange < 0`, print `SHORTFALL`.
3. Otherwise, the value must be zero, so print `BALANCED`.

The final `else` is valid because the first two branches have already excluded every positive and negative integer.

## Java Solution

```java
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int netChange = scanner.nextInt();

        if (netChange > 0) {
            System.out.println("SURPLUS");
        } else if (netChange < 0) {
            System.out.println("SHORTFALL");
        } else {
            System.out.println("BALANCED");
        }

        scanner.close();
    }
}
```

## Complexity Analysis

- **Time Complexity:** `O(1)` — the program performs a fixed number of comparisons.
- **Auxiliary Space Complexity:** `O(1)` — it stores one integer and uses a fixed amount of additional memory.

## Correctness Reasoning

Every integer is exactly one of the following: greater than zero, less than zero, or equal to zero. These cases cannot overlap, and together they cover all integers. The conditional chain checks the first two cases and uses the final `else` for the only remaining case. Therefore, exactly the required status is printed for every valid input.

## Why the Conditions Are Complete

For any integer `netChange`, exactly one of these is true: `netChange > 0`, `netChange < 0`, or `netChange == 0`. The first two branches handle positive and negative values. If both comparisons are false, the value must be zero, so the final branch prints `BALANCED`. Since the cases do not overlap, the program prints exactly one status.

## Complexity

The program performs at most two comparisons, regardless of the input value, so the running time is `O(1)`. It stores one input integer and a fixed amount of scanner and control-flow state, so auxiliary space is `O(1)`.
