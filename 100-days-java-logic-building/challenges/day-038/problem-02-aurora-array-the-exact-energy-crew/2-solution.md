# Solution — Aurora Array: The Exact-Energy Crew

## Java implementation

```java
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    private static int[] energy;
    private static int target;
    private static int validCount;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int k = scanner.nextInt();
        target = scanner.nextInt();

        energy = new int[n];

        for (int i = 0; i < n; i++) {
            energy[i] = scanner.nextInt();
        }

        Arrays.sort(energy);

        validCount = 0;

        countCombinations(0, k, 0);

        System.out.println(validCount);

        scanner.close();
    }

    private static void countCombinations(int startIndex, int remaining, int currentSum) {
        if (remaining == 0) {
            if (currentSum == target) {
                validCount++;
            }
            return;
        }

        if (energy.length - startIndex < remaining) {
            return;
        }

        int minimumPossible = currentSum;
        for (int i = 0; i < remaining; i++) {
            minimumPossible += energy[startIndex + i];
        }

        if (minimumPossible > target) {
            return;
        }

        int maximumPossible = currentSum;
        for (int i = 0; i < remaining; i++) {
            maximumPossible += energy[energy.length - 1 - i];
        }

        if (maximumPossible < target) {
            return;
        }

        int lastPossibleIndex = energy.length - remaining;

        for (int i = startIndex; i <= lastPossibleIndex; i++) {
            int nextSum = currentSum + energy[i];

            if (nextSum > target) {
                break;
            }

            countCombinations(i + 1, remaining - 1, nextSum);
        }
    }
}
```

## Algorithm

1. Read `N`, `K`, `T`, and the `N` positive energy ratings.
2. Sort the ratings in ascending order.
3. Start recursive counting with:
   - `startIndex = 0`
   - `remaining = K`
   - `currentSum = 0`
4. If no more values are required, increment the count only when `currentSum == T`.
5. If fewer than `remaining` input values are available, return.
6. Calculate the smallest possible final sum by adding the `remaining` smallest available values.
7. If even that minimum exceeds the target, return.
8. Calculate an upper bound using the `remaining` largest values in the entire array.
9. If even that maximum is below the target, return.
10. Try each feasible next index in increasing order.
11. Because all values are positive and sorted, stop the loop when adding the current value exceeds the target.
12. Recurse with the next index, one fewer required value, and the updated sum.
13. Print the final count.

## Why use increasing indices?

A selection such as `{2, 4, 9}` should be counted once, not once for every ordering.

After choosing index `i`, the recursive call starts from `i + 1`. This guarantees strictly increasing selected indices.

## Why sort the energy ratings?

Sorting enables two safe optimizations:

- If the smallest possible completion already exceeds the target, the branch is impossible.
- If the current value makes the sum exceed the target, every later value is at least as large, so the loop can stop.

Sorting also makes the remaining-value bounds straightforward.

## Why check the minimum possible completion?

Suppose the current sum is `8`, two more values are required, and the smallest two available values are `5` and `7`.

The smallest possible final sum is:

\[
8+5+7=20
\]

If the target is `18`, no completion can reach it. Every other choice would use values at least as large.

The branch can safely be pruned.

## Why check the maximum possible completion?

Suppose the current sum is `4`, three more values are required, and the three largest values in the input are `8`, `9`, and `10`.

The maximum possible final sum is:

\[
4+8+9+10=31
\]

If the target is `40`, no completion can reach it. The branch can safely be pruned.

The maximum bound is deliberately an upper bound. It may include a value already selected in some states, making it looser than necessary, but it never underestimates what is achievable. A loose upper bound may miss a pruning opportunity; it must not incorrectly reject a valid branch.

## Why stop when `nextSum > target`?

All energy ratings are positive and sorted in ascending order.

Once the current value makes the sum exceed the target, every later value is at least as large. Selecting any later value would also exceed the target.

Therefore, `break` is safe.

## Complexity analysis

The worst case still explores a combinatorial number of subsets:

\[
O\left(\binom{N}{K}\right)
\]

The bound calculations take `O(K)` per visited recursive state. A conservative bound for the implementation is therefore `O(K × C(N,K))`, plus sorting.

Pruning often reduces the actual search substantially, but it does not change the worst-case combinatorial nature.

- Sorting: `O(N log N)`.
- Worst-case time: `O(K × C(N,K))`.
- Auxiliary space: `O(N + K)` for the sorted input and recursion stack; the recursive depth is at most `K`.
- Output space: `O(1)` beyond the working state, because only a count is printed.

## Correctness proof

**Every counted selection is valid.**

The recursion chooses only input indices in strictly increasing order. Therefore, no value is reused and no ordering duplicate is counted. The count increases only when exactly `K` values have been selected and their sum equals the target.

**Every valid combination is counted.**

Every valid combination has a unique increasing sequence of input indices after sorting. The recursive loops consider every next index that leaves enough elements to complete the selection. The minimum-sum and maximum-sum checks prune only when the target is mathematically unreachable. The positive-value loop break also skips only choices that, along with every later value, exceed the target. Therefore, the path corresponding to every valid combination remains available and reaches the base case.

**No combination is counted more than once.**

A combination has exactly one increasing sequence of indices. The recursion follows only increasing indices, so it cannot generate the same selected set through a different order.

## Edge cases

- `K = 0`, `T = 0`: the empty combination is counted once.
- `K = 0`, `T > 0`: the answer is zero.
- `K = N`: only the complete input set can be selected.
- Target smaller than the smallest possible sum: the answer is zero.
- Target larger than the largest possible sum: the answer is zero.
- Input is reverse sorted: sorting restores the required search order.
