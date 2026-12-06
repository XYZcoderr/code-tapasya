# Related Questions and Follow-up Practice

These extensions help you recognize how a visual pattern can be represented with coordinate conditions.

## 1. Hollow Rectangle

**Question:** Given `R` rows and `C` columns, print a hollow rectangle.

**Boundary condition:**

`row == 1 || row == R || column == 1 || column == C`

**What changes?**

The row and column limits are independent. The boundary rule itself remains the same.

## 2. Print Only the Main Diagonal

**Question:** Print an asterisk when the row number equals the column number.

**Condition:**

`row == column`

**What does it mean?**

The cell lies on the main diagonal from the top-left corner to the bottom-right corner.

## 3. Print Both Diagonals

**Question:** Print an asterisk on either diagonal of an `N` by `N` square.

**Condition:**

`row == column || row + column == n + 1`

**What does it mean?**

The first condition selects the main diagonal. The second selects the diagonal from top-right to bottom-left.

## 4. Print the Four Corners

**Question:** Print an asterisk only at the four corner positions.

**Condition:**

`(row == 1 || row == n) && (column == 1 || column == n)`

The first group selects the top or bottom row. The second group selects the left or right column. Both groups must be true.

## 5. Print a Plus Sign

**Question:** In an odd-sized square, print an asterisk in the middle row and middle column.

**Condition:**

`row == middle || column == middle`

The middle coordinate can be calculated as `(n + 1) / 2` when `N` is odd.

## Interview-Style Follow-up Questions

### Why does the boundary condition use OR?

A cell belongs to the boundary if it is on any one of the four edges. It does not need to belong to all four edges.

### Why does the interior condition use AND?

A cell is interior only if it is strictly away from every edge. All four strict inequalities must hold.

### Why should we print a space for an interior cell?

The grid has a fixed width. Omitting a character would shift later characters and destroy the intended column positions.

### Can the top and bottom rows be handled separately?

Yes. That is a valid alternative, but checking each cell with one coordinate condition is easier to generalize and keeps the traversal uniform.

### What is the time complexity?

`O(N^2)`, because every cell in the `N` by `N` grid is visited once.

## Mastery Exercise

For `N = 6`, answer without running the code:

1. How many total positions are in the grid?
2. How many positions are on the boundary?
3. How many positions are interior?
4. How many asterisks appear in the first row?
5. How many asterisks appear in each middle row?
6. Why does the boundary condition work for `N = 1` and `N = 2`?

**Hint:** For `N >= 2`, the boundary contains `4N - 4` positions. The interior contains `(N - 2) * (N - 2)` positions when `N >= 2`; for `N = 1`, there is one boundary cell and no interior.
