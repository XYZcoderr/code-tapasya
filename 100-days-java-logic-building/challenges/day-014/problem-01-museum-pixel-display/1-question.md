# The Museum's Pixel Display

**Problem ID:** `JAVA100-D014-P01`  
**Day:** 14 of 100  
**Topic:** Row-Column Relationships  
**Difficulty:** Beginner  
**Language:** Java

## The story

The City Museum is preparing an interactive exhibit about the earliest days of digital art. One display recreates a square pixel panel using a text-based preview.

The panel has the same number of rows and columns. Every pixel in the panel is switched on, so every position must be represented by an asterisk (`*`).

The exhibit software receives the side length of the panel and prints its layout.

Your task is to write the program that generates this solid square.

## Problem Statement

Given an integer `N`, print a square pattern containing exactly `N` rows and `N` columns.

Every position in the square must contain one asterisk (`*`). Do not print spaces between asterisks.

## Input Format

A single integer `N`, representing both the number of rows and the number of columns.

## Output Format

Print exactly `N` lines. Each line must contain exactly `N` asterisks.

Do not print spaces between asterisks.

## Constraints

- `1 <= N <= 100`

## Example 1

**Input**
```text
4
```

**Output**
```text
****
****
****
****
```

**Explanation**

The side length is `4`, so the display contains four rows and four columns. Every cell is switched on. Therefore, each row contains four asterisks, and there are four such rows.

## Example 2

**Input**
```text
1
```

**Output**
```text
*
```

**Explanation**

A square with side length one contains exactly one cell. That cell is printed as one asterisk.

## Example 3

**Input**
```text
3
```

**Output**
```text
***
***
***
```

**Explanation**

There are three rows. Each row contains three asterisks, giving a three-by-three solid square.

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

- The output must contain exactly `N` rows.
- Every row must contain exactly `N` asterisks.
- There must be no spaces between asterisks.
- Print only the pattern. Do not print labels such as `Pattern:` or `Row 1:`.
- A newline must separate consecutive rows.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem introduces the relationship between two nested loops and a rectangular grid:

- The outer loop chooses the current row.
- The inner loop visits every column in that row.
- Because every row has the same number of columns, the inner loop always runs exactly `N` times.

The key idea is to think in terms of positions in a grid, not in terms of a memorized printing trick.

</details>
