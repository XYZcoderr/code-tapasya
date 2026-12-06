# Related Questions and Follow-up Practice

## 1. Three-State Signal Grid

**Question:** Given `R` and `C`, print a grid that cycles through three symbols based on the coordinate sum.

**Learning point:** Use the remainder operator with three instead of two.

## 2. Alternating Row Bands

**Question:** Print one symbol for two consecutive rows, then the other symbol for the next two rows, repeating this behavior.

**Learning point:** Use integer division and remainder to group rows.

## 3. Alternating Column Bands

**Question:** Make each pair of adjacent columns share one symbol, with the symbol changing after every pair.

**Learning point:** Derive a repeating column group from the column coordinate.

## 4. Checkerboard Starting with S

**Question:** Print the same rectangular grid but make the top-left cell `S`.

**Learning point:** Reverse the symbol mapping while preserving the parity rule.

## 5. Count Each Signal State

**Question:** Given `R` and `C`, calculate how many cells contain `A` and how many contain `S`.

**Learning point:** Count coordinate pairs by parity without generating the grid.

## Interview-Style Follow-up Questions

### Why are there two separate input dimensions?

A rectangle can have different row and column counts. The program must not assume a square.

### Why does the same parity condition work for every rectangular size?

The condition depends only on the cell coordinates. It does not depend on the total dimensions.

### What happens when there is one row?

The column coordinate changes by one at each step, so symbols alternate horizontally.

### What happens when there is one column?

The row coordinate changes by one at each step, so symbols alternate vertically.

### What is the time complexity?

`O(R * C)`, because each of the `R * C` cells is visited once.

## Mastery Exercise

For `R = 5` and `C = 4`, answer without running the program:

1. What is the symbol at `(1, 1)`?
2. What is the symbol at `(2, 1)`?
3. What is the symbol at `(3, 4)`?
4. What is the symbol at `(5, 4)`?
5. How many cells are visited in total?
6. Why does the solution still work when `R` and `C` are not equal?
