# Related Questions and Follow-up Practice

These questions extend the same row-column reasoning. They are not additional required submissions for this problem.

## 1. Print a Rectangle

**Question:** Given `R` and `C`, print `R` rows and `C` asterisks per row.

**What changes?**

The outer loop runs from `1` to `R`; the inner loop runs from `1` to `C`. The row count and column count are now independent.

## 2. Print a Square Using a Different Symbol

**Question:** Given `N` and a symbol, print an `N` by `N` grid using that symbol.

**What changes?**

Only the printed character changes. The traversal of rows and columns remains identical.

## 3. Print Row Numbers

**Question:** Print an `N` by `N` grid where every cell in row `i` contains the number `i`.

**What changes?**

The inner loop still visits every column, but the printed value depends on `row`.

## 4. Print Column Numbers

**Question:** Print an `N` by `N` grid where every cell in column `j` contains the number `j`.

**What changes?**

The printed value depends on `column`, not `row`.

## 5. Print a Hollow Square

**Question:** Print a square where only boundary positions contain asterisks.

**What changes?**

The traversal is unchanged. The program now checks whether the current cell is on the top, bottom, left, or right boundary.

## Interview-Style Follow-up Questions

### Why are nested loops needed?

Because the output has two dimensions. The outer loop handles one dimension, and the inner loop handles the other.

### How many times does the inner loop execute in total?

Exactly `N * N` times for a solid square of side length `N`.

### Can this be solved with one loop?

It is possible to simulate row and column coordinates with one counter and arithmetic, but that makes the solution less direct for a beginner. Nested loops express the two-dimensional structure clearly.

### What happens if the inner loop runs `N - 1` times?

Each row contains one fewer asterisk than required.

### What happens if the newline is printed before the inner loop?

The output begins with an empty line, and the row layout becomes incorrect.

## Mastery Exercise

Without running code, predict the output for `N = 5`. Then explain:

1. How many outer-loop iterations occur?
2. How many inner-loop iterations occur for each row?
3. How many asterisks are printed in total?
4. Why does the program produce five separate lines?
