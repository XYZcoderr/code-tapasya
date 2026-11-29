# Solution — The Twin Engines' Performance Trial

## Approach

Read the two values and compare them using an ordered decision:
1. If `speedA > speedB`, Engine A is faster.
2. Otherwise, if `speedB > speedA`, Engine B is faster.
3. If neither value is greater, the values must be equal, so the result is a tie.

The final branch is safe because for two integers, exactly one of these relationships is true: A is greater, B is greater, or A equals B.

## Algorithm

1. Read `speedA` and `speedB`.
2. If `speedA` is greater than `speedB`, print `ENGINE_A`.
3. Else if `speedB` is greater than `speedA`, print `ENGINE_B`.
4. Else print `TIE`.

## Java Solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int speedA = scanner.nextInt();
        int speedB = scanner.nextInt();

        if (speedA > speedB) {
            System.out.println("ENGINE_A");
        } else if (speedB > speedA) {
            System.out.println("ENGINE_B");
        } else {
            System.out.println("TIE");
        }

        scanner.close();
    }
}
```

## Complexity Analysis

- **Time Complexity:** O(1). The program performs a fixed number of comparisons and assignments, independent of the magnitude of the input values.
- **Auxiliary Space Complexity:** O(1). Only a fixed number of integer variables are used.

## Correctness Argument

For any two integers, exactly one relationship holds: `speedA > speedB`, `speedB > speedA`, or `speedA == speedB`. The first branch prints `ENGINE_A` exactly in the first case. If that branch does not run, the second branch prints `ENGINE_B` exactly in the second case. If neither comparison is true, the values must be equal, and the final branch prints `TIE`. Therefore, every valid input produces the required result.

## Why This Is an Appropriate Beginner Solution

The solution uses direct comparisons and simple variables. It does not require sorting, arrays, collections, or a library function. The goal is to make the decision logic visible and easy to reason about before introducing more advanced techniques.
