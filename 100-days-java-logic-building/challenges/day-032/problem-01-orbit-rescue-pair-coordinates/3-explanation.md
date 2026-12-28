# Deep Explanation — Orbit Rescue: Pair Coordinates

## 1. Where this topic fits

This problem belongs to **Phase 4: Enumeration**, specifically **nested enumeration**.

A normal range-enumeration problem visits one candidate at a time:

`0, 1, 2, 3, ...`

A pair-enumeration problem visits combinations of two positions:

`(0,1), (0,2), (0,3), ...`

The search object is no longer one array element. It is a pair of array positions. That change is why a second loop is required.

This problem also reinforces:

- Arrays and zero-based indexing.
- Conditions and equality checks.
- Integer arithmetic and overflow.
- Loop boundaries.
- Complexity analysis.

## 2. The real-world analogy: two people checking a rescue manifest

Imagine a rescue coordinator has a list of supply crates. Each crate has a unique position on the manifest.

The coordinator chooses one crate, then pairs it with every crate appearing later in the manifest. After finishing all partners for the first crate, the coordinator moves to the second crate and pairs it with every later crate.

The coordinator never pairs a crate with itself. The coordinator also does not repeat the same pair in reverse order.

That process is exactly the nested-loop structure:

- Outer loop: choose the first position.
- Inner loop: choose a later partner.

## 3. Define the search space before writing code

Suppose the array has four positions:

`[0, 1, 2, 3]`

All unordered pairs of distinct positions are:

`(0,1), (0,2), (0,3), (1,2), (1,3), (2,3)`

There are six pairs.

The pair `(1, 3)` and `(3, 1)` describe the same two physical positions. We need only one representation.

The rule:

\[
i < j
\]

is a canonical representation for an unordered pair. It means the smaller index always appears first.

This is not just a coding trick. It is a way of defining the search space so that each logical pair has exactly one representation.

## 4. Why two loops are the natural model

The outer loop selects `i`, the first position.

The inner loop selects `j`, the second position, from `i + 1` onward.

For `N = 5`, the work looks like this:

| Outer index `i` | Inner indices `j` inspected |
|---:|---|
| 0 | 1, 2, 3, 4 |
| 1 | 2, 3, 4 |
| 2 | 3, 4 |
| 3 | 4 |
| 4 | None |

The total number of pairs is:

\[
4+3+2+1=10
\]

More generally:

\[
(N-1)+(N-2)+\cdots+1
=\frac{N(N-1)}{2}
\]

The number of possible pairs grows quadratically with the number of elements.

## 5. Why `j = i + 1` is more than an optimization

There are two separate correctness rules:

1. The indices must differ.
2. The pair must not be repeated in reverse order.

Starting `j` at `i + 1` enforces both rules by construction.

Compare three possible inner-loop starts:

- `j = 0`: includes self-pairs and reverse duplicates.
- `j = i`: includes self-pairs.
- `j = i + 1`: includes only distinct pairs with the first index smaller.

A good loop boundary should encode the problem's meaning, not merely make the code run.

## 6. Position identity versus value equality

This is the most important subtlety in the problem.

Consider:

`mass = [4, 4, 4, 4]`

The values are equal, but the crates are four separate objects. Their positions identify them.

For target `8`, every pair of different positions is valid:

`(0,1), (0,2), (0,3), (1,2), (1,3), (2,3)`

There are six pairs.

If we treated equal values as duplicates and skipped them, we would lose valid physical selections.

Always ask: does the problem want unique **values**, unique **indices**, or unique **objects**? These are different contracts.

## 7. Dry-run the example

Input:

```text
6 10
2 8 4 6 5 5
```

The array is:

| Index | Mass |
|---:|---:|
| 0 | 2 |
| 1 | 8 |
| 2 | 4 |
| 3 | 6 |
| 4 | 5 |
| 5 | 5 |

The target is `10`.

The loop visits:

