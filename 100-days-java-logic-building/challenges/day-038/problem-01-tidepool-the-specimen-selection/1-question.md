# Tidepool Atlas: The Specimen Selection

## Story

A marine biology team is preparing a compact exhibit about a newly surveyed tidepool. The team has collected a set of uniquely identified specimen samples, but the exhibit has room for only a fixed number of them.

The curator is not interested in the order in which samples are placed into the exhibit. Selecting samples `A, B, C` is the same selection as `C, A, B`. The exhibit is defined by the collection of chosen samples, not by an arrangement.

The curator wants to inspect every possible selection of exactly `K` samples. To make the review reproducible, each selection must be printed in increasing order of sample identifier, and the selections themselves must appear in lexicographic order.

Your task is to enumerate all combinations of size `K` from the supplied distinct identifiers.

## Problem statement

You are given `N` distinct integers and an integer `K`.

Generate every possible selection of exactly `K` distinct input values.

A selection is considered the same regardless of the order in which its values might have been chosen. Therefore, print each combination in increasing order, and print every combination exactly once.

Print the combinations in lexicographic order.

## Input format

The first line contains two integers `N` and `K`.

The second line contains `N` distinct integers.

## Output format

Print each combination on a separate line.

Within each line, print the `K` selected values in strictly increasing order, separated by single spaces.

Print the combinations in lexicographic order.

If `K = 0`, print one empty combination as a blank line.

## Constraints

- `1 <= N <= 15`
- `0 <= K <= N`
- Each input value is an integer between `-1000` and `1000`.
- All input values are distinct.
- Input values may be provided in any order.
- Each selected value must come from the input.
- Every combination must contain exactly `K` values.

## Example 1

**Input**
```text
4 2
10 20 30 40
```

**Output**
```text
10 20
10 30
10 40
20 30
20 40
30 40
```

**Explanation**

There are four values, and exactly two must be selected.

The number of combinations is:

\[
\binom{4}{2}=\frac{4!}{2!\,2!}=6
\]

The selection `{10, 20}` is printed once. It is not printed again as `20 10`, because order does not matter.

## Example 2

**Input**
```text
4 3
8 2 7 5
```

**Output**
```text
2 5 7
2 5 8
2 7 8
5 7 8
```

**Explanation**

The input is sorted before generation. The four combinations are therefore produced in lexicographic order, regardless of the original input order.

## Example 3

**Input**
```text
3 1
9 -2 4
```

**Output**
```text
-2
4
9
```

**Explanation**

A combination containing one value is simply one selected element. The values are printed in ascending order.

## Example 4

**Input**
```text
3 0
6 1 9
```

**Output**

One blank line.

**Explanation**

There is exactly one way to select zero elements: select nothing. The empty selection is a valid combination.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int k = scanner.nextInt();
        int[] values = new int[n];

        for (int i = 0; i < n; i++) {
            values[i] = scanner.nextInt();
        }

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- A combination represents a selection, not an arrangement.
- `{2, 5}` and `{5, 2}` are the same combination.
- Every selected value must be used at most once.
- The input values are distinct, so value-based duplicate combinations cannot occur.
- The order of input values must not affect the output.
- `K = 0` has exactly one answer: the empty combination.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

1. Distinguish combinations from permutations.
2. Select exactly `K` elements from `N` distinct elements.
3. Use increasing indices to avoid generating the same selection in different orders.
4. Understand the binomial coefficient.
5. Build a combination incrementally.
6. Generate combinations in lexicographic order.

</details>
