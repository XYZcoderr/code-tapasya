# The Greenhouse Window Frame

**Problem ID:** `JAVA100-D014-P02`  
**Day:** 14 of 100  
**Topic:** Row-Column Relationships  
**Difficulty:** Beginner  
**Language:** Java

## The story

A botanical research center is building a small greenhouse model for a public science exhibition. The model includes a square window frame made from illuminated markers.

The display is not supposed to fill the entire window with lights. Only the outer frame should be illuminated:

- The top edge is illuminated.
- The bottom edge is illuminated.
- The left edge is illuminated.
- The right edge is illuminated.
- Every position strictly inside those edges remains empty.

The display is represented using asterisks (`*`) for illuminated positions and spaces for empty positions.

Your task is to generate this hollow square frame.

## Problem Statement

Given an integer `N`, print a hollow square pattern with `N` rows and `N` columns.

Print an asterisk at a position if it belongs to the boundary of the square. Print a single space at every interior position.

The boundary consists of:

- The first row.
- The last row.
- The first column.
- The last column.

A position is an interior position only when it is not on any of these four boundaries.

## Input Format

A single integer `N`, representing both the number of rows and the number of columns.

## Output Format

Print exactly `N` lines, each containing exactly `N` characters.

- Use `*` for boundary positions.
- Use one space for interior positions.
- Do not add spaces before the first column or after the last column.

## Constraints

- `1 <= N <= 100`

## Example 1

**Input**
```text
5
```

**Output**
```text
*****
*   *
*   *
*   *
*****
```

**Explanation**

The square has five rows and five columns.

- Row 1 is entirely boundary, so all five positions contain `*`.
- Rows 2, 3, and 4 have boundary asterisks in columns 1 and 5. Their three interior positions are spaces.
- Row 5 is entirely boundary, so all five positions contain `*`.

## Example 2

**Input**
```text
4
```

**Output**
```text
****
*  *
*  *
****
```

**Explanation**

The first and last rows are completely filled. In each middle row, only the first and last columns are boundary positions. The two positions between them are interior spaces.

## Example 3

**Input**
```text
2
```

**Output**
```text
**
**
```

**Explanation**

In a two-by-two square, every position belongs to the boundary. There is no interior cell.

## Example 4

**Input**
```text
1
```

**Output**
```text
*
```

**Explanation**

The only position is simultaneously the first row, last row, first column, and last column. It is a boundary position, so it contains an asterisk.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        // Write your nested loop and boundary logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- Count rows and columns starting from `1`.
- A position is on the boundary if at least one of the four boundary conditions is true.
- Use a space for an interior position. Do not omit the position entirely.
- Every output row must have exactly `N` characters.
- Do not print labels or explanatory text.
- Trailing spaces are not required because the last column is always a boundary asterisk.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

The central skill is converting a visual description into a Boolean condition.

For a cell at `(row, column)`, print `*` when:

`row == 1 OR row == N OR column == 1 OR column == N`

Otherwise, print a space.

The traversal still visits every cell. Only the decision about what to print changes.

</details>
