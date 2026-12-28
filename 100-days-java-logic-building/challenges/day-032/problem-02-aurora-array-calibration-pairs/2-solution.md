# Solution — Aurora Array: Calibration Pairs

## Java implementation

```java
import java.util.Arrays;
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

        Arrays.sort(values);

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n - 1; i++) {
            if (i > 0 && values[i] == values[i - 1]) {
                continue;
            }

            for (int j = i + 1; j < n; j++) {
                if (j > i + 1 && values[j] == values[j - 1]) {
                    continue;
                }

                long sum = (long) values[i] + values[j];

                if (sum == target) {
                    result.append(values[i])
                          .append(" ")
                          .append(values[j])
                          .append("\n");
                } else if (sum > target) {
                    break;
                }
            }
        }

        if (result.length() == 0) {
            System.out.println(-1);
        } else {
            System.out.print(result);
        }

        scanner.close();
    }
}
```

## Algorithm

1. Read the array and target.
2. Sort the array in non-decreasing order.
3. Choose each distinct value at position `i` as the first value.
4. Skip `i` when it is equal to the previous array value. This prevents the same first value from starting multiple copies of the same value-pair search.
5. For each first value, inspect later positions `j`.
6. Skip repeated partner values within that inner scan.
7. Calculate the sum using `long`.
8. If the sum equals the target, print the value pair.
9. If the sum exceeds the target, stop the inner loop because later values cannot make the sum smaller.
10. If no pair was printed, output `-1`.

## Why sorting is useful

Sorting places equal values next to each other and orders all possible partners.

For example:

`[4, 1, 7, 4, 2, 4]`

becomes:

`[1, 2, 4, 4, 4, 7]`

Now duplicate values can be identified by comparing an element with its predecessor.

Sorting also makes early termination possible. Once:

`values[i] + values[j] > target`

every later `values[j]` is at least as large as the current one. Therefore, all later sums for this fixed `i` will also be too large.

## Why the outer duplicate check works

```java
if (i > 0 && values[i] == values[i - 1]) {
    continue;
}
```

After sorting, equal values are adjacent.

Only the first occurrence of a value should start an outer-loop search. Later occurrences would produce the same set of value combinations.

The `i > 0` condition prevents access to index `-1`.

## Why the inner duplicate check works

```java
if (j > i + 1 && values[j] == values[j - 1]) {
    continue;
}
```

For a fixed first value, the first possible partner is at `i + 1`. That first partner occurrence must remain eligible.

If a later partner has the same value as its predecessor, it would produce the same value pair and must be skipped.

The condition `j > i + 1` protects the first partner position for the current outer index.

## Why equal-value pairs need two occurrences

The inner loop always uses `j > i`, so a position cannot pair with itself.

If the values at `i` and `j` are equal, they must come from two different positions. The loop naturally enforces this.

For example:

- `[4, 4]`, target `8`: valid pair `(4, 4)`.
- `[4]`, target `8`: no pair, because there is only one physical occurrence.

The duplicate-skipping conditions do not remove this valid pair. They skip later copies only after the first eligible pair has been considered.

## Why the early break is correct

The array is sorted in non-decreasing order.

For a fixed `i`, as `j` increases, `values[j]` never decreases. Therefore:

\[
values[i] + values[j]
\]

never decreases.

Once the sum becomes greater than the target, no later partner can restore equality. The inner loop can safely stop.

This is a form of search pruning: use a proven ordering property to avoid checking candidates that cannot succeed.

## Complexity analysis

Let `N` be the number of input values.

- Sorting takes `O(N log N)`.
- The nested loops examine at most `N(N - 1)/2` position pairs.
- Duplicate skipping and early breaking can reduce actual work, but do not change the worst-case quadratic bound.

Therefore:

- **Time complexity:** `O(N²)` in the worst case, including sorting.
- **Auxiliary space:** `O(1)` for the enumeration logic, excluding sorting implementation details and output storage. Java's primitive-array sort uses implementation-dependent stack space.
- **Input storage:** `O(N)`.
- **Output storage:** `O(K)`, where `K` is the number of distinct matching value pairs.

## Correctness proof

**Every printed pair is valid.**

The loops choose two different positions because `j > i`. The array is sorted, so `values[i] <= values[j]`. A pair is printed only when the sum equals the target. Thus the pair is an unordered value pair with enough physical occurrences and the required sum.

**Every distinct valid value pair is printed.**

Consider a valid pair `(a, b)` with `a <= b`.

Because the pair is valid, the array contains the required occurrences. Sorting places all copies of `a` and `b` into adjacent groups. The outer loop processes the first occurrence of `a` and skips later copies. During that outer iteration, the inner loop reaches the first eligible occurrence of `b`. If `a == b`, the requirement of two occurrences guarantees a later position exists. The sum equals the target, so the pair is printed.

**No distinct pair is printed more than once.**

The outer loop skips every occurrence of a value after its first occurrence. For each selected first value, the inner loop skips every repeated partner value after its first eligible occurrence. Since the array is sorted and the loops only move forward, the reverse ordering cannot be generated. Therefore each distinct unordered value pair is printed at most once.

**The early break does not omit an answer.**

For a fixed `i`, later values are no smaller than the current partner. If the current sum exceeds the target, every later sum is at least as large. None can equal the target. Breaking is therefore safe.

## Important distinction from the first problem

The first problem reports every valid pair of indices. This problem reports each distinct pair of values once.

For `[4, 4, 4]` and target `8`:

- Index-pair problem: `(0,1)`, `(0,2)`, `(1,2)`.
- Distinct-value-pair problem: `(4,4)`.

Neither interpretation is universally better. The correct one depends on what the output is supposed to represent.
