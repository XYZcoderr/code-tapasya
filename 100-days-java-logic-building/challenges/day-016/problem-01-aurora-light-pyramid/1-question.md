# The Aurora Light Pyramid

**Problem ID:** `JAVA100-D016-P01`  
**Day:** 16 of 100  
**Topic:** Symmetry  
**Difficulty:** Beginner  
**Language:** Java

## The story

The Northern Sky Science Center is preparing an interactive exhibit about the Aurora Borealis. Its floor display contains a triangular arrangement of lights that grows wider with every row.

To make the display look balanced, every row is centered beneath the row above it. The first row contains one light, the next contains three, the next contains five, and the pattern continues with two additional lights in every new row.

The display controller represents an illuminated position with an asterisk (`*`) and an unlit leading position with a space.

Your task is to generate the centered light pyramid.

## Problem Statement

Given an integer `N`, print a centered pyramid containing exactly `N` rows.

For each row `r`, where rows are numbered from `1` through `N`:

- Print `N - r` leading spaces.
- Print `2 * r - 1` asterisks.
- Do not print trailing spaces after the final asterisk.

The number of asterisks increases by two from one row to the next.

## Input Format

A single integer `N`, representing the number of rows in the pyramid.

## Output Format

Print exactly `N` lines.

Each row must contain the required leading spaces followed by the required asterisks. Do not print labels or extra blank lines.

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
```

**Explanation**

There are four rows.

| Row | Leading spaces | Asterisks |
|---:|---:|---:|
| 1 | 3 | 1 |
| 2 | 2 | 3 |
| 3 | 1 | 5 |
| 4 | 0 | 7 |

Every row moves one position to the left relative to the previous row because the number of leading spaces decreases by one. At the same time, the number of asterisks increases by two. This keeps the pyramid centered.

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

A one-row pyramid contains one asterisk and no leading spaces.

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
```

**Explanation**

The fifth row contains `2 * 5 - 1 = 9` asterisks and no leading spaces.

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

- Rows are numbered starting from `1`.
- Row `r` contains exactly `N - r` leading spaces.
- Row `r` contains exactly `2 * r - 1` asterisks.
- A leading space is part of the required alignment.
- Do not add trailing spaces after the asterisks.
- The output must contain exactly `N` rows.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem teaches how symmetry can be expressed using two row-dependent quantities:

1. Leading spaces decrease as the row number increases.
2. The number of asterisks increases by two as the row number increases.

The outer loop selects the row. Two inner loops generate the leading spaces and the asterisks.

</details>
