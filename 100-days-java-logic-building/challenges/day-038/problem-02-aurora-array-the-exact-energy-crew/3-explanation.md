# Deep Explanation — Aurora Array: The Exact-Energy Crew

## 1. Topic placement

This problem belongs to **Phase 4: Enumeration**, specifically **counting combinations under constraints with pruning**.

It builds on Day 37 permutations and the first Day 38 combination problem.

The new shift is important:

- We do not print the combinations.
- We count only combinations satisfying an exact-sum condition.
- We use mathematical bounds to avoid exploring impossible branches.

### Prerequisites

- Combinations and increasing indices.
- Recursion and backtracking.
- Sorting.
- Positive numbers and sums.
- Minimum and maximum bounds.
- Early termination and pruning.

## 2. First principles: the answer is a set, not an arrangement

Suppose the available energy ratings are:

`2, 4, 5, 6, 9`

The station needs exactly three modules whose sum is fifteen.

The valid selections are:

- `{2, 4, 9}`
- `{4, 5, 6}`

The selection `{2, 4, 9}` is not different from `{9, 2, 4}`. Order does not matter.

The problem asks for the number of valid combinations, so the answer is `2`.

## 3. Real-world analogy: assembling a battery pack

Imagine a device that must use exactly three battery modules and achieve a precise energy budget.

The engineer does not care which module is installed first. The engineer cares about:

- Which modules are selected.
- How many modules are selected.
- Whether their total energy matches the requirement.

The search process is therefore a combination search with a sum constraint.

## 4. Why use recursion?

At each step, the algorithm chooses the next selected module.

After choosing an element at index `i`, it continues from index `i + 1`.

This ensures:

- No module is selected twice.
- A selection is not counted in multiple orders.
- Every combination has one unique path.

The recursive state contains:

```text
startIndex
remaining
currentSum
```

These answer three questions:

- Where may the next choice begin?
- How many more modules must be selected?
- What is the sum of the modules already selected?

## 5. The first pruning rule: not enough elements remain

Suppose:

- `N = 6`
- `startIndex = 4`
- `remaining = 3`

Only two elements remain, but three are required.

No completion is possible.

The branch returns immediately.

This is a structural bound: there are not enough candidates to fill the selection.

## 6. The second pruning rule: minimum possible sum

All energy values are positive.

If the current sum is already large, even the smallest available values may push it above the target.

Suppose:

```text
Current sum = 8
Remaining selections = 2
Smallest available values = 5, 7
Target = 18
```

The minimum possible final sum is:

\[
8+5+7=20
\]

Since `20 > 18`, the branch cannot produce an exact match.

No need to explore it.

This is a lower-bound argument.

## 7. The third pruning rule: maximum possible sum

A branch may also be too small to ever reach the target.

Suppose:

```text
Current sum = 4
Remaining selections = 3
Three largest available values = 8, 9, 10
Target = 40
```

Even the largest possible completion gives:

\[
4+8+9+10=31
\]

Since `31 < 40`, the branch cannot reach the target.

This is an upper-bound argument.

The implementation uses a safe, possibly loose upper bound based on the largest values in the complete input array. Because it may include values that are no longer available, it can fail to prune some impossible branches. However, it cannot incorrectly prune a valid one.

## 8. Why positivity matters

The problem guarantees that every energy rating is positive.

This property makes two optimizations safe:

1. The current sum never decreases as more values are selected.
2. Once the sorted next value causes the sum to exceed the target, all later choices will also exceed it.

If negative values were allowed, these optimizations would need to be reconsidered. A later negative value could reduce a sum that is currently too large.

This is an important algorithm-design lesson:

**An optimization is valid only when its assumptions are guaranteed by the problem.**

## 9. Why the exact number of selections matters

A sum alone is not enough.

For example, if the target is fifteen, `{6, 9}` reaches the target but may not be valid when exactly three modules are required.

The recursion tracks `remaining` so that it counts only selections of the required size.

The base case is reached when `remaining == 0`. At that point, the algorithm checks whether the sum is exactly the target.

## 10. Why count rather than store combinations?

The output asks for one integer.

There is no reason to store every valid combination. The program increments a counter whenever a valid complete selection is found.

This reduces output storage to constant space beyond the search state.

It also introduces a useful distinction:

- Enumerating answers: store or print every answer.
- Counting answers: aggregate the number of valid complete candidates.

## 11. Complexity and search-space growth

Without pruning, the algorithm considers at most:

\[
\binom{N}{K}
\]

combinations.

For `N = 20`, the largest number of combinations occurs near `K = 10`:

\[
\binom{20}{10}=184756
\]

This is manageable for the given constraint.

Pruning can reduce the actual number of recursive states, but the worst-case search remains combinatorial.

## 12. Common mistakes

### Mistake 1: Count permutations

The same selected modules would be counted in multiple orders.

### Mistake 2: Forget the exact selection size

A matching sum with the wrong number of values is not a valid answer.

### Mistake 3: Prune using positivity when negative values are allowed

The proof depends on all values being positive.

### Mistake 4: Stop the loop after exceeding the target without sorting

The `break` is safe only because the values are sorted and positive.

### Mistake 5: Use an unsafe upper bound

A maximum bound must never be smaller than the true maximum achievable completion.

### Mistake 6: Count a partial selection

Only a complete selection of exactly `K` values can increase the answer.

### Mistake 7: Assume pruning changes the worst-case complexity

Pruning improves practical search in many cases, but the worst case can still explore all combinations.

## 13. Transferable lessons

This approach appears in:

- Selecting components under a capacity constraint.
- Choosing a team with a target combined score.
- Selecting transactions that reach a required total.
- Planning a group of tasks with a fixed resource budget.
- Searching for a subset with a required sum.
- Constraint-based configuration systems.

The reusable lens:

1. Define what makes a complete candidate valid.
2. Build candidates incrementally.
3. Track only the state needed to continue.
4. Find lower and upper bounds on possible completions.
5. Prune only when the bounds prove the target unreachable.
6. Count at complete valid states.

## 14. What to learn next

- Subset sum.
- Include-or-exclude recursion.
- Combinations with duplicate values.
- Branch and bound.
- Dynamic programming for counting subsets.
- Meet-in-the-middle search.
- Time-space trade-offs in combinatorial search.
