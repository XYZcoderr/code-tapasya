# Solution — The Orion Relief Network's Emergency Dispatch

## Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int emergencyLevel = scanner.nextInt();
        int depotAvailable = scanner.nextInt();
        int floodRisk = scanner.nextInt();
        int priorityPass = scanner.nextInt();

        if (emergencyLevel < 1 || emergencyLevel > 5) {
            System.out.println("INVALID_REQUEST");
        } else if (depotAvailable == 0) {
            System.out.println("DEPOT_UNAVAILABLE");
        } else if (emergencyLevel == 5) {
            System.out.println("CRITICAL_RESPONSE");
        } else if (floodRisk == 1) {
            System.out.println("FLOOD_RESPONSE");
        } else if (emergencyLevel >= 3 && priorityPass == 1) {
            System.out.println("PRIORITY_RESPONSE");
        } else {
            System.out.println("STANDARD_RESPONSE");
        }

        scanner.close();
    }
}
```

## Why this structure is correct

The outer `if-else if-else` chain preserves the policy's exact priority:

1. Validate the emergency level.
2. Check depot availability.
3. Handle critical emergencies.
4. Handle flood-risk districts.
5. Check the combined priority condition.
6. Use standard routing if no earlier rule applies.

The priority rule uses `&&` because both conditions must be true. Using `||` would incorrectly allow a priority response when only one of the two requirements is satisfied.

## Correctness argument

For every input:

- If `E < 1` or `E > 5`, the first branch prints `INVALID_REQUEST`.
- Otherwise, if `D == 0`, the second branch prints `DEPOT_UNAVAILABLE`.
- Otherwise, if `E == 5`, the third branch prints `CRITICAL_RESPONSE`.
- Otherwise, if `F == 1`, the fourth branch prints `FLOOD_RESPONSE`.
- Otherwise, if `E >= 3` and `P == 1`, the fifth branch prints `PRIORITY_RESPONSE`.
- Otherwise, the final `else` prints `STANDARD_RESPONSE`.

These cases follow the specified order. The `else-if` chain selects at most one branch, and the final `else` covers all remaining valid combinations. Thus every input receives exactly one output, matching the policy.

## Complexity analysis

- **Time complexity:** `O(1)`. A fixed number of comparisons and Boolean operations are performed.
- **Auxiliary space complexity:** `O(1)`. Only four input variables are stored.

## Common implementation traps

- Writing `emergencyLevel < 1 && emergencyLevel > 5` for invalid input. A number cannot be both below `1` and above `5`; use `||`.
- Using `||` in the priority rule. Both eligibility conditions must hold, so use `&&`.
- Checking flood risk before critical emergency. That changes the specified priority.
- Checking priority before flood risk. That also changes the specified priority.
- Treating `E == 5` as an ordinary priority request. Critical routing has its own earlier rule.
