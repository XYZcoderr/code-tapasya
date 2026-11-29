# Solution — The Midnight Museum's Entry Window

## 1. Approach

This schedule uses a half-open interval: the start is included, but the end is excluded.

The visitor may enter when:
- `entryMinute >= openingMinute`: arriving exactly at opening is allowed.
- `entryMinute < closingMinute`: arriving exactly at closing is not allowed.

Join these checks with AND. Notice that the two comparison operators are intentionally different: `>=` at the start and `<` at the end.

This convention is widely used in scheduling and programming because adjacent intervals can meet without overlapping. For example, one session can cover [540, 600) and the next can cover [600, 660). Minute 600 belongs to the second session, not both.

## 2. Algorithm

1. Read `entryMinute`, `openingMinute`, and `closingMinute`.
2. Check whether `entryMinute >= openingMinute`.
3. Check whether `entryMinute < closingMinute`.
4. If both checks are true, print `ADMIT`.
5. Otherwise, print `WAIT`.

## 3. Java Solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int entryMinute = scanner.nextInt();
        int openingMinute = scanner.nextInt();
        int closingMinute = scanner.nextInt();

        if (entryMinute >= openingMinute && entryMinute < closingMinute) {
            System.out.println("ADMIT");
        } else {
            System.out.println("WAIT");
        }

        scanner.close();
    }
}
```

## 4. Complexity Analysis

- **Time Complexity:** O(1). The program reads a fixed number of integers and performs a fixed number of comparisons.
- **Auxiliary Space Complexity:** O(1). It uses a fixed number of integer variables and no data structure whose size grows with the input.

## 5. Why This Is the Right Beginner Solution

The problem asks whether one value belongs to a precisely defined interval. Two direct comparisons express that rule without loops, arrays, sorting, or helper methods. Keeping the comparisons visible makes the endpoint behavior easy to inspect.

## 6. Implementation Notes

- `>=` means greater than or equal to.
- `<=` means less than or equal to.
- `>` means strictly greater than.
- `<` means strictly less than.
- `&&` means both comparisons must be true.

Choose each operator from the wording of the requirement, not by habit.
