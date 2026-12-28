# Greenhouse Grid: The Four-Digit Calibration Code

## Story

A network of climate sensors controls a large botanical greenhouse. After a maintenance cycle, the controller rejects its calibration code, and the engineering team must reconstruct every code that could have been valid.

A code has four decimal digits. The first digit cannot be zero, and no digit may appear more than once. The controller's maintenance record provides two facts:

- The sum of the four digits is exactly `S`.
- The complete four-digit number is divisible by `4`.

The team has two possible approaches. It could try every four-digit number and test the rules, or it could use the digit-sum requirement to calculate the final digit after choosing the first three digits. The second approach should examine fewer candidates while producing exactly the same valid codes.

Your task is to print every valid calibration code in ascending numeric order.

## Problem statement

Given an integer `S`, find every four-digit integer `W` satisfying all of the following:

1. `1000 <= W <= 9999`.
2. The four decimal digits of `W` are pairwise distinct.
3. The sum of the four digits is exactly `S`.
4. `W` is divisible by `4`.

Print every valid number in strictly increasing order.

If no number satisfies all conditions, print `No solution`.

## Input format

A single integer `S`.

## Output format

Print each valid four-digit number on a separate line in ascending order.

If no valid number exists, print:

```text
No solution
```

## Constraints

- `1 <= S <= 30`
- The number must have exactly four decimal digits.
- The first digit must be from `1` through `9`.
- The remaining digits must be from `0` through `9`.
- All four digits must be distinct.

## Example 1

**Input**
```text
7
```

**Output**
```text
1024
1204
1240
1420
2104
2140
4012
4120
```

**Explanation**

Each number has four distinct digits, the digit sum is seven, and the final two digits form a number divisible by four.

For example, `1024` satisfies:

\[
1+0+2+4=7
\]

and `24` is divisible by four.

## Example 2

**Input**
```text
4
```

**Output**
```text
No solution
```

**Explanation**

Four distinct decimal digits with a nonzero first digit cannot have a sum as small as four. The smallest possible set is `0, 1, 2, 3`, whose sum is six.

## Example 3

**Input**
```text
6
```

**Output**
```text
1032
1320
3012
3120
```

**Explanation**

Every output uses four distinct digits whose sum is six, and each number is divisible by four.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int targetSum = scanner.nextInt();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- A leading zero is not allowed because the result must be a four-digit integer.
- Distinctness applies to all four positions.
- Divisibility by four is determined by the final two digits.
- Print each valid number once, in ascending order.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

1. Establish a correct exhaustive baseline.
2. Translate every condition into a precise predicate.
3. Use a mathematical constraint to reduce the search space.
4. Derive one variable instead of looping over it.
5. Compare candidate checks, not just source-code length.
6. Preserve correctness while reducing work.

</details>
