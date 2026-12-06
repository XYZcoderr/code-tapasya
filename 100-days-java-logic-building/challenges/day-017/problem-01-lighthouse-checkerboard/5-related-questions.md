# Related Questions and Follow-up Practice

## 1. Start with O Instead of X

**Question:** Generate the same checkerboard, but make the top-left cell `O`.

**Learning point:** Reverse the mapping between even and odd coordinate sums and symbols.

## 2. Print a Rectangular Checkerboard

**Question:** Given `R` and `C`, print an `R` by `C` checkerboard.

**Learning point:** The parity rule remains the same. Only the outer and inner loop bounds become independent.

## 3. Use Three Symbols

**Question:** Given a repeating sequence of three symbols, determine which symbol belongs at each position based on the coordinate sum.

**Learning point:** Explore remainder values modulo three rather than only even and odd parity.

## 4. Count the Number of X and O Cells

**Question:** Given `N`, calculate how many cells contain `X` and how many contain `O`.

**Learning point:** Count coordinate pairs by parity instead of printing the grid.

## 5. Print Only One Symbol at Selected Coordinates

**Question:** Print `X` when `(row + column) % 3 == 0`, and `O` otherwise.

**Learning point:** Generalize parity-based selection to modular arithmetic.

## Interview-Style Follow-up Questions

### Why does the sum of row and column determine the symbol?

Each horizontal or vertical move changes exactly one coordinate by one, which flips the parity of the sum.

### Why do diagonal cells sometimes have the same symbol?

A diagonal move that increases both coordinates by one increases the sum by two, preserving parity.

### Can the same rule handle a rectangular grid?

Yes. The parity condition is independent of the grid dimensions. Only the loop limits change.

### What is the time complexity?

`O(N^2)` for an `N` by `N` grid because every cell is visited once.

### Does the program need to remember the previous symbol?

No. It calculates the required symbol directly from the current coordinates.

## Mastery Exercise

For a grid with six rows and six columns:

1. What symbol is at `(1, 1)`?
2. What symbol is at `(1, 2)`?
3. What symbol is at `(2, 2)`?
4. What symbol is at `(4, 5)`?
5. What symbol is at `(6, 6)`?
6. Explain why `(2, 3)` and `(3, 2)` contain the same symbol.
