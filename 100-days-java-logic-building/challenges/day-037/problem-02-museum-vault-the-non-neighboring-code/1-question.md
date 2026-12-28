# Museum Vault: The Non-Neighboring Code

## Story

A science museum is preparing a rotating display that demonstrates how secure access codes can be generated from a small set of distinct digits. The display uses every supplied digit exactly once, but the engineers have one additional design rule.

Two digits that differ by exactly one must never appear next to each other in the code. The rule reduces predictable neighboring transitions in the demonstration sequence.

For example:

- `2` may not be immediately followed by `3` or `1`.
- `7` may not be immediately followed by `6` or `8`.
- `2` may be next to `5`, because their difference is greater than one.

The museum does not need the codes printed. It needs the number of distinct arrangements that satisfy the rule.

Your task is to count all permutations in which every digit is used exactly once and no adjacent pair differs by exactly one.

## Problem statement

You are given `N` distinct decimal digits.

Count the number of permutations such that:

1. Every supplied digit appears exactly once.
2. No digit outside the supplied collection appears.
3. For every pair of adjacent positions `i` and `i + 1`:

\[
|digit[i]-digit[i+1]|\ne1
\]

4. Different orders are treated as different permutations.

Print the count.

A sequence beginning with zero is allowed because the arrangement is a code sequence, not an ordinary integer.

## Input format

The first line contains an integer `N`.

The second line contains `N` distinct decimal digits separated by spaces.

## Output format

Print one integer: the number of permutations satisfying all conditions.

## Constraints

- `1 <= N <= 8`
- Every input value is a decimal digit from `0` through `9`.
- All input digits are distinct.
- Input order may be arbitrary.
- Every input digit must be used exactly once.
- Leading zero is allowed.
- Two adjacent digits are forbidden only when their absolute difference is exactly one.

## Example 1

**Input**
```text
3
1 3 5
```

**Output**
```text
6
```

**Explanation**

The difference between any two distinct digits in `{1, 3, 5}` is either two or four. Therefore, no adjacent pair can differ by exactly one.

All `3! = 6` permutations are valid.

## Example 2

**Input**
```text
3
1 2 4
```

**Output**
```text
2
```

**Explanation**

The permutations are:

- `124`: invalid because `|1 - 2| = 1`.
- `142`: valid because `|1 - 4| = 3` and `|4 - 2| = 2`.
- `214`: invalid because `|2 - 1| = 1`.
- `241`: valid because `|2 - 4| = 2` and `|4 - 1| = 3`.
- `412`: invalid because `|1 - 2| = 1` in the final pair.
- `421`: invalid because `|2 - 1| = 1` in the final pair.

Exactly two arrangements are valid.

## Example 3

**Input**
```text
1
7
```

**Output**
```text
1
```

**Explanation**

A one-digit sequence has no adjacent pair. Therefore, the restriction is automatically satisfied.

## Example 4

**Input**
```text
2
4 5
```

**Output**
```text
0
```

**Explanation**

Both possible permutations contain the adjacent pair `4, 5` or `5, 4`. The absolute difference is one in either order, so no arrangement is valid.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] digits = new int[n];

        for (int i = 0; i < n; i++) {
            digits[i] = scanner.nextInt();
        }

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- The restriction applies to adjacent positions only.
- The difference is absolute: both `2, 3` and `3, 2` are forbidden.
- A difference of zero cannot occur because all input digits are distinct.
- A difference of two or more is allowed.
- Every digit must appear exactly once.
- Count permutations; do not print them.
- The count is based on ordered arrangements, so reversed sequences are generally different.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This challenge combines permutation generation with a positional restriction:

1. Build a permutation one position at a time.
2. Check a new choice against the previous position.
3. Reject a partial sequence immediately when the new adjacent pair violates the rule.
4. Count only complete valid permutations.
5. Understand how checking constraints early can reduce unnecessary exploration.

</details>
