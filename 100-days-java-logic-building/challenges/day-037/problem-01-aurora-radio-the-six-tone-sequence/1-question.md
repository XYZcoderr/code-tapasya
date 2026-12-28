# Aurora Radio: The Six-Tone Sequence

## Story

An aurora research team operates a remote radio station that communicates with instruments spread across the polar sky. During maintenance, the team must test every possible ordering of a small collection of distinct numeric tones.

Each tone is represented by one decimal digit. The station's test console accepts a sequence containing every supplied digit exactly once. The order matters: `2 5 8` and `8 5 2` are different test sequences.

The engineers need a complete, deterministic list of all possible sequences. They want the sequences printed in lexicographic order so that two maintenance runs can be compared line by line.

Your task is to generate every permutation of the supplied distinct digits.

## Problem statement

You are given `N` distinct decimal digits.

Generate every possible ordering of these digits such that:

1. Every supplied digit appears exactly once.
2. No digit outside the supplied collection appears.
3. Different orders are treated as different sequences.
4. Every possible ordering is printed exactly once.

Print the sequences in lexicographic order.

A sequence is printed as a string of digits, with no spaces between digits.

**Important:** These are digit sequences, not necessarily ordinary decimal numbers. A sequence beginning with zero is valid. For example, `0 2 7` may produce `027`.

## Input format

The first line contains an integer `N`.

The second line contains `N` distinct decimal digits, separated by spaces.

## Output format

Print each permutation on a separate line, with its digits written next to one another.

The output must be in lexicographic order.

## Constraints

- `1 <= N <= 8`
- Every supplied value is a decimal digit from `0` through `9`.
- All supplied digits are distinct.
- Input digits may be supplied in any order.
- Every digit must be used exactly once.
- Leading zero is allowed because the output represents a sequence, not an integer.

## Example 1

**Input**
```text
3
2 5 8
```

**Output**
```text
258
285
528
582
825
852
```

**Explanation**

There are three distinct digits. The first position has three choices, the second has two remaining choices, and the last has one remaining choice.

Therefore, the number of possible sequences is:

\[
3\times2\times1=3!=6
\]

All six permutations are printed in lexicographic order.

## Example 2

**Input**
```text
3
0 2 7
```

**Output**
```text
027
072
207
270
702
720
```

**Explanation**

A sequence beginning with zero is valid. The task is to arrange symbols, not to construct ordinary integers. All six permutations are therefore included.

## Example 3

**Input**
```text
1
9
```

**Output**
```text
9
```

**Explanation**

There is exactly one ordering of a collection containing one digit.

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

- Every input digit must appear exactly once in each output sequence.
- The input digits are distinct, so no duplicate input value needs special handling.
- Input order does not determine output order.
- Output must be lexicographically sorted.
- A leading zero is allowed.
- Do not print the number of permutations instead of the permutations themselves.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem introduces permutation generation:

1. Understand that order matters.
2. Build a sequence one position at a time.
3. Choose only digits that have not already been used.
4. Recognize when a sequence is complete.
5. Return to an earlier position and try another choice.
6. Generate every possible ordering without duplicates.
7. Understand why the number of permutations is `N!`.

</details>