| `i` | `j` | Values | Sum | Match? |
|---:|---:|---|---:|---|
| 0 | 1 | 2 + 8 | 10 | Yes |
| 0 | 2 | 2 + 4 | 6 | No |
| 0 | 3 | 2 + 6 | 8 | No |
| 0 | 4 | 2 + 5 | 7 | No |
| 0 | 5 | 2 + 5 | 7 | No |
| 1 | 2 | 8 + 4 | 12 | No |
| 1 | 3 | 8 + 6 | 14 | No |
| 1 | 4 | 8 + 5 | 13 | No |
| 1 | 5 | 8 + 5 | 13 | No |
| 2 | 3 | 4 + 6 | 10 | Yes |
| 2 | 4 | 4 + 5 | 9 | No |
| 2 | 5 | 4 + 5 | 9 | No |
| 3 | 4 | 6 + 5 | 11 | No |
| 3 | 5 | 6 + 5 | 11 | No |
| 4 | 5 | 5 + 5 | 10 | Yes |

The valid index pairs are:

```text
0 1
2 3
4 5
```

Notice that the two crates with mass `5` are a valid pair because they occupy different positions.

## 8. Why this is quadratic

For `N` elements, there are `N choose 2` ways to choose two distinct positions:

\[
\binom{N}{2}=\frac{N(N-1)}{2}
\]

The expression grows proportionally to `N²`, so the time complexity is `O(N²)`.

The loops do not perform `N * N` iterations because the inner loop starts after the outer index. But both expressions have the same asymptotic growth.

For `N = 2,000`, the exact number of candidate pairs is `1,999,000`.

This is a useful reminder: nested loops do not automatically mean exactly `N²` operations. Their boundaries determine the actual count.

## 9. Common incorrect approaches

### Mistake 1: Start the inner loop at zero

This checks both `(i, j)` and `(j, i)`, and it checks `(i, i)`.

### Mistake 2: Start the inner loop at `i`

This avoids reverse pairs but still allows a position to pair with itself.

### Mistake 3: Stop after the first matching pair

The task asks for all valid pairs. Stopping early produces an incomplete answer.

### Mistake 4: Skip repeated values

That would be wrong because the output is based on index pairs. Equal masses at different positions represent different crates.

### Mistake 5: Sort the input

The output is defined by original zero-based positions and discovery order. Sorting changes the relationship between positions and values.

### Mistake 6: Add two integers before casting

`(long) (mass[i] + mass[j])` can overflow before the cast. Cast one operand first: `(long) mass[i] + mass[j]`.

### Mistake 7: Use `i <= j`

This includes self-pairs. The required relationship is strictly `i < j`.

## 10. When exhaustive pair enumeration is the right tool

Nested enumeration is appropriate when:

- Every valid pair must be reported.
- The input size is small or explicitly bounded.
- Duplicate values at different positions matter.
- A straightforward complete baseline is more important than a more complex optimization.

A hash-based solution can find a pair efficiently, but it is not automatically a replacement for a requirement to list every valid pair. The output contract determines which algorithms are appropriate.

## 11. Transferable lessons

The same structure appears in:

- Comparing every pair of users in a small review cohort.
- Checking every pair of time slots for a compatibility rule.
- Finding pairs of transactions whose amounts meet a target.
- Testing all pairs of vertices in a small graph.
- Comparing every pair of configuration options.
- Generating pairwise test cases.

The transferable reasoning is:

1. Decide what a candidate represents.
2. Decide whether order matters.
3. Define one canonical representation for each candidate.
4. Build loop boundaries that generate exactly that search space.
5. Apply the validity condition.
6. Count the candidates to understand the cost.

## 12. What to learn next

- Unique value-pair enumeration with duplicates in the input.
- Pair-sum search using a hash set.
- Sorting and two-pointer search.
- Three-element combinations and cubic search spaces.
- Pairwise testing and combinatorial test design.
