# Solution — The Kingdom of Veloria's Citizen Records

## 1. Approach

The registry's categories are ordered from youngest to oldest and form four non-overlapping intervals.

Check them in increasing order:
1. If `age < 13`, print `CHILD`.
2. Otherwise, if `age <= 19`, print `TEENAGER`.
3. Otherwise, if `age <= 59`, print `ADULT`.
4. Otherwise, print `ELDER`.

Each later branch inherits the lower bound from the failure of all earlier branches. For example, reaching the adult branch proves that the age is at least 20; therefore checking only `age <= 59` is sufficient.

## 2. Algorithm

1. Read `age`.
2. If `age < 13`, print `CHILD`.
3. Else if `age <= 19`, print `TEENAGER`.
4. Else if `age <= 59`, print `ADULT`.
5. Else, print `ELDER`.

## 3. Java Solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int age = scanner.nextInt();

        if (age < 13) {
            System.out.println("CHILD");
        } else if (age <= 19) {
            System.out.println("TEENAGER");
        } else if (age <= 59) {
            System.out.println("ADULT");
        } else {
            System.out.println("ELDER");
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
