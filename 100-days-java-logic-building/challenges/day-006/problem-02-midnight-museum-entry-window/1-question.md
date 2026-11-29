# The Midnight Museum's Entry Window

**Problem ID:** `JAVA100-D006-P02`  
**Difficulty:** Beginner  
**Day:** 6 of 100 Days of Java — Logic Building Challenge  
**Topic:** Boundary Conditions  
**Language:** Java

## Story

Once every year, the Midnight Museum opens its underground observatory for a private celestial exhibition. Visitors are assigned a numbered entry minute so that the narrow staircase never becomes crowded.

The museum's entry controller uses a minute number from the beginning of the day:
- `0` represents 00:00 (midnight).
- `60` represents 01:00.
- `720` represents 12:00 (noon).
- `1439` represents 23:59.

For a particular exhibition, the doors open at a specified minute and close at another specified minute. The opening minute is accepted, but the closing minute is not: a visitor assigned exactly the closing minute must wait for the next session.

The exhibition schedule for this problem never crosses midnight, and the closing minute is always greater than the opening minute.

Given a visitor's assigned minute and the exhibition's opening and closing minutes, decide whether the visitor may enter this session.

## Your Task

Determine whether the visitor's assigned minute belongs to the half-open entry interval: opening minute included, closing minute excluded.

Write a Java program that reads the three values and applies the exact boundary rule described above.

## Input Format

A single line containing three integers `entryMinute`, `openingMinute`, and `closingMinute`, representing the visitor's assigned minute, the exhibition opening minute, and the exhibition closing minute.

## Output Format

Print exactly one word:
- `ADMIT` if `entryMinute` is greater than or equal to `openingMinute` and strictly less than `closingMinute`.
- `WAIT` otherwise.

## Constraints

- `0 <= entryMinute <= 1439`
- `0 <= openingMinute <= 1439`
- `1 <= closingMinute <= 1439`
- `openingMinute < closingMinute`
- The exhibition interval does not cross midnight.
- All inputs are valid integers.

## Examples

### Example 1

**Input**
```text
540 540 600
```

**Output**
```text
ADMIT
```

**Explanation:** The visitor's minute equals the opening minute. The opening boundary is included.

### Example 2

**Input**
```text
599 540 600
```

**Output**
```text
ADMIT
```

**Explanation:** 599 is after opening and before closing, so the visitor may enter.

### Example 3

**Input**
```text
600 540 600
```

**Output**
```text
WAIT
```

**Explanation:** The visitor's minute equals the closing minute. The closing boundary is excluded.

### Example 4

**Input**
```text
539 540 600
```

**Output**
```text
WAIT
```

**Explanation:** The visitor arrives one minute before the opening boundary.

### Example 5

**Input**
```text
720 600 780
```

**Output**
```text
ADMIT
```

**Explanation:** 720 is inside the interval from 600 inclusive to 780 exclusive.

## Formal Rule

The required condition is:

```text
entryMinute >= openingMinute AND entryMinute < closingMinute
```

Use the exact inclusive or exclusive comparisons specified. Do not replace them with different comparison operators.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int entryMinute = scanner.nextInt();
        int openingMinute = scanner.nextInt();
        int closingMinute = scanner.nextInt();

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
