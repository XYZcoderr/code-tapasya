# Learning Guide — NovaCity GridCraft

## Prerequisites

- `for` loops
- Nested loops
- Zero-based and one-based counting
- Remainder operator
- Boolean conditions
- Printing without automatic line breaks

## What this project teaches

### Outer loop and inner loop

The outer loop owns row progression. The inner loop owns column progression. The inner loop completes before the outer loop advances.

### Coordinate reasoning

Do not memorize a checkerboard or hollow square. Write a predicate that decides what one coordinate should display.

### Boundaries

A square boundary is a union of four conditions: first row, last row, first column, or last column.

### Symmetry

A diamond is not a separate mysterious pattern. It is an increasing half and a decreasing half with a shared middle row.

## Common misconceptions

- Confusing row count with the last row index.
- Printing a newline inside the inner loop.
- Using `row + column` incorrectly for alternating cells.
- Forgetting that a size-one frame has no interior.
- Printing the middle diamond row twice.
- Treating spaces as decoration rather than output characters.

## Suggested learner exercises

1. Change the checkerboard's starting symbol.
2. Print a hollow rectangle rather than a square.
3. Print a number pyramid where row r contains `1..r`.
4. Print an inverted pyramid.
5. Print a mirrored number diamond.
6. Replace symbols with `A` and `B` while keeping the same parity rule.

## Interview-style questions

1. How many times does the inner loop execute in a rectangular grid?
2. Why is a checkerboard based on parity?
3. What is the boundary condition for a hollow rectangle?
4. Why does a diamond's lower half start at `height - 1`?
5. What is the time complexity of a nested loop where the inner loop runs r times on row r?
