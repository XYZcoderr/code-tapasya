# Deep Explanation — Coral Reef Rescue: The Supply Capsule Combinations

## 1. Topic placement

This problem belongs to **Phase 4: Enumeration**, specifically **search with pruning**.

It extends combinations by allowing unlimited reuse of each candidate value.

The key new ideas are:

- A partial candidate represents work in progress.
- A partial candidate can sometimes be proven impossible to complete.
- When impossibility is certain, the algorithm should stop exploring that branch.
- A canonical ordering prevents duplicate combinations.

### Prerequisites

- Loops and nested loops.
- Arrays and sorting.
- Recursion and backtracking.
- Combinations from Day 38.
- Positive integer sums.
- The difference between choosing an element once and reusing it.

## 2. First principles: what is the search space?

Available values:

```text
2, 3, 5
```

Target:

```text
7
```

We need to build a collection of values whose sum is seven.

Some candidates are:

```text
2
2 + 2
2 + 2 + 2
2 + 2 + 2 + 2
2 + 2 + 3
2 + 3 + 3
2 + 5
3 + 5
5 + 5
```

Only two are valid:

```text
2 + 2 + 3
2 + 5
```

The algorithm explores candidates incrementally rather than constructing every possible sequence of arbitrary length.

## 3. Real-world analogy: loading a rescue capsule

Imagine a capsule that needs exactly seven units of energy.

The dock has cartridges of energy two, three, and five. There are unlimited cartridges of each type.

The engineer adds one cartridge at a time.

- Current energy is zero.
- Add a cartridge worth two.
- Current energy becomes two.
- Add another two.
- Current energy becomes four.
- Add five now: total becomes nine.

The branch is impossible. Every additional cartridge has positive energy, so the total can only increase.

The correct response is not to keep trying more cartridges. It is to abandon this branch immediately.

That is pruning.

## 4. The meaning of a search state

The recursive function receives:

```java
generate(startIndex, currentSum, combination);
```

These parameters describe the current search state.

- `startIndex`: the earliest candidate that may be selected next.
- `currentSum`: the sum accumulated so far.
- `combination`: the selected values along this path.

A recursive state is a snapshot of one partial solution.

The algorithm explores several states, but only complete states with the exact target are answers.

## 5. Why sorting matters

Sorting gives:

```text
[2, 3, 5]
```

Now, once a candidate makes the sum too large, every later candidate is at least as large.

Suppose:

```text
currentSum = 4
target = 7
```

Trying candidate `5` gives:

```text
4 + 5 = 9
```

The target is already exceeded.

The next candidate cannot be smaller than five. Therefore, there is no reason to continue the loop.

Sorting turns a local observation into a safe early termination rule.

## 6. Why the search uses a non-decreasing order

A combination does not care about selection order.

The multiset:

```text
2, 2, 3
```

has many possible arrangements, but all represent the same answer.

The algorithm prevents these duplicates by never moving to an earlier candidate index.

After selecting index `i`, the next selection begins at index `i` or later.

This is a canonical construction rule.

It does not remove any distinct combination. It removes only different arrangements of the same combination.

## 7. Why the recursive index stays at i

This problem allows unlimited reuse.

For example, the valid combination:

```text
2 2 3
```

requires choosing the value two more than once.

If recursion moved to `i + 1` after selecting two, the algorithm would never be allowed to choose two again.

Therefore:

```java
generate(i, nextSum, combination);
```

is intentional.

Compare the rules:

| Problem rule | Recursive next index |
|---|---|
| Each input element can be used once | `i + 1` |
| Current value can be reused | `i` |

The recursive index is not a coding detail. It expresses the business rule.

## 8. The pruning proof

The algorithm uses the rule:

```java
if (nextSum > target) {
    break;
}
```

This is safe because two assumptions hold:

1. Every candidate is positive.
2. Candidates are sorted in ascending order.

Suppose the target is seven, the current sum is four, and the next candidate is five.

The new sum is nine.

Every later candidate is at least five. Adding any of them makes the sum at least nine.

Therefore, no candidate at this level can lead to a valid answer.

The entire remaining loop can be skipped.

This is stronger than merely skipping one candidate.

## 9. Pruning versus rejecting one candidate

There are two different actions:

- `continue`: reject this candidate, then inspect the next candidate.
- `break`: reject this candidate and all later candidates.

A `break` is justified only when the ordering and mathematical properties prove that later candidates cannot work either.

This distinction appears in many search algorithms.

## 10. Backtracking: make, explore, undo

The algorithm temporarily appends a candidate to the current combination.

It then recursively explores all valid continuations.

After returning, it restores the previous state:

```java
int previousLength = combination.length();

// Append the current choice.
// Explore recursively.

combination.setLength(previousLength);
```

This is backtracking.

The same mutable buffer is reused for different branches. Without restoring it, values from an earlier branch would leak into later combinations.

## 11. Search tree intuition

For target seven and values `[2, 3, 5]`, the root starts at sum zero.

```text
                         0
                    /    |    \
                   2     3     5
                  / \    |
                 4   5   6
                / \  |   |
               6   7  7   9
                   valid valid
```

The drawing is conceptual: the implementation enforces non-decreasing choices, and branches exceeding seven are cut off.

The valid paths correspond to:

- `2 -> 2 -> 3`
- `2 -> 5`

## 12. Why pruning matters

Without pruning, a search may continue exploring candidates that are already impossible.

Pruning reduces wasted work by using facts about the problem before exploring deeper states.

This idea is used in:

- Scheduling.
- Route planning.
- Puzzle solving.
- Configuration search.
- Resource allocation.
- Constraint satisfaction.
- Game-tree search.

## 13. Common mistakes

### Mistake 1: Use `i + 1` when reuse is allowed

This prevents repeated use of a value and changes the problem.

### Mistake 2: Start every recursive call at zero

This generates order-based duplicates.

### Mistake 3: Use `break` without sorting

A later value might be smaller, so the proof would fail.

### Mistake 4: Use overshoot pruning with negative values

A later negative value could bring the sum back down.

### Mistake 5: Forget to undo the current choice

This corrupts the state shared by sibling branches.

### Mistake 6: Continue after reaching the target

Because all values are positive, adding another value would exceed the target. The current combination should be recorded and the branch should return.

### Mistake 7: Confuse pruning with optimization of the entire algorithm

Pruning may reduce explored states, but the worst-case search can still be large.

## 14. Transferable lessons

When designing a search:

1. Define the partial state.
2. Define what makes a complete answer valid.
3. Identify properties that can prove a branch impossible.
4. Prove each pruning rule before implementing it.
5. Preserve one canonical representation for unordered answers.
6. Undo temporary state before exploring another branch.

The most important lesson is:

**Do not explore a branch merely because it exists. Explore it only while it remains possible for that branch to produce a valid answer.**

## 15. What to learn next

- Combination sum with each value usable once.
- Combination sum with duplicate candidate values.
- Lower-bound and upper-bound pruning.
- Branch and bound.
- Subset sum.
- Dynamic programming for target sum.
- Search with negative numbers.
