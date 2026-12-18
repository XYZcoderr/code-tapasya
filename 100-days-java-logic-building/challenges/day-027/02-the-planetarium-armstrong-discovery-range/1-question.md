# The Planetarium's Armstrong Discovery Range

**Day 27 — Digit Properties**  
**Challenge Extension**

## The story

The Asterion Planetarium is preparing an interactive exhibit called Numbers That Rebuild Themselves. Visitors choose a lower and upper catalogue number, and the exhibit must list every number in that interval that can be reconstructed by raising each of its digits to the power of its own digit count and summing the results. The exhibit team does not want a hard-coded list of famous examples: it must evaluate every candidate according to the mathematical definition. The report must include both endpoints when they qualify, preserve ascending order, and clearly indicate when the interval contains no such number.

## Problem statement

An Armstrong number is a non-negative integer equal to the sum of each of its decimal digits raised to the power equal to the number of digits.

Given two integers L and R, find every Armstrong number in the inclusive range [L, R].

For each candidate number:
1. Determine its own number of decimal digits.
2. Raise every digit to that digit count.
3. Add those powers.
4. Include the candidate if the sum equals the candidate.

Print all matching numbers in ascending order, separated by single spaces. If no Armstrong number exists in the interval, print `NONE`.

## Input format

Two non-negative integers L and R, separated by a space.

## Output format

Print all Armstrong numbers in the inclusive range [L, R] in ascending order, separated by single spaces. If none exist, print exactly `NONE`.

## Constraints

0 ≤ L ≤ R ≤ 1,000,000

## Examples

### Example 1

**Input**
```text
0 20
```

**Output**
```text
0 1 2 3 4 5 6 7 8 9
```

**Explanation:** Every single-digit non-negative integer is Armstrong; no two-digit number from 10 through 20 qualifies.

### Example 2

**Input**
```text
100 500
```

**Output**
```text
153 370 371 407
```

**Explanation:** These are the Armstrong numbers in the interval.

### Example 3

**Input**
```text
10 99
```

**Output**
```text
NONE
```

**Explanation:** No two-digit Armstrong number exists in this interval.

### Example 4

**Input**
```text
150 153
```

**Output**
```text
153
```

**Explanation:** The upper endpoint qualifies and must be included.

### Example 5

**Input**
```text
154 369
```

**Output**
```text
NONE
```

**Explanation:** The interval begins immediately after 153 and ends before 370.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int left = scanner.nextInt();
        int right = scanner.nextInt();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- The input is a non-negative base-ten integer.
- The number of digits is counted from its ordinary decimal representation.
- Zero is treated as a one-digit number.
- The exponent is the digit count of the number being evaluated.
- The range in the challenge is inclusive at both endpoints.
- Output must match the required format exactly.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem tests whether you can encapsulate an Armstrong check in a helper method, scan an inclusive range `[left, right]`, and format space-separated results (or `NONE` when no Armstrong number exists in the range).

</details>
