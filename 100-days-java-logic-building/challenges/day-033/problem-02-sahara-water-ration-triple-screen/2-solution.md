# Solution — Sahara Water Ledger

## Java implementation

```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {
    static class Item {
        int value;
        int originalIndex;

        Item(int value, int originalIndex) {
            this.value = value;
            this.originalIndex = originalIndex;
        }
    }

    static class Triple implements Comparable<Triple> {
        int first;
        int second;
        int third;

        Triple(int a, int b, int c) {
            int[] indices = {a, b, c};
            Arrays.sort(indices);

            first = indices[0];
            second = indices[1];
            third = indices[2];
        }

        @Override
        public int compareTo(Triple other) {
            if (first != other.first) {
                return Integer.compare(first, other.first);
            }

            if (second != other.second) {
                return Integer.compare(second, other.second);
            }

            return Integer.compare(third, other.third);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        long target = scanner.nextLong();

        Item[] items = new Item[n];

        for (int i = 0; i < n; i++) {
            items[i] = new Item(scanner.nextInt(), i);
        }

        Arrays.sort(items, Comparator
                .comparingInt((Item item) -> item.value)
                .thenComparingInt(item -> item.originalIndex));

        List<Triple> answers = new ArrayList<>();

        for (int i = 0; i < n - 2; i++) {
            long smallestPossible = (long) items[i].value
                    + items[i + 1].value
                    + items[i + 2].value;

            if (smallestPossible > target) {
                break;
            }

            long largestPossible = (long) items[i].value
                    + items[n - 2].value
                    + items[n - 1].value;

            if (largestPossible < target) {
                continue;
            }

            int left = i + 1;
            int right = n - 1;

            while (left < right) {
                long sum = (long) items[i].value
                        + items[left].value
                        + items[right].value;

                if (sum == target) {
                    answers.add(new Triple(
                            items[i].originalIndex,
                            items[left].originalIndex,
                            items[right].originalIndex
                    ));

                    left++;
                    right--;
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        answers.sort(null);

        if (answers.isEmpty()) {
            System.out.println(-1);
        } else {
            StringBuilder result = new StringBuilder();

            for (Triple triple : answers) {
                result.append(triple.first)
                      .append(" ")
                      .append(triple.second)
                      .append(" ")
                      .append(triple.third)
                      .append("\n");
            }

            System.out.print(result);
        }

        scanner.close();
    }
}
```

## Algorithm overview

### Step 1: Preserve identity while sorting

Create an `Item` record-like object containing:

- `value`: the tank reading.
- `originalIndex`: the position where that reading appeared in the input.

Sort the items by value, then by original index.

This allows the search to use sorted values while retaining the original positions required by the output.

### Step 2: Fix one value

Choose a sorted position `i` as the first value.

The remaining two values must come from positions after `i`, so initialize:

- `left = i + 1`
- `right = n - 1`

### Step 3: Apply safe outer bounds

The smallest possible sum for this fixed `i` is the fixed value plus the next two smallest available values.

If that sum is greater than the target, every later fixed value is at least as large, so no future triple can work. Break the outer loop.

The largest possible sum for this fixed `i` is the fixed value plus the two largest values in the array.

If that sum is less than the target, this fixed value cannot reach the target. Continue to the next `i`.

### Step 4: Use two pointers

While `left < right`:

- If the sum equals the target and the two endpoint values differ, identify both equal-value groups and emit every cross-product of their original positions.
- If the endpoint values are equal, every pair of distinct positions in that remaining equal-value interval is valid with the fixed position; emit all such pairs and finish this fixed-value scan.
- If the sum is too small, increase `left`.
- If the sum is too large, decrease `right`.

Because the array is sorted, each pointer movement eliminates candidates that cannot produce the target with the current fixed value.

### Step 5: Restore required output order

The search operates in sorted-value order. The problem asks for original index triples in increasing lexicographic order.

For every found triple:

1. Sort its three original indices into increasing order.
2. Store the normalized triple.
3. Sort all answers by first index, then second, then third.
4. Print them.

## Why the pointer movements are correct

For fixed `i`, values are sorted.

If the current sum is smaller than the target, keeping `right` fixed and moving `left` to a larger value is the only direction that can increase the sum. Moving `right` left would make the sum even smaller.

If the current sum is larger than the target, moving `right` left is the direction that can decrease the sum. Moving `left` right would make the sum even larger.

Thus each pointer movement removes a candidate that cannot be part of a solution for the current pointer configuration.

## Complexity analysis

- Creating the item array: `O(N)`.
- Sorting items: `O(N log N)`.
- For each fixed `i`, the two pointers move inward at most `O(N)` times.
- There are `O(N)` choices of `i`, so the search takes `O(N²)`.
- Sorting `K` found answers takes `O(K log K)`, where `K` is the number of valid index triples.

Therefore, total time is:

\[
O(N^2 + K\log K)
\]

Since `K` can be `O(N³)` for an output that includes all matching index triples, the final answer-sorting step can dominate in the worst case. The two-pointer discovery work is `O(N²)`, but emitting every matching index triple may require `O(K)` additional work. Sorting the `K` answers costs `O(K log K)`.

- **Auxiliary search space:** `O(N)` for the sorted item array, excluding answers.
- **Answer storage:** `O(K)`.
- **Total storage:** `O(N + K)`.

This is an important distinction: a faster search does not make a huge required output disappear. If the problem asks to print every matching triple, writing those triples has an unavoidable cost proportional to the output size.

## Correctness proof

**Every recorded triple is valid.**

A recorded triple is formed from three distinct sorted positions `i < left < right`. Therefore, it uses three distinct input elements. It is recorded only when their values sum to the target. Its original indices are then sorted, preserving the same three selected elements. Thus every recorded answer is valid.

**The two-pointer search finds every value-position triple for a fixed `i`.**

For fixed `i`, consider the remaining sorted interval. If the current sum is too small, any pair using the current `left` with a right position smaller than the current `right` has an equal or smaller sum, so it cannot reach the target. Advancing `left` is safe. If the sum is too large, any pair using the current `right` with a left position larger than the current `left` has an equal or larger sum, so it cannot reach the target. Decreasing `right` is safe. Repeating these steps cannot discard a valid pair before it is examined.

**The outer bounds do not remove a valid triple.**

If the smallest possible sum for fixed `i` exceeds the target, every triple beginning at `i` has an even greater or equal sum. If the largest possible sum is below the target, every triple beginning at `i` has an even smaller or equal sum. In either case, no valid triple is possible for that fixed value. The outer break is safe because later fixed values are no smaller.

**Every valid index triple is eventually recorded.**

Every input item appears exactly once in the sorted item array with its original index. Consider any valid triple and let its three sorted positions be `a < b < c`. The outer loop reaches `i = a`, unless a safe outer bound has already proved that no valid triple can begin there; that cannot happen for this valid triple. The two-pointer process reaches the value pair represented by `(b, c)`. When equal values occur at either endpoint, the algorithm expands the matching groups and emits every distinct index combination represented by that value pair. Therefore the triple is recorded.

**Output order is correct and no triple is duplicated.**

Each selected set of three positions has one increasing sorted-position representation. The search visits that representation once. The original indices are normalized into increasing order, and the answer list is sorted lexicographically. Therefore each valid index triple is printed once in the required order.

## Important implementation note

The `Triple` constructor sorts only three original indices. It does not change the sorted search array. This small normalization step separates two different concerns:

- Search order: sorted by value for efficient discovery.
- Output order: sorted by original index for the required interface.
