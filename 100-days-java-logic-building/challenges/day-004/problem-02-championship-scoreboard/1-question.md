# The Championship Scoreboard

**Problem ID:** `JAVA100-D004-P02`  
**Difficulty:** Beginner  
**Topic:** Comparison Logic  
**Language:** Java

## Story

The Grand Logic Championship has reached its final round. Three finalists—Asha, Ben, and Chen—have each received a final integer score.

The scoreboard must identify the highest score and count how many finalists achieved that exact score. The championship rules allow a shared first place: if two or three finalists have the same highest score, all of them are counted as champions.

You are given the three scores. Determine the highest score and the number of finalists who achieved it. Do not assume that scores are distinct.

## Your Task

Write a Java program that solves the problem described above.

## Input Format

A single line containing three space-separated integers `scoreA`, `scoreB`, and `scoreC`, representing the final scores of Asha, Ben, and Chen respectively.

## Output Format

Print two lines:
- The first line must contain the highest score.
- The second line must contain the number of finalists who achieved that highest score (either `1`, `2`, or `3`).

## Constraints

- `-1,000,000,000 <= scoreA <= 1,000,000,000`
- `-1,000,000,000 <= scoreB <= 1,000,000,000`
- `-1,000,000,000 <= scoreC <= 1,000,000,000`

The values are guaranteed to be valid integers.

## Examples

### Example 1

**Input**
```text
92 85 78
```

**Output**
```text
92
1
```

**Explanation:** The highest score is 92, and only Asha achieved it.

### Example 2

**Input**
```text
76 91 91
```

**Output**
```text
91
2
```

**Explanation:** Ben and Chen share the highest score of 91.

### Example 3

**Input**
```text
88 88 88
```

**Output**
```text
88
3
```

**Explanation:** All three finalists share the highest score.

### Example 4

**Input**
```text
-5 -2 -9
```

**Output**
```text
-2
1
```

**Explanation:** Negative scores still use normal integer ordering, so -2 is the highest score.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int scoreA = scanner.nextInt();
        int scoreB = scanner.nextInt();
        int scoreC = scanner.nextInt();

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
