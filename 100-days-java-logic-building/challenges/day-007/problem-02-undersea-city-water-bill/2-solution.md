# Solution — The Undersea City's Water Conservation Bill

## 1. Approach

The key is to distinguish a progressive tariff from a flat category charge.

The bill is accumulated band by band:
- If usage is at most 100, every unit is charged at 2 credits.
- If usage is between 101 and 200, charge the first 100 units at 2 credits, then charge only the remaining units at 3 credits.
- If usage exceeds 200, charge the first 100 units at 2 credits, the next 100 units at 3 credits, and only the units above 200 at 5 credits.

The fixed cost of the completed lower bands must be carried forward:
- First band total: 100 × 2 = 200.
- First and second bands total: 200 + (100 × 3) = 500.

Use `long` for the bill calculation so the solution remains safe at the maximum input, even if the constraints are increased later.

## 2. Algorithm

1. Read `units`.
2. If `units <= 100`, calculate `bill = units * 2`.
3. Else if `units <= 200`, calculate `bill = 200 + (units - 100) * 3`.
4. Else, calculate `bill = 500 + (units - 200) * 5`.
5. Print `bill`.

## 3. Java Solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int units = scanner.nextInt();
        long bill;

        if (units <= 100) {
            bill = (long) units * 2;
        } else if (units <= 200) {
            bill = 200L + (long) (units - 100) * 3;
        } else {
            bill = 500L + (long) (units - 200) * 5;
        }

        System.out.println(bill);

        scanner.close();
    }
}
```

## 4. Complexity Analysis

- **Time Complexity:** O(1). A fixed number of conditions and arithmetic operations are performed.
- **Auxiliary Space Complexity:** O(1). Only a fixed number of variables are used.

## 5. Why This Is a Good Beginner Solution

The ordered `if-else-if-else` structure mirrors the piecewise rule. Each branch corresponds to one clearly defined region of the input domain. This makes it straightforward to compare the code against the problem statement and verify that no interval is missing.

## 6. Implementation Notes

- The conditions are checked in order.
- Once a branch is selected, the remaining branches are skipped.
- For progressive calculations, include the accumulated cost of all completed lower bands.
- Use a numeric type capable of safely storing the result.
