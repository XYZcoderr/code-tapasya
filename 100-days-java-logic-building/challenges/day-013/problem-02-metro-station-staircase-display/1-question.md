# The Metro Station Staircase Display

**Problem ID:** `JAVA100-D013-P02`  
**Day:** 13 of 100  
**Topic:** Nested Loops  
**Difficulty:** Beginner  
**Language:** Java

## The story

A city metro station is installing a staircase-shaped sequence display above its platform entrance. The display is made of small illuminated blocks.

The first line contains one block. Each following line contains exactly one more block than the line before it. The display grows until it reaches the requested number of lines.

The installation team wants a program that can generate this shape for any permitted height.

## Problem statement

Given a positive integer `N`, print an increasing right-angled triangle of stars with exactly `N` rows.

- Row 1 contains 1 star.
- Row 2 contains 2 stars.
- Row 3 contains 3 stars.
- In general, row `i` contains exactly `i` stars.

Stars in the same row must be separated by one space.

## Input format

A single line containing one positive integer `N`.

## Output format

Print exactly `N` lines. Line `i` must contain exactly `i` stars separated by one space.

Do not print labels, prompts, extra blank lines, or explanatory text.

## Constraints

- `1 <= N <= 100`

## Examples

### Example 1 — Four-row staircase

**Input**
```text
4
```

**Output**
```text
*
* *
* * *
* * * *
```

**Explanation:** The first row has one star. Each new row adds one more star than the previous row.

### Example 2 — Two-row staircase

**Input**
```text
2
```

**Output**
```text
*
* *
```

**Explanation:** There are two rows. Their star counts are one and two.

### Example 3 — Single-row staircase

**Input**
```text
1
```

**Output**
```text
*
```

**Explanation:** The smallest valid triangle has one row and one star.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        // Write your nested loop logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- The triangle is left-aligned.
- Row numbering begins at `1`.
- Row `i` contains exactly `i` stars.
- There is one space between adjacent stars, with no leading or trailing spaces.
- The required approach is to use nested loops. The outer loop selects the row, and the inner loop prints as many stars as the current row number.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

After solving this problem, you should be able to:

1. Make the inner-loop bound depend on the outer-loop variable.
2. Explain how a triangular iteration differs from a rectangular iteration.
3. Calculate the total number of stars using a summation.
4. Trace how the inner-loop workload changes from row to row.
5. Recognize nested-loop patterns in which the inner loop does not always execute the same number of times.

</details>
