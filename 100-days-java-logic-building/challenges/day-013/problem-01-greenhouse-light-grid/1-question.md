# The Greenhouse Light Grid

**Problem ID:** `JAVA100-D013-P01`  
**Day:** 13 of 100  
**Topic:** Nested Loops  
**Difficulty:** Beginner  
**Language:** Java

## The story

A research greenhouse uses a rectangular light grid to monitor the plants on its growing racks. Each rack has a fixed number of rows and columns. During a nightly inspection, the controller prints a star (`*`) for every sensor position so that technicians can verify the grid dimensions.

The controller must display the grid row by row. Every row contains the same number of sensor positions, and every position is represented by exactly one star.

Your task is to generate this rectangular inspection pattern.

## Problem statement

Given two positive integers `R` and `C`, print a rectangle containing exactly `R` rows and `C` columns of stars.

Each row must contain exactly `C` stars separated by a single space.

## Input format

A single line containing two space-separated integers:

```text
R C
```

- `R` is the number of rows.
- `C` is the number of columns.

## Output format

Print exactly `R` lines. Each line must contain exactly `C` stars (`*`), separated by one space.

Do not print labels, prompts, extra blank lines, or explanatory text.

## Constraints

- `1 <= R <= 100`
- `1 <= C <= 100`

## Examples

### Example 1 — Rectangular grid

**Input**
```text
3 4
```

**Output**
```text
* * * *
* * * *
* * * *
```

**Explanation:** There are three rows. Every row contains four stars, so the output is a 3-by-4 rectangle.

### Example 2 — Wide grid

**Input**
```text
2 5
```

**Output**
```text
* * * * *
* * * * *
```

**Explanation:** The grid has two rows and five columns.

### Example 3 — Single cell

**Input**
```text
1 1
```

**Output**
```text
*
```

**Explanation:** A single row and a single column produce exactly one star.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int rows = scanner.nextInt();
        int columns = scanner.nextInt();

        // Write your nested loop logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- Rows are counted vertically; columns are counted horizontally.
- Every row has the same number of columns.
- There is one space between adjacent stars, with no leading or trailing spaces.
- The required approach is to use nested loops: an outer loop for rows and an inner loop for columns.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

After solving this problem, you should be able to:

1. Explain why one loop controls rows and another controls columns.
2. Trace nested loops using both an outer-loop and inner-loop variable.
3. Understand that the inner loop completes all its iterations for each outer-loop iteration.
4. Print a row incrementally and move to the next line at the correct time.
5. Calculate the total number of inner-loop executions.

</details>
