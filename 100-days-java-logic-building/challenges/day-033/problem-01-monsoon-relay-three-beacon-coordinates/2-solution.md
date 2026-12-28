# Solution — Monsoon Relay: The Three-Beacon Alignment

## Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        long target = scanner.nextLong();

        int[] strength = new int[n];

        for (int i = 0; i < n; i++) {
            strength[i] = scanner.nextInt();
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n - 2; i++) {
            for (int j = i + 1; j < n - 1; j++) {
                for (int k = j + 1; k < n; k++) {
                    long total = (long) strength[i] + strength[j] + strength[k];

                    if (total == target) {
                        result.append(i)
                              .append(" ")
                              .append(j)
                              .append(" ")
                              .append(k)
                              .append("\n");
                    }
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
2. Choose the first index `i`.
3. Choose the second index `j` strictly after `i`.
4. Choose the third index `k` strictly after `j`.
5. Calculate the sum of the three selected values using `long`.
6. If the sum equals the target, append the three indices.
7. Continue until every valid index triple has been examined.
8. Print all matching triples, or `-1` if none exist.

## Why the loop boundaries are different

The loops encode the rule:

\[
0 \le i < j < k < N
\]

- `i < n - 2`: the first index must leave room for two later positions.
- `j = i + 1`: the second index must be after the first.
- `j < n - 1`: the second index must leave room for a third position.
- `k = j + 1`: the third index must be after the second.
- `k < n`: the third index must remain inside the array.

These boundaries guarantee three distinct positions and one canonical order for every triple.

## Why values are not sorted

The required output is the original array's indices. Sorting would move values to different positions and would require carrying original indices along with the values.

The direct nested scan is the clearest way to preserve the original index meaning.

## Why use `long` for the total?

An `int` can hold each input value, but adding three large `int` values can exceed the `int` range.

Casting the first operand before addition makes the entire sum a `long` expression:

`(long) strength[i] + strength[j] + strength[k]`

Casting only after an `int` sum has already overflowed would not repair the result.

## Complexity analysis

The loops choose every increasing triple of distinct positions.

The number of such triples is:

\[
\binom{N}{3}=\frac{N(N-1)(N-2)}{6}
\]

Therefore:

- **Time complexity:** `O(N³)`.
- **Auxiliary space:** `O(1)` beyond the input array and output buffer.
- **Input storage:** `O(N)`.
- **Output storage:** `O(K)`, where `K` is the number of valid triples.

For `N = 400`, the maximum number of candidate triples is:

\[
\frac{400 \times 399 \times 398}{6}=10,586,800
\]

This is a deliberate, bounded exhaustive-search exercise.

## Correctness proof

**Every printed triple is valid.**

The loop boundaries guarantee `0 <= i < j < k < N`. A triple is appended only when the sum of the values at those positions equals the target. Therefore every printed triple satisfies all requirements.

**Every valid triple is printed.**

Take any valid triple `(a, b, c)`. By definition, `a < b < c`. The outer loop eventually chooses `i = a`. Its middle loop eventually chooses `j = b`, and the inner loop eventually chooses `k = c`. Since the triple is valid, the sum check succeeds and the triple is printed.

**No triple is printed more than once.**

The loops generate only increasing index triples. Every combination of three distinct positions has exactly one increasing ordering. Each loop index takes each permitted value once, so the same triple cannot be generated again.

## Why this exhaustive solution is appropriate

The task explicitly asks for every valid index triple, not just one triple or a count. The maximum input size is bounded at `400`, giving roughly 10.6 million candidate triples in the largest case.

This is suitable for learning triple enumeration. Later, a different requirement or larger constraint may justify sorting, two pointers, hashing, or pruning. The first responsibility is to understand the candidate space and the output contract.
