# The Snowflake's Diamond Trail

**Problem ID:** `JAVA100-D016-P02`  
**Day:** 16 of 100  
**Topic:** Symmetry  
**Difficulty:** Beginner  
**Language:** Java

## The story

A winter festival is designing a light trail inspired by the six-sided symmetry of snowflakes. The festival display uses a simple diamond made from illuminated markers.

The diamond grows wider until it reaches its middle row. After that, it becomes narrower in exactly the same way.

The top half begins with one marker. Each next row adds two markers and shifts one position to the left. The widest row appears once in the middle. The bottom half then mirrors the top half in reverse, without printing the middle row again.

Your task is to generate the complete diamond.

## Problem Statement

Given an integer `N`, print a symmetric diamond containing exactly `2 * N - 1` rows.

- The upper half, including the middle row, contains `N` rows.
- The lower half contains `N - 1` rows.
- The top row contains one asterisk.
- Each row moving toward the middle contains two more asterisks than the previous row.
- The middle row contains `2 * N - 1` asterisks.
- After the middle row, the number of asterisks decreases by two per row.
- Leading spaces align the diamond around its vertical center.
- Do not print trailing spaces.

For a row at distance `d` from the top or bottom edge, the number of leading spaces is `N - d - 1` and the number of asterisks is `2 * d + 1`, where `d` ranges from `0` through `N - 1` in the upper half.

## Input Format

A single integer `N`, representing the number of rows in the upper half, including the middle row.

## Output Format

Print exactly `2 * N - 1` lines forming the diamond.

Use asterisks for the visible shape and spaces only for leading alignment.

## Constraints

- `1 <= N <= 100`

## Example 1

**Input**
```text
4
```

**Output**
```text
   *
  ***
 *****
*******
 *****
  ***
   *
```

**Explanation**

The diamond has `2 * 4 - 1 = 7` rows.

- The upper half contains four rows, growing from one to seven asterisks.
- The middle row contains seven asterisks.
- The lower half contains three rows, shrinking from five to one asterisk.

The middle row is printed only once.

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

When `N = 1`, the upper half contains only the middle row. There is no lower half, so the diamond consists of one asterisk.

## Example 3

**Input**
```text
5
```

**Output**
```text
    *
   ***
  *****
 *******
*********
 *******
  *****
   ***
    *
```

**Explanation**

The widest row contains nine asterisks. The lower half mirrors the upper rows above the middle, in reverse order.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        // Write your expanding and contracting nested loop logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- `N` counts the upper half including the middle row, not the total number of output rows.
- The total number of output rows is `2 * N - 1`.
- The middle row must appear exactly once.
- Every row must be centered using leading spaces.
- Do not print trailing spaces.
- Do not print labels or extra blank lines.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem teaches how to construct a symmetric pattern from two phases:

1. An expanding phase that builds the upper half, including the middle row.
2. A contracting phase that mirrors the upper half without repeating the middle row.

The key is to reuse the same row-based formulas in reverse order.

</details>
