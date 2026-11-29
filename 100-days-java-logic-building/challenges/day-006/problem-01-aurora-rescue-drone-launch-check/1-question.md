# The Aurora Rescue Drone's Launch Check

**Problem ID:** `JAVA100-D006-P01`  
**Difficulty:** Beginner  
**Day:** 6 of 100 Days of Java — Logic Building Challenge  
**Topic:** Boundary Conditions  
**Language:** Java

## Story

A research station sits beyond the Arctic Circle. During the long polar night, rescue teams rely on an autonomous drone called Aurora to carry emergency medicine across the ice.

The drone's battery system has a strict launch window. If the battery charge is too low, the drone may lose power before reaching the rescue site. If the charge is too high for the current calibration profile, the launch controller refuses take-off until the battery is checked again.

The engineering team has approved a safe charge interval. A charge exactly at either approved limit is safe: the lower limit and upper limit are both included.

The launch controller receives the measured battery percentage and the two approved limits. Determine whether Aurora is cleared for launch.

## Your Task

Determine whether the measured battery charge lies inside the approved safe interval, including both endpoints.

Write a Java program that reads the three values and applies the exact boundary rule described above.

## Input Format

A single line containing three integers `charge`, `minimumSafe`, and `maximumSafe`, representing the measured battery percentage and the inclusive lower and upper limits of the approved interval.

## Output Format

Print exactly one word:
- `LAUNCH` if `charge` is greater than or equal to `minimumSafe` and less than or equal to `maximumSafe`.
- `HOLD` otherwise.

## Constraints

- `0 <= charge <= 100`
- `0 <= minimumSafe <= 100`
- `0 <= maximumSafe <= 100`
- `minimumSafe <= maximumSafe`
- All inputs are valid integers.

## Examples

### Example 1

**Input**
```text
35 30 80
```

**Output**
```text
LAUNCH
```

**Explanation:** 35 is greater than 30 and less than 80, so it is inside the approved interval.

### Example 2

**Input**
```text
30 30 80
```

**Output**
```text
LAUNCH
```

**Explanation:** The charge equals the lower limit. The lower endpoint is included.

### Example 3

**Input**
```text
80 30 80
```

**Output**
```text
LAUNCH
```

**Explanation:** The charge equals the upper limit. The upper endpoint is included.

### Example 4

**Input**
```text
29 30 80
```

**Output**
```text
HOLD
```

**Explanation:** 29 is below the lower limit, so the drone must not launch.

### Example 5

**Input**
```text
81 30 80
```

**Output**
```text
HOLD
```

**Explanation:** 81 is above the upper limit, so the drone must not launch.

## Formal Rule

The required condition is:

```text
charge >= minimumSafe AND charge <= maximumSafe
```

Use the exact inclusive or exclusive comparisons specified. Do not replace them with different comparison operators.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int charge = scanner.nextInt();
        int minimumSafe = scanner.nextInt();
        int maximumSafe = scanner.nextInt();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- The input values are guaranteed to satisfy the stated constraints.
- The problem is about the interval boundaries, not about validating malformed input.
- Equality at a boundary must be handled exactly as described in the story.
- Your program must work for every valid input, not only the examples.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem tests whether you can reason precisely about interval membership, distinguish inclusive and exclusive endpoints, and translate phrases such as “including the limit” or “up to but not including” into the correct relational operators.

</details>
