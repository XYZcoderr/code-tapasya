# The Twin Engines' Performance Trial

**Problem ID:** `JAVA100-D004-P01`  
**Difficulty:** Beginner  
**Topic:** Comparison Logic  
**Language:** Java

## Story

The Royal Engineering Academy is testing two experimental engines before approving one for the annual airship race.

During a controlled trial, both engines run under identical conditions. The academy records the speed of Engine A and Engine B. Your task is to compare the two readings and report which engine is faster, or whether both engines performed at exactly the same speed.

The readings are integers. They may be small, large, or equal. The comparison must be based only on the two recorded values.

## Your Task

Write a Java program that solves the problem described above.

## Input Format

A single line containing two space-separated integers `speedA` and `speedB`, representing the recorded speeds of Engine A and Engine B.

## Output Format

Print exactly one of the following:
- `ENGINE_A` if Engine A is faster.
- `ENGINE_B` if Engine B is faster.
- `TIE` if both engines have the same speed.

## Constraints

- `-1,000,000,000 <= speedA <= 1,000,000,000`
- `-1,000,000,000 <= speedB <= 1,000,000,000`

The values are guaranteed to be valid integers.

## Examples

### Example 1

**Input**
```text
18 12
```

**Output**
```text
ENGINE_A
```

**Explanation:** Engine A has the greater recorded speed.

### Example 2

**Input**
```text
7 15
```

**Output**
```text
ENGINE_B
```

**Explanation:** Engine B has the greater recorded speed.

### Example 3

**Input**
```text
9 9
```

**Output**
```text
TIE
```

**Explanation:** Both engines have the same recorded speed.

### Example 4

**Input**
```text
0 -1
```

**Output**
```text
ENGINE_A
```

**Explanation:** Zero is greater than negative one, so Engine A is faster.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int speedA = scanner.nextInt();
        int speedB = scanner.nextInt();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary>Optional clarifications</summary>

- Follow the exact output format, including capitalization and line breaks.
- Do not assume that the input values are distinct.
- Your program must work for negative values and boundary values allowed by the constraints.
- The examples illustrate the required behavior; your solution must handle every valid input.

</details>

<details>
<summary>Optional learning focus</summary>

This problem tests whether you can translate a comparison requirement into precise conditions, distinguish greater-than from equality, and account for every possible relationship between the supplied values.

</details>
