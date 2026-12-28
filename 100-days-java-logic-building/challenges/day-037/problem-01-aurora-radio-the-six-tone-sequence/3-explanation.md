# Deep Explanation — Aurora Radio: The Six-Tone Sequence

## 1. Topic placement

This problem belongs to **Phase 4: Enumeration**, specifically **permutation generation**.

A permutation is an arrangement of a collection in which order matters.

Prerequisites:

- Arrays and array traversal.
- Loops and conditions.
- Functions and method calls.
- Understanding of recursion.
- Boolean state tracking.
- Factorials and basic counting.
- Nested enumeration from earlier days.

The key new idea is that the program builds an answer one position at a time, then returns to earlier decisions to explore alternatives.

## 2. First principles: what makes a permutation?

Suppose the digits are:

`2, 5, 8`

A permutation uses every digit exactly once, but changes the order.

The possible arrangements are:

- `258`
- `285`
- `528`
- `582`
- `825`
- `852`

Order matters because `258` and `285` are different sequences.

Compare this with a combination:

- The selection `{2, 5, 8}` is the same collection regardless of order.
- The arrangement `258` differs from `285`.

This distinction becomes central in the next day's combination problems.

## 3. Real-world analogy: assigning performers to stages

Imagine three performers who must occupy three distinct stage positions.

Each position receives exactly one performer. The arrangement changes when two performers exchange positions.

For three performers:

- Position one has three choices.
- Position two has two remaining choices.
- Position three has one remaining choice.

Total arrangements:

\[
3\times2\times1=6
\]

The radio sequence generator makes the same kind of assignment, except the performers are digits and the positions are sequence slots.

## 4. Why the number of permutations is N factorial

For `N` distinct items:

- First position: `N` choices.
- Second position: `N - 1` choices.
- Third position: `N - 2` choices.
- Continue until one choice remains.

Therefore:

\[
N!=N\times(N-1)\times\cdots\times2\times1
\]

Examples:

| N | Number of permutations |
|---:|---:|
| 1 | 1 |
| 2 | 2 |
| 3 | 6 |
| 4 | 24 |
| 5 | 120 |
| 6 | 720 |
| 7 | 5,040 |
| 8 | 40,320 |

The number grows very quickly. This is why the input size is small.

## 5. Build a partial sequence

The program maintains an array:

```java
int[] sequence = new int[n];
```

At the beginning, no position is filled.

For `N = 3`, the array may gradually become:

```text
[_, _, _]
[2, _, _]
[2, 5, _]
[2, 5, 8]
```

Once all positions are filled, one complete permutation exists.

The variable `position` tells the method which slot must be filled next.

## 6. Track which digits are already used

The program also maintains:

```java
boolean[] used = new boolean[n];
```

Suppose the sorted digits are:

```text
[2, 5, 8]
```

If the current partial sequence is:

```text
[2, 5, _]
```

then the used flags are:

```text
[true, true, false]
```

The digit `8` is still available, while `2` and `5` cannot be selected again.

The `used` array is indexed by the position in the sorted input array, not by the digit itself.

## 7. The recursive decision

At each position, the algorithm asks:

> Which unused digit should occupy this position?

It tries every available choice.

For the first position, the choices are `2`, `5`, and `8`.

If it chooses `2`, it recursively fills the next position using only `5` and `8`.

After exploring every sequence beginning with `2`, it returns and tries `5` as the first digit.

Then it tries `8`.

This systematic branching is what generates every permutation.

## 8. Why backtracking is necessary

Consider this sequence of operations:

1. Choose `2`.
2. Mark `2` as used.
3. Explore every continuation beginning with `2`.
4. Return from that exploration.
5. Unmark `2`.
6. Try another first-position choice.

If the program does not unmark `2`, it cannot correctly explore branches where `2` appears in a later position.

Backtracking means:

- Make a choice.
- Explore its consequences.
- Undo the choice.
- Try another choice.

It is not merely recursion. The restoration of state is what allows sibling branches to explore different possibilities correctly.

## 9. The base case

The recursive method stops when:

```java
if (position == digits.length)
```

Every position has been filled.

At that point, the program writes the complete sequence and returns to the previous decision point.

A base case is essential because it tells recursion when a solution is complete.

## 10. Why sorting creates lexicographic order

Suppose the input is:

```text
3
8 2 5
```

After sorting:

```text
2 5 8
```

The recursion explores all sequences beginning with `2` before those beginning with `5`, and all sequences beginning with `5` before those beginning with `8`.

Within the group beginning with `2`, it explores the second digit in ascending order.

This is exactly lexicographic ordering.

Sorting the input is not required to generate permutations in general. It is used here because the problem explicitly requires ordered output.

## 11. Detailed decision tree

For digits `2, 5, 8`:

```text
                         Start
                       /   |   \
                      2    5    8
                    / \   / \   / \
                   5   8 2   8 2   5
                   |   | |   | |   |
                   8   5 8   2 5   2
```

The leaves are:

```text
258
285
528
582
825
852
```

Each root-to-leaf path represents one complete permutation.

## 12. Complexity analysis

There are `N!` complete permutations.

Each output sequence contains `N` digits, so writing all results requires:

\[
O(N\times N!)
\]

time.

The current sequence, used flags, and recursion stack each require space proportional to `N`.

The `StringBuilder` stores all output, which requires `O(N × N!)` space. This output storage is separate from the auxiliary working space.

## 13. Common mistakes

### Mistake 1: Do not mark a digit as used

The same digit may appear more than once in one permutation.

### Mistake 2: Mark a digit but never unmark it

The search state leaks into sibling branches, causing missing permutations.

### Mistake 3: Print when only some positions are filled

A permutation is complete only when all `N` positions are assigned.

### Mistake 4: Forget that order matters

`258` and `285` are different permutations.

### Mistake 5: Treat a sequence beginning with zero as invalid

The task explicitly defines outputs as sequences, not ordinary integers.

### Mistake 6: Ignore output ordering

The input must be sorted before recursive generation to obtain lexicographic output using this traversal.

### Mistake 7: Use a set to hide duplicates

The input digits are already distinct. The correct solution should prevent duplicate generation through its choices, not generate duplicates and remove them afterward.

## 14. Transferable lessons

Permutation generation appears in:

- Scheduling people into ordered slots.
- Generating test execution orders.
- Exploring possible task sequences.
- Trying small password or code arrangements.
- Ordering operations in a workflow.
- Exhaustive search over small distinct collections.

The reusable lens is:

1. Build the answer incrementally.
2. Track which choices remain available.
3. Make one choice at a time.
4. Recognize a complete answer.
5. Undo the choice before exploring another branch.
6. Estimate the number of answers before generating them.

## 15. What to learn next

- Permutations with repeated values.
- Permutations with positional restrictions.
- Counting valid permutations without printing them.
- Combinations, where order does not matter.
- Backtracking with pruning.
- Search complexity and factorial growth.
