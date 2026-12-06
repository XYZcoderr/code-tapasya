# The Observatory's Number Ladder

**Problem ID:** `JAVA100-D015-P01`  
**Day:** 15 of 100  
**Topic:** Numerical Patterns  
**Difficulty:** Beginner  
**Language:** Java

## The story

The Horizon Observatory is preparing a display for a public astronomy night. The display introduces visitors to the idea of counting observations in layers.

The first layer is labelled `1`, the second layer is labelled `2`, the third layer is labelled `3`, and so on. Each layer contains as many identical labels as its layer number.

The display is triangular: every new row contains one more entry than the row above it.

The observatory's display controller accepts the number of rows and prints the complete number ladder.

## Problem Statement

Given an integer `N`, print a number triangle containing exactly `N` rows.

For every row `i`, print the integer `i` exactly `i` times, separated by a single space.

Rows are numbered starting from `1`.

## Input Format

A single integer `N`, representing the number of rows.

## Output Format

Print exactly `N` lines.

- Row `1` contains the number `1` once.
- Row `2` contains the number `2` twice.
- Row `3` contains the number `3` three times.
- In general, row `i` contains the number `i`, repeated `i` times.
- Separate adjacent numbers on the same line with exactly one space.
- Do not print a trailing space at the end of a line.

## Constraints

- `1 <= N <= 9`

The upper bound keeps every row visually compact and ensures the intended beginner exercise focuses on loop reasoning rather than wide numeric formatting.

## Example 1

**Input**
```text
4
```

**Output**
```text
1
2 2
3 3 3
4 4 4 4
```

**Explanation**

There are four rows.

- Row 1 contains one copy of `1`.
- Row 2 contains two copies of `2`.
- Row 3 contains three copies of `3`.
- Row 4 contains four copies of `4`.

The row number determines both the value printed and the number of repetitions.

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

The display has only one row. Row 1 contains the number `1` exactly once.

## Example 3

**Input**
```text
5
```

**Output**
```text
1
2 2
3 3 3
4 4 4 4
5 5 5 5 5
```

**Explanation**

The fifth row contains five copies of the number `5`. The same rule is applied independently to every row.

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

- The first row is numbered `1`, not `0`.
- The row number is also the value printed in that row.
- The number of values in a row equals that row's number.
- Use one space between values.
- Do not print labels, commas, brackets, or extra blank lines.
- Do not print a trailing space after the final value in a row.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem teaches how a loop variable can control two different decisions at once:

1. Which number should be printed?
2. How many times should that number be printed?

The outer loop chooses the row. The inner loop repeats the current row number exactly as many times as the row number itself.

</details>
