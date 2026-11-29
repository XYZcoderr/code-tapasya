# Solution — The Aurora Rescue Drone's Launch Check

## 1. Approach

The approved interval includes both endpoints. Therefore, a value is safe when it satisfies both comparisons:
- It must not be smaller than the lower limit.
- It must not be greater than the upper limit.

Use `>=` for the lower comparison and `<=` for the upper comparison. A strict comparison (`>` or `<`) would incorrectly reject a charge that is exactly on an approved boundary.

The two conditions must be joined with AND because both restrictions must hold at the same time.

## 2. Algorithm

1. Read `charge`, `minimumSafe`, and `maximumSafe`.
2. Check whether `charge >= minimumSafe`.
3. Check whether `charge <= maximumSafe`.
4. If both comparisons are true, print `LAUNCH`.
5. Otherwise, print `HOLD`.

## 3. Java Solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int charge = scanner.nextInt();
        int minimumSafe = scanner.nextInt();
        int maximumSafe = scanner.nextInt();

        if (charge >= minimumSafe && charge <= maximumSafe) {
            System.out.println("LAUNCH");
        } else {
            System.out.println("HOLD");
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
