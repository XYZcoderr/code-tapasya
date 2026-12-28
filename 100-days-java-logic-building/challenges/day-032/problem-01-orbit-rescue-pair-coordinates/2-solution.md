# Solution — Orbit Rescue: Pair Coordinates

## Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        long target = scanner.nextLong();

        int[] mass = new int[n];

        for (int i = 0; i < n; i++) {
            mass[i] = scanner.nextInt();
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                long combinedMass = (long) mass[i] + mass[j];

                if (combinedMass == target) {
                    result.append(i)
                          .append(" ")
                          .append(j)
                          .append("\n");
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

1. Read `N`, target `T`, and the array.
2. Choose each index `i` as the first crate position.
3. For that `i`, examine every index `j` strictly after it.
4. Calculate `mass[i] + mass[j]` using `long`.
5. If the sum equals the target, record the index pair.
6. Continue until every possible pair has been examined.
7. Print all recorded pairs, or `-1` if none were found.

## Why does the inner loop start at `i + 1`?

The problem asks for two different positions, and it treats a pair as an unordered selection.

Starting at `i + 1` enforces both requirements:

- `j` cannot equal `i`, so a crate cannot be paired with itself.
- `j` is always greater than `i`, so the reverse ordering is never generated.

For example, the pair of positions `(1, 4)` is considered when `i = 1` and `j = 4`. It is not considered again as `(4, 1)`.

## Why not skip equal values?

Because this problem asks for pairs of **positions**, not unique pairs of values.

For the array:

`[4, 4, 4]`

and target `8`, there are three valid position pairs:

- `(0, 1)`
- `(0, 2)`
- `(1, 2)`

Skipping repeated values would incorrectly remove valid physical selections.

## Why use `long` for the sum?

Each array value fits in `int`, but the sum of two `int` values can exceed the `int` range.

Casting one operand before addition:

`(long) mass[i] + mass[j]`

makes Java perform the addition as a `long` operation. Casting after an overflowing `int` addition would be too late.

## Complexity analysis

There are `N` choices for the first index. For each first index, the second index starts one position later.

The number of candidate pairs is:

\[
(N-1)+(N-2)+\cdots+1
\]

Using the arithmetic-series formula:

\[
\frac{N(N-1)}{2}
\]

Therefore:

- **Time complexity:** `O(N²)`.
- **Auxiliary space:** `O(1)` beyond the input array and output buffer.
- **Input storage:** `O(N)`.
- **Output storage:** `O(K)` lines, where `K` is the number of valid pairs.

The maximum number of output pairs is `N(N-1)/2`.

## Correctness proof

**Every printed pair is valid.**

A pair is printed only inside the nested loops, where `j` begins at `i + 1`. Thus `0 <= i < j < N`. It is printed only if `mass[i] + mass[j] == target`. Therefore, every printed pair satisfies all problem conditions.

**Every valid pair is printed.**

Take any valid pair `(a, b)`. By definition, `a < b`. The outer loop eventually reaches `i = a`. During that iteration, the inner loop visits every index from `a + 1` through `N - 1`, including `j = b`. Since the pair is valid, its sum equals the target, so the algorithm prints it.

**No pair is printed twice.**

The loops generate only pairs with `i < j`. Each ordered choice of first index and later index occurs exactly once. The reverse `(j, i)` is never generated. Therefore, every valid index pair is printed exactly once.

## Why exhaustive enumeration is appropriate

The problem explicitly asks for every valid pair of positions. The constraints cap `N` at `2,000`, so at most:

\[
\frac{2000 \times 1999}{2} = 1,999,000
\]

pairs are inspected. That is a bounded and manageable search space for this learning objective.

A faster technique may be useful for a different requirement, such as finding whether at least one pair exists. But an optimization must preserve the exact output contract: all valid index pairs must still be reported.
