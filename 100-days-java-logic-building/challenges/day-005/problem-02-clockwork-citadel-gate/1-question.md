# The Clockwork Citadel's Three-Gate Protocol

**Problem ID:** `JAVA100-D005-P02`  
**Difficulty:** Beginner  
**Day:** 5 of 100 Days of Java — Logic Building Challenge  
**Topic:** Boolean Reasoning  
**Language:** Java

## Story

Deep beneath the Clockwork Citadel lies the Archive of Tides, a vault containing the navigation charts that can guide an entire fleet home. Its entrance is protected by an intelligent gate designed after an attempted theft many years ago.

The gate recognizes two legitimate ways to prove authorization:

- **Standard entry:** the visitor must present a valid keycard AND pass the biometric scan.
- **Emergency entry:** a valid emergency code AND a supervisor's override must both be provided.

However, the citadel has one absolute safety rule: during a security lockdown, nobody may enter through this gate, regardless of which authorization method they present.

The gate receives five binary status readings. Your task is to decide whether it should unlock.

Be careful: satisfying one complete authorization route is enough, but the lockdown restriction always applies.

## Your Task

Evaluate the authorization and lockdown rules and decide whether the Archive of Tides gate should unlock.

Write a Java program that reads the status values and applies the exact decision rule described in the story.

## Input Format

A single line containing five space-separated integers `keycardValid`, `biometricPassed`, `emergencyCodeValid`, `supervisorOverride`, and `lockdownActive`. Each value is either `0` or `1`.

## Output Format

Print exactly one word:
- `UNLOCK` if one of the authorization routes is satisfied and lockdown is inactive.
- `REMAIN_LOCKED` otherwise.

## Constraints

- All five input values are either `0` or `1`.
- `1` means the corresponding condition is true.
- `0` means the corresponding condition is false.
- The values are provided in the exact order specified in the input format.

## Examples

### Example 1

**Input**
```text
1 1 0 0 0
```

**Output**
```text
UNLOCK
```

**Explanation:** The standard route succeeds because the keycard is valid and the biometric scan passes. Lockdown is inactive.

### Example 2

**Input**
```text
0 0 1 1 0
```

**Output**
```text
UNLOCK
```

**Explanation:** The standard route fails, but the emergency code and supervisor override are both valid. Lockdown is inactive.

### Example 3

**Input**
```text
1 0 1 1 0
```

**Output**
```text
UNLOCK
```

**Explanation:** The standard route is incomplete, but the emergency route succeeds. Only one complete route is required.

### Example 4

**Input**
```text
1 1 0 0 1
```

**Output**
```text
REMAIN_LOCKED
```

**Explanation:** The standard authorization succeeds, but lockdown is active. Lockdown overrides every authorization route.

### Example 5

**Input**
```text
1 0 1 0 0
```

**Output**
```text
REMAIN_LOCKED
```

**Explanation:** Neither route is complete: the biometric scan failed, and the supervisor override is absent.

## Decision Rule

The intended Boolean expression is:

```text
!lockdownActive AND ((keycardValid AND biometricPassed) OR (emergencyCodeValid AND supervisorOverride))
```

This expression is provided as a precise statement of the policy. Your task is to implement it correctly in Java.

## Starter Code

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

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- Input flags use `1` for true and `0` for false.
- Follow the input order exactly.
- Follow the output spelling and capitalization exactly.
- Do not infer that one true condition is sufficient unless the rule explicitly says so.
- Parentheses are meaningful: they group related conditions into one decision.
- Your solution must work for every valid combination of input flags, not only the examples.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem tests whether you can translate a real-world policy into Boolean conditions, combine conditions using AND and OR, negate a condition using NOT, and preserve the intended grouping of the rules.

</details>
