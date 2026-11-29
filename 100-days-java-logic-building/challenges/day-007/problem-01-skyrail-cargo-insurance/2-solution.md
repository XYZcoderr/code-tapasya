# Solution — The Skyrail Courier Guild's Cargo Insurance

## 1. Approach

This is a piecewise decision: the output depends on which interval contains the input mass.

Check the categories from the smallest threshold upward:
1. If `mass <= 10`, choose 12 credits.
2. Otherwise, if `mass <= 50`, the mass is already known to be greater than 10, so choose 30 credits.
3. Otherwise, the mass is greater than 50, so choose 65 credits.

The order matters. The `else if` structure ensures that exactly one category is selected. Notice that the second condition does not need to repeat `mass > 10`: reaching it already proves that the first condition was false.

## 2. Algorithm

1. Read `mass`.
2. If `mass <= 10`, set the charge to 12.
3. Else if `mass <= 50`, set the charge to 30.
4. Else, set the charge to 65.
5. Print the charge.

## 3. Java Solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int mass = scanner.nextInt();
        int charge;

        if (mass <= 10) {
            charge = 12;
        } else if (mass <= 50) {
            charge = 30;
        } else {
            charge = 65;
        }

        System.out.println(charge);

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
