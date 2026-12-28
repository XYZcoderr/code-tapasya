# Deep Explanation — Sahara Water Ledger: The Three-Tank Ration Screen

## 1. Where this problem fits

This problem belongs to **Phase 4: Enumeration**, specifically triple enumeration with bounds and pruning.

It extends the direct three-loop scan by introducing:

- Sorting.
- Preserving original indices alongside values.
- A fixed element plus two pointers.
- Lower and upper bounds.
- Safe pruning.
- A distinction between search order and output order.

The central lesson is that an optimization is valid only when a proof shows that removed candidates cannot be answers.

## 2. Real-world analogy: planning a three-container water allocation

Imagine a logistics officer has many water containers with different usable volumes.

The officer needs three containers whose combined volume equals a target.

A direct method checks every possible group of three. A more efficient officer sorts the containers by volume.

For one fixed container:

- The smallest possible total comes from pairing it with the two smallest remaining containers.
- The largest possible total comes from pairing it with the two largest remaining containers.

If even the smallest possible total is too large, no group beginning with that container can work.

If even the largest possible total is too small, no group beginning with that container can work.

For the remaining possibilities, two pointers move inward based on whether the current sum is too small or too large.

This is mathematical pruning: eliminate a region of the search space only after proving that it cannot contain a solution.

## 3. Why preserve original indices?

The output asks for original positions, but sorting is useful for search.

If we sort values alone, we lose the relationship between a value and its original location.

Instead, each item stores both pieces of information:

```java
static class Item {
    int value;
    int originalIndex;
}
```

For example, original input:

`[8, 2, 7, 3]`

becomes sorted records:

| Sorted position | Value | Original index |
|---:|---:|---:|
| 0 | 2 | 1 |
| 1 | 3 | 3 |
| 2 | 7 | 2 |
| 3 | 8 | 0 |

The search can reason about values in sorted order, then report the original indices.

This technique is widely useful: attach identity metadata to an item before reordering it.

## 4. Fixed element plus two pointers

For a sorted array, fix one position `i`.

The remaining task is to find two positions `left` and `right` such that:

\[
items[i].value + items[left].value + items[right].value = T
\]

with:

\[
i < left < right
\]

The two pointers begin at the ends of the remaining interval:

- `left = i + 1`
- `right = N - 1`

The sum determines which pointer moves.

### If the sum is too small

The left pointer must move right to a larger value. Moving the right pointer left would make the sum smaller or equal, which cannot help.

### If the sum is too large

The right pointer must move left to a smaller value. Moving the left pointer right would make the sum larger or equal, which cannot help.

Because the values are sorted, every movement has a mathematical justification.

## 5. The lower bound for a fixed first value

For a fixed sorted position `i`, the smallest possible completion uses the next two positions:

\[
minimumSum = values[i] + values[i+1] + values[i+2]
\]

If:

\[
minimumSum > T
\]

then every triple beginning at `i` is too large.

What about later outer positions? Their fixed values are no smaller because the array is sorted. Their two smallest available values are also no smaller than the corresponding values for the current position.

Therefore, no later outer position can produce a valid triple either. The algorithm can break the outer loop.

This is stronger than skipping one fixed value: it proves that the entire remaining outer search is impossible.

## 6. The upper bound for a fixed first value

For a fixed `i`, the largest possible completion uses the two largest values:

\[
maximumSum = values[i] + values[N-2] + values[N-1]
\]

If:

\[
maximumSum < T
\]

then even the largest possible triple beginning at `i` is too small.

No triple beginning at this `i` can work. But a later fixed value may be larger, so the algorithm should continue to the next `i`, not break.

This difference is important:

- Lower bound too large: break the outer loop.
- Upper bound too small: skip this fixed value.

The direction of the proof determines the control-flow statement.

## 7. Why the two-pointer search is complete

Fix `i` and consider the remaining sorted values.

At any point, the candidate pair is `(left, right)`.

If the sum is too small, then for the current `left`, every pair `(left, r)` with `r < right` has a partner value no larger than the current partner. Its sum cannot be larger than the current sum. So none of those pairs can reach the target. Discard the current left position and advance it.

If the sum is too large, then for the current `right`, every pair `(l, right)` with `l > left` has a first partner value no smaller than the current one. Its sum cannot be smaller than the current sum. So none of those pairs can reach the target. Discard the current right position and move it left.

Each step removes only candidates that cannot work. The search ends when the pointers meet.

## 8. A subtle output-order requirement

The algorithm discovers triples in sorted-value order. The problem asks for original indices in increasing lexicographic order.

These are not the same order.

For example, sorted records may produce a value triple whose original indices are `(5, 1, 3)`.

The output must show:

`1 3 5`

The constructor normalizes the three original indices. After all answers are found, the list is sorted lexicographically.

This is a useful software-engineering separation:

- Internal order is chosen for efficient computation.
- External order is chosen to satisfy the interface contract.

## 9. Complexity: search work versus output work

The fixed-element loop runs `O(N)` times.

For each fixed element, the two pointers move inward at most `O(N)` times.

So the search is `O(N²)`.

However, the problem asks for every valid index triple. In an array where every value is zero and the target is zero, every choice of three positions is valid. The number of answers is:

\[
K = \binom{N}{3} = O(N^3)
\]

The implementation stores answers and sorts them by original indices, which costs `O(K log K)` in the worst case.

Therefore the total complexity, including answer ordering, is:

\[
O(N^2 + K\log K)
\]

The output itself can contain `O(N³)` triples. No algorithm can print all of them in less than time proportional to the amount of output it must write.

This is an important distinction when evaluating an optimization: reducing the time to discover candidates does not remove the cost of producing a large required result.

## 10. Common incorrect approaches

### Mistake 1: Sort values without preserving original indices

The search may find the right values but print positions that no longer refer to the original input.

### Mistake 2: Move the wrong pointer

When the sum is too small, move `left` right. When too large, move `right` left.

### Mistake 3: Use the lower-bound test to skip only one fixed value

If the smallest possible sum is already too large, all later fixed values are also too large. The outer loop can stop.

### Mistake 4: Use the upper-bound test to break the outer loop

A later fixed value can be larger and may reach the target. Skip only the current fixed value.

### Mistake 5: Prune using an unproven bound

A pruning rule must establish that no completion can work. A heuristic guess can silently lose valid answers.

### Mistake 7: Forget to normalize original indices

The sorted search order does not guarantee that original indices are increasing.

### Mistake 8: Forget the final lexicographic sort

The output contract specifies ordering by original indices, not by sorted values.

### Mistake 9: Claim the complete program is always `O(N²)`

The search is `O(N²)`, but storing and sorting all matching answers can cost more when the output is very large.

## 11. Transferable lessons

This pattern appears in:

- Triplet matching in financial settlement data.
- Three-resource allocation.
- Geometry and triangle search.
- Constraint solvers.
- Search engines that use sorted bounds.
- Database query plans that eliminate impossible ranges.
- Scheduling systems that use lower and upper feasibility limits.

The general method is:

1. Preserve identity before sorting.
2. Sort to expose monotonic structure.
3. Fix one dimension.
4. Bound what the remaining dimensions can achieve.
5. Prune only when a proof establishes impossibility.
6. Use pointer movement that follows the direction of the error.
7. Convert internal results into the required output representation.

## 12. What to learn next

- Standard three-sum with unique value triples.
- Two-pointer invariants.
- Binary search over sorted ranges.
- Four-sum and meet-in-the-middle.
- Branch-and-bound.
- Output-sensitive complexity.
