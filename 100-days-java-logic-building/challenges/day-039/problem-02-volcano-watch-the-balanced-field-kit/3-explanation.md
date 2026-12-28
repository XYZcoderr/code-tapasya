# Deep Explanation — Volcano Watch: The Balanced Field Kit

## 1. Topic placement

This problem belongs to **Phase 4: Enumeration**, specifically **search with pruning using lower and upper bounds**.

It builds on combination generation, but the search space is structured as a sequence of categories.

The new insight is that a partial selection can be evaluated using the best and worst possible contribution of the categories that remain.

### Prerequisites

- Arrays and nested arrays.
- Sorting.
- Recursion.
- Combination generation.
- Running totals.
- Minimum and maximum values.
- Lower and upper bounds.
- Safe pruning.

## 2. First principles: one decision per category

Suppose there are three categories:

```text
Category 1: 2, 5
Category 2: 3, 6, 8
Category 3: 4, 7
```

A complete field kit must choose:

- One value from category one.
- One value from category two.
- One value from category three.

A candidate such as:

```text
2, 6
```

is not complete because category three has not been selected.

The algorithm must process categories in order and reach the final category before it can print a complete selection.

## 3. Real-world analogy: aircraft payload planning

An aircraft must carry one communication device, one protective shield, and one power module.

Each category has several models with different weights.

The payload target is exact.

Once the aircraft planner has selected some equipment, it can ask:

- What is the lightest possible weight of all equipment still missing?
- What is the heaviest possible weight of all equipment still missing?

If the target is outside that range, the partial kit can never work.

This is a practical lower-bound and upper-bound argument.

## 4. State representation

The recursive method receives:

```java
search(categoryIndex, currentSum);
```

- `categoryIndex` identifies the next category to process.
- `currentSum` is the weight of the items already selected.

The selection array stores the chosen model for every processed category.

Unlike a permutation or unrestricted combination search, the next decision is determined by the next category.

## 5. Calculate the minimum remaining contribution

For each category, sort the model weights.

The smallest weight is the minimum possible contribution from that category.

For example:

```text
Category 1: 2, 5
Category 2: 3, 6, 8
Category 3: 4, 7
```

The minimum contribution from all three categories is:

\[
2+3+4=9
\]

If the current sum is zero, no complete field kit can weigh less than nine.

## 6. Calculate the maximum remaining contribution

The largest weight in each category is its maximum possible contribution.

For the same example:

\[
5+8+7=20
\]

No complete field kit can weigh more than twenty.

Therefore, at the root, any target outside `[9, 20]` is impossible.

## 7. Precompute suffix bounds

The solution creates two arrays:

```java
minimumRemaining
maximumRemaining
```

The entry at index `i` represents the minimum or maximum contribution from categories `i` through the last category.

For example:

```text
minimumRemaining[0] = 2 + 3 + 4 = 9
minimumRemaining[1] = 3 + 4 = 7
minimumRemaining[2] = 4
minimumRemaining[3] = 0
```

The final zero means no categories remain.

The arrays are calculated from right to left:

```java
for (int i = categoryCount - 1; i >= 0; i--) {
    minimumRemaining[i] = minimumRemaining[i + 1] + categories[i][0];
    maximumRemaining[i] = maximumRemaining[i + 1]
            + categories[i][categories[i].length - 1];
}
```

This is a suffix calculation: each position summarizes the current category and everything after it.

## 8. The pruning interval

At a recursive state, the smallest possible final total is:

\[
currentSum + minimumRemaining[categoryIndex]
\]

The largest possible final total is:

\[
currentSum + maximumRemaining[categoryIndex]
\]

The target must lie inside this interval.

If:

\[
minimumTotal > T
\]

then every completion is too heavy.

If:

\[
maximumTotal < T
\]

then every completion is too light.

In either case, the branch can return immediately.

## 9. Why these bounds are safe

The lower bound assumes that every remaining category contributes its lightest item.

No valid completion can be lighter than that.

The upper bound assumes that every remaining category contributes its heaviest item.

No valid completion can be heavier than that.

The bounds may include totals that cannot actually be formed because the choices across categories are discrete. That is acceptable.

A safe bound may be loose. A loose bound explores extra states. An unsafe bound may discard a valid answer.

Correctness must come before pruning strength.

## 10. Search tree intuition

For the example categories, the first choice is either two or five.

For each first choice, the algorithm considers every model in category two, then every model in category three.

At every partial state, it checks whether the remaining categories can still reach the target.

This is a tree of decisions:

```text
Category 1
   |
   +-- choose 2
   |      |
   |      +-- choose category 2 model
   |               |
   |               +-- choose category 3 model
   |
   +-- choose 5
          |
          +-- choose category 2 model
                   |
                   +-- choose category 3 model
```

A branch is cut off whenever its possible final totals cannot contain the target.

## 11. Complexity

Without pruning, the number of complete selections is the product of the category sizes.

For category sizes:

```text
2, 3, 2
```

the number of complete selections is:

\[
2 \times 3 \times 2 = 12
\]

With eight categories and six models each, the full search could contain:

\[
6^8=1,679,616
\]

complete selections.

The lower and upper bounds can reject many partial branches before they reach the final category.

However, in the worst case, every branch may remain feasible until completion. The worst-case search is still exponential.

## 12. Common mistakes

### Mistake 1: Use only the current sum

A partial sum below the target does not prove that the target is reachable.

### Mistake 2: Forget remaining categories

The bound must describe only categories that have not yet been selected.

### Mistake 3: Calculate the minimum using a category already processed

That double-counts an already selected contribution.

### Mistake 4: Use the largest remaining value only once

Exactly one item must be selected from every remaining category. The maximum is the sum of each remaining category's maximum.

### Mistake 5: Prune when the target is outside an incorrectly calculated interval

Every bound must be derived from the actual remaining choices.

### Mistake 6: Assume every value in the interval is achievable

The interval is only a necessary condition, not a guarantee.

### Mistake 7: Sort all categories together

Sorting must preserve category membership. Each category is sorted independently.

## 13. Transferable lessons

The lower-bound and upper-bound technique is useful in:

- Resource allocation.
- Scheduling tasks with duration ranges.
- Choosing equipment under payload constraints.
- Selecting service tiers under cost limits.
- Planning production with minimum and maximum capacities.
- Constraint satisfaction systems.
- Branch-and-bound optimization.

The reusable lens:

1. Divide the problem into decisions.
2. Identify the remaining decisions.
3. Calculate the smallest possible remaining contribution.
4. Calculate the largest possible remaining contribution.
5. Reject a branch only when the target is outside the achievable interval.
6. Keep the bounds conservative enough to preserve correctness.

## 14. What to learn next

- Branch and bound.
- Search ordering heuristics.
- Stronger bounds for constraint search.
- Subset sum.
- Dynamic programming.
- Meet-in-the-middle.
- Constraint satisfaction problems.
