# Deep Explanation — Tidepool Atlas: The Specimen Selection

## 1. Topic placement

This problem belongs to **Phase 4: Enumeration**, specifically **combinations**.

A combination is a selection of elements in which order does not matter.

This is the conceptual counterpart to permutations:

- Permutation: arrange selected elements; order matters.
- Combination: select elements; order does not matter.

### Prerequisites

- Arrays and sorting.
- Loops and conditions.
- Recursive function calls.
- Increasing indices.
- Basic factorials.
- Understanding of the Day 37 permutation problems.

## 2. First principles: selection versus arrangement

Suppose the available samples are:

`10, 20, 30`

The curator must select two.

The possible selections are:

- `{10, 20}`
- `{10, 30}`
- `{20, 30}`

There are three selections.

If order mattered, the arrangements would be:

- `10 20`
- `20 10`
- `10 30`
- `30 10`
- `20 30`
- `30 20`

There are six arrangements.

The difference is not the available values. The difference is what the problem considers a distinct answer.

A combination treats the selected set as the answer. A permutation treats the order as part of the answer.

## 3. Real-world analogy: selecting a scientific exhibit

Imagine choosing three specimens from a collection of ten for a museum exhibit.

The exhibit contains the same three specimens whether the curator picks them in the order A, B, C or C, A, B.

The selection is identical.

This is why combinations are appropriate for:

- Selecting team members.
- Choosing ingredients.
- Selecting sensors for a deployment.
- Choosing a subset of test cases.
- Selecting a group of database replicas.
- Choosing a set of features for an experiment.

## 4. How many combinations exist?

When choosing `K` elements from `N` distinct elements, the number of combinations is:

\[
\binom{N}{K}=\frac{N!}{K!(N-K)!}
\]

Why divide by `K!`?

Imagine temporarily treating each selection as an arrangement. Every group of `K` selected elements can be arranged in `K!` different orders. But all those orders represent the same combination.

Therefore, divide the number of arrangements by `K!`.

For example:

\[
\binom{4}{2}=\frac{4!}{2!\,2!}=6
\]

## 5. The central implementation idea: increasing indices

After sorting, suppose the values are:

```text
[10, 20, 30, 40]
```

A combination can be represented by selected indices.

For example:

```text
[0, 2] means [10, 30]
[1, 3] means [20, 40]
```

The algorithm always chooses indices in strictly increasing order.

If it chooses index `1`, its next choice must be from index `2` onward.

This avoids generating the same selection in a different order.

For example, the selection `{10, 30}` has only one index representation:

```text
0, 2
```

The sequence `2, 0` is never explored.

## 6. Build a selection incrementally

The program maintains:

```java
int[] selection = new int[k];
```

For `K = 3`, the array gradually becomes:

```text
[_, _, _]
[10, _, _]
[10, 20, _]
[10, 20, 30]
```

When the array contains exactly three selected values, one combination is complete.

The variable `selectedCount` indicates how many positions have already been filled.

The variable `startIndex` indicates the earliest input index that can be selected next.

These two variables describe the state of the search.

## 7. Why recursion uses `i + 1`

Suppose the current loop selects index `i`.

The next recursive call is:

```java
generate(i + 1, selectedCount + 1);
```

This has two meanings:

1. The selected count increases by one.
2. The next choice must occur after the current index.

The second rule guarantees that no selected index is repeated and that the selected indices remain increasing.

This is the most important difference between a straightforward permutation generator and a combination generator.

## 8. The base case

The base case is:

```java
if (selectedCount == k)
```

It means exactly `K` values have been selected.

At this point, the current selection is complete. The program prints it and returns.

The base case does not need to check whether all input values were used. A combination intentionally uses only a subset.

## 9. Why sorting is useful

Sorting the input gives a predictable order.

For input:

```text
8 2 7 5
```

the sorted values are:

```text
2 5 7 8
```

The recursive traversal then produces:

```text
2 5 7
2 5 8
2 7 8
5 7 8
```

The combinations are already in lexicographic order.

Sorting is not part of the mathematical definition of a combination. It is an implementation choice that makes ordered output straightforward.

## 10. Understanding the loop bound

The algorithm computes:

```java
int remainingNeeded = k - selectedCount;
int lastPossibleIndex = values.length - remainingNeeded;
```

Why?

Suppose there are six input values, and the algorithm still needs three values.

The next selected index cannot be `4` or `5`, because fewer than three values would remain after those positions.

If the next index is `3`, the remaining indices `4` and `5` provide exactly two more values. Together with the choice at index `3`, that completes the required three.

This bound avoids exploring choices that cannot possibly lead to a complete combination.

## 11. Combination growth

The number of combinations is not generally factorial. It is a binomial coefficient.

For example:

| N | K | Number of combinations |
|---:|---:|---:|
| 5 | 1 | 5 |
| 5 | 2 | 10 |
| 5 | 3 | 10 |
| 5 | 4 | 5 |
| 5 | 5 | 1 |
| 8 | 2 | 28 |
| 8 | 4 | 70 |
| 10 | 5 | 252 |

A useful symmetry is:

\[
\binom{N}{K}=\binom{N}{N-K}
\]

Choosing three elements to include is equivalent to choosing the other `N - 3` elements to exclude.

## 12. Common mistakes

### Mistake 1: Generate permutations instead of combinations

This produces duplicates such as `10 20` and `20 10`.

### Mistake 2: Restart every recursive call from index zero

That allows previously selected values to be selected again and creates repeated orderings.

### Mistake 3: Use `i` instead of `i + 1`

The same input position may be selected repeatedly.

### Mistake 4: Forget to sort when ordered output is required

The generated output may be valid but not lexicographically ordered.

### Mistake 5: Use the wrong base case

A combination is complete after `K` selected elements, not after all `N` input elements have been visited.

### Mistake 6: Forget the empty combination

There is exactly one way to select zero elements: select nothing.

### Mistake 7: Confuse the number of answers with execution time

If each answer has `K` values, writing all answers requires time proportional to `K` times the number of combinations.

## 13. Transferable lessons

The increasing-index technique is useful whenever order does not matter.

Examples:

- Selecting a fixed-size team.
- Choosing a subset of servers.
- Selecting a set of test cases.
- Choosing a group of features.
- Selecting ingredients for a recipe.
- Enumerating subsets of a small collection.

The reusable lens:

1. Decide whether order is meaningful.
2. If order is not meaningful, establish one canonical order.
3. Generate only increasing index sequences.
4. Stop when the required selection size is reached.
5. Estimate the number of combinations before enumerating them.

## 14. What to learn next

- Combinations with sum constraints.
- Count combinations without printing them.
- Combinations with repeated values.
- Subset generation.
- Include-or-exclude recursion.
- Search pruning using lower and upper bounds.
- Dynamic programming for counting selections.
