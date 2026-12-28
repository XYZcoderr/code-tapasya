# Solution — Volcano Watch: The Balanced Field Kit

## Java implementation

```java
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    private static int[][] categories;
    private static int[] minimumRemaining;
    private static int[] maximumRemaining;
    private static int[] selection;
    private static int target;
    private static StringBuilder output;
    private static boolean found;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int categoryCount = scanner.nextInt();
        target = scanner.nextInt();

        categories = new int[categoryCount][];
        minimumRemaining = new int[categoryCount + 1];
        maximumRemaining = new int[categoryCount + 1];
        selection = new int[categoryCount];

        for (int i = 0; i < categoryCount; i++) {
            int modelCount = scanner.nextInt();
            categories[i] = new int[modelCount];

            for (int j = 0; j < modelCount; j++) {
                categories[i][j] = scanner.nextInt();
            }

            Arrays.sort(categories[i]);
        }

        for (int i = categoryCount - 1; i >= 0; i--) {
            minimumRemaining[i] = minimumRemaining[i + 1] + categories[i][0];
            maximumRemaining[i] = maximumRemaining[i + 1]
                    + categories[i][categories[i].length - 1];
        }

        output = new StringBuilder();
        found = false;

        search(0, 0);

        if (found) {
            System.out.print(output);
        } else {
            System.out.println("No solution");
        }

        scanner.close();
    }

    private static void search(int categoryIndex, int currentSum) {
        if (categoryIndex == categories.length) {
            if (currentSum == target) {
                for (int i = 0; i < selection.length; i++) {
                    if (i > 0) {
                        output.append(" ");
                    }
                    output.append(selection[i]);
                }
                output.append("\n");
                found = true;
            }
            return;
        }

        int smallestPossibleTotal = currentSum + minimumRemaining[categoryIndex];
        int largestPossibleTotal = currentSum + maximumRemaining[categoryIndex];

        if (smallestPossibleTotal > target || largestPossibleTotal < target) {
            return;
        }

        for (int weight : categories[categoryIndex]) {
            int nextSum = currentSum + weight;

            selection[categoryIndex] = weight;

            search(categoryIndex + 1, nextSum);
        }
    }
}
```

## Algorithm

1. Read the number of categories and the target weight.
2. Read every category's model weights.
3. Sort each category independently.
4. Precompute the minimum possible remaining weight from every category index.
5. Precompute the maximum possible remaining weight from every category index.
6. Start recursive search at category zero with current sum zero.
7. At each state, calculate:
   - The smallest total that can still be achieved.
   - The largest total that can still be achieved.
8. If the target lies outside this interval, return immediately.
9. Otherwise, try each model in the current category.
10. Store the chosen weight in the selection array.
11. Recurse to the next category.
12. When every category has been processed, print the selection only if its sum equals the target.

## Why precompute minimum and maximum remaining sums?

For each category, the minimum possible choice is its smallest weight. The maximum possible choice is its largest weight.

Because exactly one item must be chosen from every remaining category, the smallest possible remaining total is the sum of those minimum weights. The largest possible remaining total is the sum of those maximum weights.

These values can be precomputed once rather than recalculated at every recursive state.

## Why does the search advance to the next category?

The problem requires exactly one item from each category.

After choosing an item from category `categoryIndex`, the next decision must be made for `categoryIndex + 1`.

This is different from the reusable-candidate problem. There is no repeated selection from the same category.

## Why is the pruning rule safe?

Suppose the current sum is `12`, and the remaining categories can contribute at least `10` and at most `18`.

The final total must lie between:

```text
22 and 30
```

If the target is `35`, no completion can reach it.

If the target is `20`, no completion can be small enough.

Only targets inside the interval remain possible.

The interval may contain totals that cannot actually be formed, but that only makes the bound less selective. It never incorrectly rejects a valid selection.

## Complexity analysis

Let `M_i` be the number of models in category `i`.

The total number of complete selections before pruning is:

\[
\prod_{i=0}^{C-1} M_i
\]

- Sorting: \(O(\sum_i M_i \log M_i)\).
- Precomputing bounds: `O(C)`.
- Worst-case search: \(O(C × \prod_i M_i)\), including the work to print each complete selection.
- Auxiliary space: `O(C)` for the bounds, selection, and recursion depth, plus storage for the input categories.
- Output storage: proportional to the number and length of valid selections.

The bounds can substantially reduce the number of visited states, but the worst case remains exponential in the number of categories.

## Correctness proof

**Every printed selection is valid.**

A value is selected only from the current category. The recursion advances exactly one category at a time. A selection is printed only after all categories have been processed and the sum equals the target. Therefore, every printed line contains exactly one valid choice per category and has the required total.

**Every valid selection is generated.**

At each category, the loop tries every available model. The recursion therefore considers every possible category-by-category selection unless a branch is pruned. The pruning rule returns only when the target is smaller than the minimum possible completion or larger than the maximum possible completion. A valid selection must lie within those bounds, so its branch is never pruned. Therefore, every valid selection reaches the complete state and is printed.

**No selection is generated more than once.**

Each category is processed once, and each model is selected through exactly one loop iteration for that category. A complete sequence of category choices therefore has one unique path through the recursion.

**Output is lexicographically ordered.**

Each category's models are sorted, and the recursive search explores the first category in ascending order, then the second category in ascending order, and so on. Therefore, complete selections are produced in lexicographic order.

## Edge cases

- Target below the minimum possible total: root state is pruned.
- Target above the maximum possible total: root state is pruned.
- One category: every matching model is printed.
- Multiple categories with equal weights: equal values in different categories remain distinct choices by position.
- Exactly one model per category: there is only one possible complete selection.
