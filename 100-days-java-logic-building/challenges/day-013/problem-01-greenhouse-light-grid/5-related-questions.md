# Related Questions and Follow-ups

These exercises extend nested iteration from a rectangular grid to patterns whose row contents vary.

## Level 1 — Change the row length

### 1. Print an increasing right-angled triangle

**Task:** Given `N`, print `N` rows. Row 1 contains one star, row 2 contains two stars, and so on.

For `N = 4`:

```text
*
* *
* * *
* * * *
```

**Hint:** The inner-loop limit depends on the current row.

**Concept tested:** Variable inner-loop bounds.

### 2. Print an inverted right-angled triangle

For `N = 4`:

```text
* * * *
* * *
* *
*
```

**Hint:** The number of columns decreases as the row increases.

**Concept tested:** Deriving a decreasing relationship between row and column count.

### 3. Print a rectangle using row numbers

For `R = 3`, `C = 4`:

```text
1 1 1 1
2 2 2 2
3 3 3 3
```

**Concept tested:** Using the outer-loop variable as output.

## Level 2 — Use both indices

### 4. Print the column number in every cell

For `R = 3`, `C = 4`:

```text
1 2 3 4
1 2 3 4
1 2 3 4
```

**Concept tested:** Using the inner-loop variable as output.

### 5. Print row and column coordinates

For `R = 2`, `C = 3`:

```text
(1,1) (1,2) (1,3)
(2,1) (2,2) (2,3)
```

**Concept tested:** Understanding a cell as a pair of coordinates.

### 6. Print a multiplication table

Given `N`, print an `N`-by-`N` multiplication table.

**Hint:** The value at a cell is `row * column`.

**Concept tested:** Mapping two indices to a computed cell value.

## Level 3 — Prepare for pattern boundaries

### 7. Print a hollow rectangle

Print stars only on the first row, last row, first column, and last column.

**Concept tested:** Boundary conditions using row and column indices.

### 8. Print a checkerboard

Use two symbols and alternate them based on row and column positions.

**Concept tested:** Parity and combined row-column logic.

## Interview-style follow-ups

1. What is a nested loop?
2. How many times does the inner loop execute in total?
3. Why is the time complexity `O(R * C)`?
4. What happens if the newline is moved inside the inner loop?
5. Why does the inner loop restart for each row?
6. Can the outer and inner loops have different bounds?
7. What is the difference between `print()` and `println()`?
8. How would you print a triangle instead of a rectangle?
9. How do nested loops map to a two-dimensional array?
10. What is the maximum number of cells for the given constraints?

## Answers to conceptual follow-ups

- A nested loop is a loop inside another loop.
- For fixed dimensions, the inner body executes `R × C` times.
- There are `R` rows and `C` operations per row.
- Each symbol would end up on a separate line.
- Its initialization statement executes again when control reaches it for a new outer iteration.
- Yes. Different bounds are what allow rectangles and triangles.
- `print()` stays on the current line; `println()` ends the current line.
- Make the inner bound depend on the row.
- The outer loop selects the row index and the inner loop selects the column index.
- At most `100 × 100 = 10,000` cells.
