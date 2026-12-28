# Solution — Tidepool Atlas: The Specimen Selection

## Java implementation

```java
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    private static int[] values;
    private static int[] selection;
    private static int k;
    private static StringBuilder output;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        k = scanner.nextInt();

        values = new int[n];
        selection = new int[k];
        output = new StringBuilder();

        for (int i = 0; i < n; i++) {
            values[i] = scanner.nextInt();
        }

        Arrays.sort(values);

        generate(0, 0);

        System.out.print(output);

        scanner.close();
    }

    private static void generate(int startIndex, int selectedCount) {
        if (selectedCount == k) {
            for (int i = 0; i < k; i++) {
                if (i > 0) {
                    output.append(" ");
                }
                output.append(selection[i]);
            }
            output.append("\n");
            return;
        }

        int remainingNeeded = k - selectedCount;
        int lastPossibleIndex = values.length - remainingNeeded;

        for (int i = startIndex; i <= lastPossibleIndex; i++) {
            selection[selectedCount] = values[i];

            generate(i + 1, selectedCount + 1);
        }
    }
}
```

## Algorithm

1. Read `N`, `K`, and the `N` distinct values.
2. Sort the values in ascending order.
3. Create an array `selection` of length `K`.
4. Begin recursive generation at input index zero, with zero values selected.
5. If `K` values have been selected, print the current combination and return.
6. Otherwise, calculate how many more values are needed.
7. Try each possible next index, starting at `startIndex`.
8. Store the chosen value in the next position of `selection`.
9. Recurse from the following index, `i + 1`.
10. Continue until every combination has been generated.

## Why does the recursive call use `i + 1`?

A combination must not reuse an input element.

After selecting the element at index `i`, every later selection must come from an index greater than `i`.

This gives each combination one canonical representation: its indices are strictly increasing.

For example, the pair of indices `(0, 2)` can be generated, but `(2, 0)` can never be generated. The second ordering is unnecessary because it represents the same selection.

## Why sort the values?

Sorting provides two benefits:

1. Every combination is printed internally in increasing order.
2. The recursive traversal naturally generates combinations in lexicographic order.

The algorithm does not need to sort the completed combinations afterward.

## Why calculate `lastPossibleIndex`?

Suppose `N = 5`, `K = 3`, and one value has already been selected.

Two more values are required. The next selected index cannot be greater than index `3`, because there would not be enough elements after it to complete the combination.

The bound:

```java
int lastPossibleIndex = values.length - remainingNeeded;
```

prevents choices that cannot possibly fill the remaining positions.

This is a simple form of search-space reduction.

## Complexity analysis

The number of combinations is:

\[
\binom{N}{K}
\]

Each combination contains `K` values.

- Sorting: `O(N log N)`.
- Generation and output: `O(K × C(N,K))`.
- Auxiliary working space: `O(K)` for the selected values and `O(K)` recursion depth.
- Output storage: `O(K × C(N,K))` characters in the `StringBuilder`.

Here, `C(N,K)` means the binomial coefficient \(\binom{N}{K}\).

## Correctness proof

**Every printed line is a valid combination.**

The algorithm stores a value only from the sorted input array. Each recursive call starts at the index after the previously selected index. Therefore, selected indices are strictly increasing and no input element can be selected twice. A line is printed only after exactly `K` values have been selected.

**Every valid combination is generated.**

Consider any combination of `K` input values. After sorting the input, its values have a unique increasing sequence of indices. At each recursion level, the loop tries every index that can still leave enough elements to complete the selection. Therefore, it eventually chooses the first required index, then the second, and so on, reaching that combination.

**No combination is generated more than once.**

Every generated combination has strictly increasing indices. A particular set of selected indices has exactly one increasing ordering. Since the recursion only follows increasing indices, the same set cannot be generated through another ordering.

**The output is lexicographically ordered.**

The values are sorted, and at every recursion level the next index is tried in ascending order. The algorithm completely explores combinations beginning with a smaller value before moving to a larger value. This produces lexicographic order.

## Edge cases

- `K = 0`: the base case is reached immediately, so one blank line is printed.
- `K = N`: exactly one combination is printed, containing all values.
- `K = 1`: each input value is printed as a one-element combination.
- Negative values: sorting and increasing-index generation work normally.
- Reverse-sorted input: sorting ensures deterministic output.
