# Deep Explanation — The Snowflake's Diamond Trail

## 1. Understand the Symmetry

For `N = 4`, the required output is:

```text
   *
  ***
 *****
*******
 *****
  ***
   *
```

The pattern has two visible phases:

- The top half expands.
- The bottom half contracts.

The widest row is the center. It appears exactly once.

A diamond is not a completely new pattern. It is an expanding pyramid followed by the same pyramid rows in reverse order, excluding the middle row from the second phase.

## 2. Real-World Analogy: A Festival Light Installation

Imagine arranging lights around a central point.

The first row contains one light. The next row extends equally to the left and right, adding two lights. The process continues until the widest row is reached.

Then the installation is dismantled in reverse order:

- Remove two lights from the next row.
- Remove two more from the next row.
- Continue until only the topmost single light remains.

This mirrored construction creates the diamond.

## 3. Derive the Upper-Half Rule

The upper half has `N` rows, including the middle row.

For row `r`:

- Leading spaces: `N - r`
- Asterisks: `2r - 1`

These are exactly the same formulas used by a centered pyramid.

For `N = 4`:

| Row | Spaces | Asterisks |
|---:|---:|---:|
| 1 | 3 | 1 |
| 2 | 2 | 3 |
| 3 | 1 | 5 |
| 4 | 0 | 7 |

The fourth row is the middle row because it is the widest.

## 4. Why the Lower Half Starts at N - 1

After printing row `N`, the middle row is already complete.

The next row must be the row immediately above it in the upper half, reproduced below the center.

For `N = 4`, that means the next row is row `3`, not row `4`.

Therefore, the second loop begins at:

`row = N - 1`

and decreases until it reaches `1`.

```java
for (int row = n - 1; row >= 1; row--) {
    // Print the mirrored row.
}
```

This is the most important boundary decision in the diamond solution.

If the second loop started at `N`, the widest row would appear twice, creating an extra horizontal band.

## 5. Why the Same Formulas Work in Both Halves

The row number represents the distance-based level of the shape.

For a given row value `r`:

- The number of leading spaces is `N - r`.
- The number of asterisks is `2r - 1`.

The upper loop visits row values in increasing order:

`1, 2, 3, ..., N`

The lower loop visits the same values in decreasing order:

`N - 1, N - 2, ..., 1`

The geometry does not change. Only the direction of progression changes.

This is a useful general technique for mirrored patterns and reversible sequences.

## 6. Total Number of Rows

The upper half contains `N` rows.

The lower half contains `N - 1` rows because the middle row is not repeated.

Therefore:

`total rows = N + (N - 1)`

Simplifying:

`total rows = 2N - 1`

For `N = 4`, the total is seven rows.

For `N = 1`, the total is one row.

## 7. Special Case: N = 1

Input:

```text
1
```

The first loop runs once and prints one asterisk.

The second loop starts at `0`. Its condition `row >= 1` is false immediately, so it does not execute.

Output:

```text
*
```

No special-case `if` statement is required. The loop bounds naturally handle the smallest input.

## 8. Common Mistakes

### Mistake 1: Printing the middle row twice

Starting the lower loop at `N` repeats the widest row. Start at `N - 1`.

### Mistake 2: Making the lower half increase again

The lower half must contract. Its row variable should decrease.

### Mistake 3: Changing the formulas unnecessarily

The lower half is a reverse traversal of the same row definitions. Reusing the formulas is simpler and less error-prone.

### Mistake 4: Printing only the upper pyramid

That produces a pyramid, not a diamond. A second contracting phase is required.

### Mistake 5: Using the wrong total-row interpretation

`N` is the number of rows in the upper half including the middle. The total output row count is `2N - 1`.

### Mistake 6: Printing trailing spaces

The row should contain leading spaces followed by asterisks. No spaces are needed after the final asterisk.

## 9. Complexity Analysis

There are `2N - 1` rows.

The number of characters printed in each row varies from small to large and back to small. The total work is proportional to the sum of a growing and shrinking sequence of row widths.

That total grows proportionally to `N^2`, so the time complexity is `O(N^2)`.

Only loop variables are stored, so auxiliary space complexity is `O(1)`.

## 10. Prerequisites Path

Before attempting this problem, understand:

- Nested loops.
- Centered pyramid construction.
- Leading-space formulas.
- Odd-number progression.
- Increasing and decreasing loop counters.
- Loop boundary conditions.

## 11. What to Learn Next

After this problem, practice:

- Hollow diamonds.
- Number diamonds.
- Symmetric hourglass patterns.
- Butterfly patterns.
- Patterns with two mirrored halves.
- Coordinate-based distance from a center.

## 12. Transferable Lesson

Many symmetric outputs can be built by dividing them into phases.

Ask:

1. Where is the center?
2. What changes while moving toward the center?
3. What changes after crossing the center?
4. Can the second phase reuse the first phase's rule in reverse?
5. Which boundary must not be repeated?

This way of thinking is useful in geometric patterns, reversible sequences, expanding and shrinking simulations, and algorithms that process data in two mirrored passes.
