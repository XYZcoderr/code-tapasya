# Deep Explanation — Museum Vault: The Non-Neighboring Code

## 1. Topic placement

This problem belongs to **Phase 4: Enumeration**, specifically **permutations with positional constraints and pruning**.

It extends the first Day 37 problem. Instead of printing every permutation, it counts only permutations satisfying an adjacency rule.

Prerequisites:

- Permutations.
- Recursion and backtracking.
- Arrays and boolean state.
- Absolute difference.
- Conditions and early rejection.
- Understanding of partial and complete candidates.

## 2. First principles: permutations plus a rule

A permutation is an arrangement of all input elements where order matters.

This problem adds a rule about neighboring positions:

\[
|digit[i]-digit[i+1]|\ne1
\]

The absolute difference is used because the order of the pair does not change whether it is forbidden.

For example:

- `2` next to `3` is forbidden.
- `3` next to `2` is also forbidden.
- `2` next to `4` is allowed.
- `2` next to `5` is allowed.

The rule is local: it applies only to consecutive positions.

## 3. Real-world analogy: museum display panels

Imagine the museum has a row of display panels, each assigned one unique digit label.

The museum wants to avoid placing labels whose values differ by one next to each other.

When a new panel is assigned, the engineer needs to inspect only the panel immediately before it. Earlier neighboring pairs have already been checked.

This is exactly how the recursive generator validates a partial arrangement.

## 4. Why a partial sequence is useful

Suppose the digits are `{1, 2, 4}`.

The algorithm may begin by choosing `1`.

At the next position:

- Choosing `2` is forbidden because `|1 - 2| = 1`.
- Choosing `4` is allowed because `|1 - 4| = 3`.

The branch beginning with `1, 2` is rejected immediately.

There is no reason to decide the final digit after this violation. No future choice can change the fact that the first two positions are invalid.

This is the central reason constrained permutation generation can use pruning.

## 5. Why checking adjacent positions is sufficient

A complete sequence of length `N` has exactly `N - 1` adjacent pairs.

When the algorithm places the digit at position `i`, it creates exactly one new pair: positions `i - 1` and `i`.

All earlier pairs were checked at earlier recursive steps.

Therefore, if every new pair passes the rule, every adjacent pair in the completed sequence passes the rule.

Checking all earlier positions would be unnecessary and would accidentally impose a stronger condition.

## 6. The recursive state

The method is:

```java
generate(position, previousDigit)
```

It needs two pieces of information:

- `position`: which slot is being filled next.
- `previousDigit`: the value at the previous slot.

The `used` array is shared state that records which input digits are already selected.

The recursion is therefore exploring a tree of partial sequences.

## 7. The base case means one valid arrangement is complete

When:

```java
position == digits.length
```

every position has been filled.

Because every selection was checked before recursion, all adjacency restrictions have passed.

The method increments the count and returns.

It does not need to store the complete sequence because the output asks only for the number of valid arrangements.

## 8. Why pruning is logically safe

Suppose the partial sequence is:

```text
1, 2
```

The pair is invalid because:

\[
|1-2|=1
\]

Could appending another digit make this pair valid?

No. The values at those two positions never change.

Therefore the branch can be discarded permanently.

A pruning rule is safe when a partial candidate has already violated a condition that no future decision can repair.

This principle is used in:

- Backtracking.
- Constraint satisfaction.
- Puzzle solving.
- Scheduling.
- Search optimization.
- Game-tree exploration.

## 9. Detailed example: digits 1, 2, 4

All permutations are:

| Permutation | Adjacent differences | Valid? |
|---|---|---|
| 124 | 1, 2 | No |
| 142 | 3, 2 | Yes |
| 214 | 1, 2 | No |
| 241 | 2, 3 | Yes |
| 412 | 3, 1 | No |
| 421 | 2, 1 | No |

Only `142` and `241` are valid.

The output is:

```text
2
```

The algorithm does not need to print these sequences. It increments a counter when each valid leaf is reached.

## 10. Why absolute difference matters

The expression:

```java
Math.abs(currentDigit - previousDigit) == 1
```

treats both directions identically.

Without absolute value, checking only:

```java
currentDigit - previousDigit == 1
```

would reject `2, 3` but incorrectly allow `3, 2`.

The word *difference* in a symmetric distance rule usually requires absolute difference. Read the problem statement carefully before choosing an arithmetic expression.

## 11. Complexity analysis

Without pruning, there are `N!` permutations.

The recursion may try up to `N` choices at each state, so a conservative worst-case bound is:

\[
O(N\times N!)
\]

The adjacency check is constant time.

The recursion depth and used array each require `O(N)` space.

The algorithm stores only the count, so it does not require factorial output storage.

## 12. Common mistakes

### Mistake 1: Compare with every previous digit

The rule concerns adjacent positions, not all pairs of positions.

### Mistake 2: Forget absolute value

Both ascending and descending consecutive pairs are forbidden.

### Mistake 3: Count a partial sequence

Only a sequence containing all input digits is a complete permutation.

### Mistake 4: Prune after a condition that future choices could repair

A branch should be pruned only when the violation is permanent.

### Mistake 5: Count invalid leaves and subtract later

Rejecting invalid branches as soon as they appear is simpler and avoids unnecessary work.

### Mistake 6: Treat reversed arrangements as identical

Order matters. `142` and `241` are different permutations.

### Mistake 7: Store all valid sequences

The task asks only for the count. A counter is sufficient.

## 13. Transferable lessons

This pattern appears in:

- Arranging tasks with incompatible neighbors.
- Scheduling people who cannot work consecutive shifts.
- Creating sequences with transition restrictions.
- Generating valid test execution orders.
- Searching configurations with local compatibility rules.
- Constraint-based code generation.

The reusable process is:

1. Build a candidate incrementally.
2. Identify which new constraints are created by the latest choice.
3. Check those constraints immediately.
4. Prune a branch only when its violation cannot be repaired.
5. Count or emit only complete valid candidates.

## 14. What to learn next

- Permutations with repeated values.
- More than one positional restriction.
- Combinations, where order does not matter.
- Backtracking with stronger pruning.
- Counting valid arrangements using dynamic programming.
- Constraint satisfaction and search trees.
