# The Asteria Observatory's Signal Classification

**Problem ID:** `JAVA100-D008-P01`  
**Difficulty:** Beginner  
**Day:** 8 of 100 Days of Java — Logic Building Challenge  
**Topic:** Logical Classification  
**Language:** Java

## Story

The Asteria Observatory receives signals from research probes scattered across a distant star system. Each signal is assigned a whole-number strength reading by the receiver.

The observatory's scientists use three labels when reviewing a signal:
- A **weak** signal has a strength below 30.
- A **stable** signal has a strength from 30 through 70, including both limits.
- A **strong** signal has a strength above 70.

The receiver must classify every signal into exactly one of these categories. A signal must never receive two labels, and no valid strength should be left unclassified.

You are helping the observatory automate this first stage of signal analysis.

## Your Task

Read one signal-strength value and print the exact category assigned by the observatory's classification rules.

Write a Java program that reads the input value and prints the one category that applies.

## Input Format

A single integer `strength`, representing the received signal strength.

## Output Format

Print exactly one word:
- `WEAK` if `strength` is less than 30.
- `STABLE` if `strength` is at least 30 and at most 70.
- `STRONG` if `strength` is greater than 70.

## Constraints

- `0 <= strength <= 100`
- `strength` is a valid integer.

## Examples

### Example 1

**Input**
```text
12
```

**Output**
```text
WEAK
```

**Explanation:** 12 is below 30, so the signal is weak.

### Example 2

**Input**
```text
30
```

**Output**
```text
STABLE
```

**Explanation:** 30 is exactly the lower boundary of the stable range, and that boundary is included.

### Example 3

**Input**
```text
55
```

**Output**
```text
STABLE
```

**Explanation:** 55 lies between 30 and 70, inclusive.

### Example 4

**Input**
```text
70
```

**Output**
```text
STABLE
```

**Explanation:** 70 is exactly the upper boundary of the stable range, and that boundary is included.

### Example 5

**Input**
```text
91
```

**Output**
```text
STRONG
```

**Explanation:** 91 is greater than 70, so the signal is strong.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int strength = scanner.nextInt();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- Category boundaries are part of the rules. Pay special attention to values exactly at each threshold.
- Every valid input belongs to exactly one category.
- The categories do not overlap.
- Print only the required category label, with exact spelling and capitalization.
- Your program must work for every valid input, not only the examples.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem tests whether you can partition a domain into exhaustive, mutually exclusive categories and implement that classification using an ordered conditional structure.

</details>
