# Solution — The Asteria Observatory's Signal Classification

## 1. Approach

The strength range is divided into three ordered, non-overlapping categories.

Check the lower category first:
1. If `strength < 30`, print `WEAK`.
2. Otherwise, if `strength <= 70`, print `STABLE`.
3. Otherwise, print `STRONG`.

Why is the second condition only `strength <= 70`? Because reaching the second branch proves that `strength < 30` was false. Therefore, `strength` is already at least 30. The second branch consequently represents the complete interval from 30 through 70.

## 2. Algorithm

1. Read `strength`.
2. If `strength < 30`, print `WEAK`.
3. Else if `strength <= 70`, print `STABLE`.
4. Else, print `STRONG`.

## 3. Java Solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int strength = scanner.nextInt();

        if (strength < 30) {
            System.out.println("WEAK");
        } else if (strength <= 70) {
            System.out.println("STABLE");
        } else {
            System.out.println("STRONG");
        }

        scanner.close();
    }
}
```

## 4. Complexity Analysis

- **Time Complexity:** O(1). The program evaluates a fixed number of conditions.
- **Auxiliary Space Complexity:** O(1). It stores only the input value and uses no data structure that grows with input size.

## 5. Why This Solution Is Appropriate

The categories are ordered by increasing thresholds. An `if-else-if-else` chain expresses that order directly and guarantees that only one output branch executes. The solution is short, but its correctness depends on understanding how each failed condition narrows the remaining possible input range.

## 6. Implementation Notes

- Use `<` when the category excludes its threshold and begins below it.
- Use `<=` when the category includes its upper threshold.
- Later branches can omit lower-bound checks when earlier branches have already excluded lower values.
- Preserve the exact output labels required by the problem.
