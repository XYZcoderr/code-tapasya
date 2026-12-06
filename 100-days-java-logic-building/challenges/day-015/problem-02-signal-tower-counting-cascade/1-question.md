# The Signal Tower's Counting Cascade

**Problem ID:** `JAVA100-D015-P02`  
**Day:** 15 of 100  
**Topic:** Numerical Patterns  
**Difficulty:** Beginner  
**Language:** Java

## The story

A coastal signal tower is testing a new sequence display. The display is made of rows of numbered signal markers.

The first row contains the first number in the sequence. The second row contains the next two numbers. The third row contains the next three numbers. Each new row contains one more number than the previous row.

The count never restarts at the beginning of a row. It continues from the number printed immediately before it.

For example, a four-row display begins like this:

```text
1
2 3
4 5 6
7 8 9 10
```

The tower's controller must generate this counting cascade for any supported number of rows.

## Problem Statement

Given an integer `N`, print a consecutive-number triangle containing exactly `N` rows.

- The first number printed is `1`.
- Row `1` contains one number.
- Row `2` contains two numbers.
- In general, row `r` contains exactly `r` numbers.
- Numbers increase by exactly `1` from left to right and continue increasing across row boundaries.
- Separate adjacent numbers with exactly one space.
- Do not print a trailing space at the end of a row.

## Input Format

A single integer `N`, representing the number of rows.

## Output Format

Print exactly `N` lines containing the consecutive-number triangle.

## Constraints

- `1 <= N <= 100`

The largest value printed is the total number of positions in the triangle, which is `N * (N + 1) / 2`. Under the given constraint, this value safely fits in a Java `int`.

## Example 1

**Input**
```text
4
```

**Output**
```text
1
2 3
4 5 6
7 8 9 10
```

**Explanation**

The rows contain one, two, three, and four values respectively.

The count continues across rows:

- Row 1 prints `1`.
- Row 2 prints `2` and `3`.
- Row 3 prints `4`, `5`, and `6`.
- Row 4 prints `7`, `8`, `9`, and `10`.

The first number of a row is always one greater than the final number of the previous row.

## Example 2

**Input**
```text
1
```

**Output**
```text
1
```

**Explanation**

Only one position exists, so the display contains only the first number.

## Example 3

**Input**
```text
5
```

**Output**
```text
1
2 3
4 5 6
7 8 9 10
11 12 13 14 15
```

**Explanation**

The fifth row contains five numbers. Counting continues from `10`, the last value of row 4, so row 5 begins with `11`.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        // Write your nested loop and running counter logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- The sequence starts at `1`.
- The count does not reset to `1` at the beginning of a new row.
- Row `r` contains exactly `r` numbers.
- Every number is one greater than the number printed immediately before it.
- Separate values with one space and do not add a trailing space.
- Print no labels, commas, brackets, or extra blank lines.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem introduces a **running value** whose state must survive the transition from one row to the next.

The outer loop determines how many values belong in the current row. The inner loop prints those values. A separate counter stores the next number to print and is incremented after each value.

</details>
