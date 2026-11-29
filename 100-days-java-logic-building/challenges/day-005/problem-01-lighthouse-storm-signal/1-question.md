# The Lighthouse's Storm-Signal Console

**Problem ID:** `JAVA100-D005-P01`  
**Difficulty:** Beginner  
**Day:** 5 of 100 Days of Java — Logic Building Challenge  
**Topic:** Boolean Reasoning  
**Language:** Java

## Story

At the edge of the Northern Sea stands the last lighthouse before a chain of dangerous reefs. During ordinary weather, passing ships can navigate using the coastal markers. When a storm approaches or a ship sends a distress signal, the lighthouse must activate its powerful warning beacon.

But the beacon is old. It must never be activated when its power supply is unavailable, and it must remain switched off while engineers have placed the console in maintenance mode.

The lighthouse keeper has four status readings:
- whether the power supply is available,
- whether a storm has been detected,
- whether a ship has sent a distress signal,
- whether maintenance mode is active.

The console should activate the beacon only when power is available, at least one reason to issue a warning exists, and maintenance mode is not active.

You are helping the keeper implement this decision rule.

## Your Task

Determine whether the lighthouse warning beacon should be activated using the four status readings.

Write a Java program that reads the status values and applies the exact decision rule described in the story.

## Input Format

A single line containing four space-separated integers `powerAvailable`, `stormDetected`, `distressSignal`, and `maintenanceMode`. Each value is either `0` or `1`.

## Output Format

Print exactly one word:
- `ACTIVATE` if the beacon should be activated.
- `STANDBY` otherwise.

## Constraints

- `powerAvailable`, `stormDetected`, `distressSignal`, and `maintenanceMode` are each either `0` or `1`.
- `1` means the condition is true.
- `0` means the condition is false.
- All four values are provided in the stated order.

## Examples

### Example 1

**Input**
```text
1 1 0 0
```

**Output**
```text
ACTIVATE
```

**Explanation:** Power is available, a storm has been detected, and maintenance mode is off. The beacon must activate.

### Example 2

**Input**
```text
1 0 1 0
```

**Output**
```text
ACTIVATE
```

**Explanation:** There is no detected storm, but a ship has sent a distress signal. At least one warning reason exists, power is available, and maintenance mode is off.

### Example 3

**Input**
```text
1 0 0 0
```

**Output**
```text
STANDBY
```

**Explanation:** There is power, but neither a storm nor a distress signal exists. There is no reason to activate the warning beacon.

### Example 4

**Input**
```text
1 1 1 1
```

**Output**
```text
STANDBY
```

**Explanation:** A warning condition exists, but maintenance mode is active. The beacon must remain off.

### Example 5

**Input**
```text
0 1 1 0
```

**Output**
```text
STANDBY
```

**Explanation:** Warning conditions exist, but power is unavailable. The beacon cannot activate.

## Decision Rule

The intended Boolean expression is:

```text
powerAvailable AND (stormDetected OR distressSignal) AND NOT maintenanceMode
```

This expression is provided as a precise statement of the policy. Your task is to implement it correctly in Java.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean powerAvailable = scanner.nextInt() == 1;
        boolean stormDetected = scanner.nextInt() == 1;
        boolean distressSignal = scanner.nextInt() == 1;
        boolean maintenanceMode = scanner.nextInt() == 1;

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
