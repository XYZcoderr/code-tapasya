# Sahara Water Ledger: The Three-Tank Ration Screen

## Story

A remote desert research camp operates with three portable water tanks. During a long supply delay, the camp must identify sets of three tanks whose combined usable volume can satisfy a planned distribution target.

The inventory is stored as an unsorted list of tank volumes. Some tanks may be empty, some may contain water, and some may have negative adjustment values because the ledger records calibration corrections as signed quantities.

The logistics team wants every valid triple of tank positions, but it also knows that checking all triples is wasteful when the input values can be ordered and the target provides useful lower and upper limits.

Your task is to sort the volume readings, enumerate candidate triples using one fixed value and a pair of moving positions, and use mathematically justified bounds to stop searches that cannot succeed.

## Problem statement

Given `N`, a target total `T`, and an integer array `volume`, find every triple of distinct array elements whose sum is exactly `T`.

The output must contain **original zero-based indices**, not sorted positions.

For each valid triple, print its original indices in increasing order:

\[
i < j < k
\]

Print every valid index triple exactly once. Order the output lexicographically by the original index triple `(i, j, k)`.

If no triple exists, print `-1`.

## Required search strategy

Use the following strategy:

1. Store each value together with its original index.
2. Sort these records by value, breaking ties by original index.
3. For each fixed first record, examine pairs of later records.
4. Before entering or continuing a search, use the smallest and largest possible remaining values to determine whether the target is still reachable.
5. When a lower bound proves the current fixed first value is already too large, stop the outer loop.
6. When an upper bound proves the current fixed first value cannot reach the target, skip that fixed value.
7. Collect the original index triples, normalize each triple into increasing index order, then sort the answer triples lexicographically before printing.

This problem intentionally asks for **all index triples**, so different physical choices with equal values must remain distinct answers.

## Input format

The first line contains two space-separated integers:

```text
N T
```

The second line contains `N` space-separated integer volume readings.

## Output format

Print each valid triple as three increasing original indices:

```text
i j k
```

Print triples in lexicographic order by `i`, then `j`, then `k`.

If no triple exists, print:

```text
-1
```

## Constraints

- `3 <= N <= 250`
- `-1,000,000,000 <= T <= 1,000,000,000`
- `-1,000,000,000 <= volume[i] <= 1,000,000,000`
- The sum of any three values fits in Java's `long` type.
- Duplicate values are allowed.
- Original positions are distinct even when values are equal.

## Examples

### Example 1

**Input**
```text
7 12
2 4 6 1 5 7 3
```

**Output**
```text
0 1 2
0 5 6
1 3 5
2 3 4
```

**Explanation**

The valid value triples are:

- `2 + 4 + 6 = 12`, original indices `(0, 1, 2)`.
- `2 + 7 + 3 = 12`, original indices `(0, 5, 6)`.
- `4 + 1 + 7 = 12`, original indices `(1, 3, 5)`.
- `6 + 1 + 5 = 12`, original indices `(2, 3, 4)`.

The values are sorted only to guide the search. The final output refers to original positions.

### Example 2

**Input**
```text
5 9
3 3 3 3 3
```

**Output**
```text
0 1 2
0 1 3
0 1 4
0 2 3
0 2 4
0 3 4
1 2 3
1 2 4
1 3 4
2 3 4
```

**Explanation**

Every choice of three distinct positions is valid. Sorting does not collapse repeated values because the task asks for original index triples.

### Example 3

**Input**
```text
5 100
10 20 30 40 50
```

**Output**
```text
0 3 4
1 2 4
```

**Explanation**

- Original indices `(0, 3, 4)` contain `10, 40, 50`; their sum is `100`.
- Original indices `(1, 2, 4)` contain `20, 30, 50`; their sum is `100`.

### Example 4

**Input**
```text
4 0
-5 -1 2 4
```

**Output**
```text
-1
```

**Explanation**

`-5 + 2 + 4 = 1`, so this is not a match. The actual valid triple is `-5 + -1 + 2 = -4`, also not a match. No triple sums to zero, so the correct output is `-1`.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        long target = scanner.nextLong();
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

- Sorting is performed on value-index records, not on values alone.
- The original index must travel with its value.
- The final triple contains original indices in increasing order.
- Different physical index triples must remain separate, even when their values are identical.
- Bounds must be used only when they prove that no completion is possible.
- Output order is based on original indices, not sorted value order.
- A candidate triple found in sorted-position order must be normalized and the final answers sorted before printing.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

1. How sorting can support a search without losing original identity.
2. How a fixed-first-value plus two-pointer search works.
3. How lower and upper bounds can eliminate impossible work.
4. Why a bound must be proven before it is used to prune.
5. How to separate search order from required output order.
6. How pruning reduces practical work while preserving correctness.

</details>
