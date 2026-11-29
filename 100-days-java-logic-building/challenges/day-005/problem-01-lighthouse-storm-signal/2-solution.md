# Solution — The Lighthouse's Storm-Signal Console

## 1. Approach

Translate each status value into a Boolean meaning: `1` is true and `0` is false.

The beacon can activate only when all three parts of the rule are true:
1. Power is available.
2. At least one warning reason is present: a storm is detected OR a distress signal has arrived.
3. Maintenance mode is NOT active.

The parentheses are important. The storm and distress conditions form one combined question: is there at least one reason to warn ships? That result is then combined with the power and maintenance requirements.

In Java, use `&&` for AND, `||` for OR, and `!` for NOT. Convert each input flag into a Boolean by comparing it with `1`.

## 2. Algorithm

1. Read the four integer flags.
2. Convert each flag into a Boolean by checking whether it equals `1`.
3. Evaluate `powerAvailable && (stormDetected || distressSignal) && !maintenanceMode`.
4. If the expression is true, print `ACTIVATE`; otherwise, print `STANDBY`.

## 3. Java Solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean powerAvailable = scanner.nextInt() == 1;
        boolean stormDetected = scanner.nextInt() == 1;
        boolean distressSignal = scanner.nextInt() == 1;
        boolean maintenanceMode = scanner.nextInt() == 1;

        boolean shouldActivate = powerAvailable
                && (stormDetected || distressSignal)
                && !maintenanceMode;

        if (shouldActivate) {
            System.out.println("ACTIVATE");
        } else {
            System.out.println("STANDBY");
        }

        scanner.close();
    }
}
```

## 4. Complexity Analysis

- **Time Complexity:** O(1). The program reads a fixed number of input values and evaluates a fixed number of Boolean operations.
- **Auxiliary Space Complexity:** O(1). It stores a fixed number of Boolean variables, regardless of input magnitude.

## 5. Why This Solution Is Suitable

The solution uses named Boolean variables so that each part of the story has a clear representation in code. The expression follows the policy directly. This is preferable to compressing the entire decision into a difficult-to-read line, especially while learning Boolean reasoning.

## 6. Implementation Notes

- `scanner.nextInt() == 1` converts a binary input flag into a Java Boolean.
- `&&` represents logical AND.
- `||` represents logical OR.
- `!` represents logical NOT.
- Parentheses make the intended grouping explicit.
