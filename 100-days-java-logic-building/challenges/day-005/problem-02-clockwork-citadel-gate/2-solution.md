# Solution — The Clockwork Citadel's Three-Gate Protocol

## 1. Approach

There are two authorization routes, and either complete route is sufficient:
- Standard route: valid keycard AND successful biometric scan.
- Emergency route: valid emergency code AND supervisor override.

Combine these two routes with OR because either route may authorize entry.

Then apply the lockdown restriction. The gate may unlock only when lockdown is inactive AND the combined authorization result is true.

The complete expression is:

`!lockdownActive && ((keycardValid && biometricPassed) || (emergencyCodeValid && supervisorOverride))`

The parentheses preserve the two authorization pairs. They make the intended policy explicit and prevent a learner from accidentally treating one credential in a route as sufficient by itself.

## 2. Algorithm

1. Read all five integer flags and convert each to a Boolean by checking whether it equals `1`.
2. Evaluate the standard route using `keycardValid && biometricPassed`.
3. Evaluate the emergency route using `emergencyCodeValid && supervisorOverride`.
4. Combine the routes using OR.
5. Check that lockdown is inactive using `!lockdownActive`.
6. Unlock only when lockdown is inactive and at least one complete authorization route succeeds.
7. Print `UNLOCK` or `REMAIN_LOCKED`.

## 3. Java Solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean keycardValid = scanner.nextInt() == 1;
        boolean biometricPassed = scanner.nextInt() == 1;
        boolean emergencyCodeValid = scanner.nextInt() == 1;
        boolean supervisorOverride = scanner.nextInt() == 1;
        boolean lockdownActive = scanner.nextInt() == 1;

        boolean standardAuthorization = keycardValid && biometricPassed;
        boolean emergencyAuthorization = emergencyCodeValid && supervisorOverride;

        boolean shouldUnlock = !lockdownActive
                && (standardAuthorization || emergencyAuthorization);

        if (shouldUnlock) {
            System.out.println("UNLOCK");
        } else {
            System.out.println("REMAIN_LOCKED");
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
