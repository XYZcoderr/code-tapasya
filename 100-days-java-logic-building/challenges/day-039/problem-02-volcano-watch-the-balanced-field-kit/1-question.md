# Volcano Watch: The Balanced Field Kit

## Story

A volcano-monitoring team is assembling a field kit for a remote sensor station. The kit must contain exactly one item from each of several equipment categories:

- Communication beacon.
- Thermal shield.
- Power module.
- Sampling unit.

Each category offers several models, and every model has a known weight. The field kit must weigh exactly the target weight so that the aircraft can carry it without violating its payload plan.

The team wants every valid model selection. The order in which categories are processed is fixed, and exactly one model must be chosen from each category.

A partial kit can be rejected early if even its lightest possible completion would exceed the target, or even its heaviest possible completion would remain below the target.

Your task is to enumerate all valid field kits using these bounds to prune impossible branches.

## Problem statement

You are given `C` equipment categories. Each category contains one or more available item weights.

Choose exactly one weight from every category so that the sum of the selected weights is exactly `T`.

Generate every valid selection.

The selection is represented in category order: the first output value belongs to category one, the second to category two, and so on.

Within each category, all model weights are distinct. Different categories are separate, even if they contain equal weights.

Print each valid selection on a separate line. Print the selections in lexicographic order.

If no valid selection exists, print `No solution`.

## Input format

The first line contains two integers `C` and `T`.

For each category, one line follows:
- The first integer is `M`, the number of models in that category.
- The next `M` integers are their weights.

## Output format

For every valid field kit, print exactly `C` selected weights in category order, separated by single spaces.

Print valid selections in lexicographic order.

If no valid selection exists, print `No solution`.

## Constraints

- `1 <= C <= 8`
- `1 <= M <= 6` for every category
- `1 <= each weight <= 30`
- Weights are distinct within a category.
- The same weight may appear in different categories.
- `1 <= T <= 200`
- Exactly one item must be selected from each category.

## Example 1

**Input**
```text
3 15
2 2 5
3 3 6 8
2 4 7
```

**Output**
```text
2 6 7
5 3 7
5 6 4
```

**Explanation**

One item is selected from each of the three categories.

- `2 + 6 + 7 = 15`
- `5 + 3 + 7 = 15`
- `5 + 6 + 4 = 15`

## Example 2

**Input**
```text
2 50
2 10 20
2 15 25
```

**Output**
```text
No solution
```

**Explanation**

The heaviest possible kit weighs `20 + 25 = 45`, which is below the target.

## Example 3

**Input**
```text
3 5
2 1 3
2 1 3
2 1 3
```

**Output**
```text
1 1 3
1 3 1
3 1 1
```

**Explanation**

Exactly one value is selected from each category. The three valid category-ordered selections all sum to five.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int categoryCount = scanner.nextInt();
        int target = scanner.nextInt();
        int[][] categories = new int[categoryCount][];

        for (int i = 0; i < categoryCount; i++) {
            int modelCount = scanner.nextInt();
            categories[i] = new int[modelCount];

            for (int j = 0; j < modelCount; j++) {
                categories[i][j] = scanner.nextInt();
            }
        }

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- Exactly one item must be selected from every category.
- A category cannot be skipped.
- The chosen items are printed in category order.
- Equal weights in different categories are allowed and remain separate choices.
- A valid field kit must have total weight exactly equal to `T`.
- The minimum and maximum possible remaining weights can prove that a partial kit cannot succeed.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

1. Search across multiple categories.
2. Track a partial solution and its accumulated sum.
3. Calculate lower and upper bounds for the remaining categories.
4. Prune branches that cannot reach the target.
5. Understand why bounds must be calculated from categories not yet processed.

</details>
