# Deep Explanation — The Greenhouse Light Grid

## 1. What is nested iteration?

A nested loop is a loop placed inside another loop.

The outer loop controls a larger unit of repetition. The inner loop performs a complete set of smaller repetitions for each outer iteration.

In this problem:

- One outer iteration represents one row.
- One inner iteration represents one column position in that row.

The same structure appears in two-dimensional data, seating plans, spreadsheet cells, image pixels, game boards, and matrix operations.

A useful analogy is a theatre usher checking seats:

- The usher visits row 1, then row 2, and so on.
- Within each row, the usher checks seat 1, seat 2, and so on.
- Only after finishing all seats in the current row does the usher move to the next row.

That is exactly the control flow of nested loops.

## 2. Translate the dimensions into loop responsibilities

The input gives:

- `R`: how many rows exist.
- `C`: how many columns exist in each row.

The required output is a rectangular grid. A rectangle is not just a sequence of `R × C` stars; the stars must be grouped into `R` lines, with `C` stars on each line.

This grouping determines where the newline belongs.

```java
for (int row = 1; row <= rows; row++) {
    for (int column = 1; column <= columns; column++) {
        System.out.print("*");
    }

    System.out.println();
}
```

The inner loop completes one row. The statement after it moves to the next line.

## 3. Understand the execution order

Suppose `R = 2` and `C = 3`.

The execution order is:

1. Set `row = 1`.
2. Run the inner loop with `column = 1`.
3. Run the inner loop with `column = 2`.
4. Run the inner loop with `column = 3`.
5. Inner loop ends.
6. Print a newline.
7. Outer loop advances to `row = 2`.
8. Inner loop starts again at `column = 1`.
9. Print columns 1, 2, and 3.
10. Print a newline.
11. Outer loop ends.

The inner loop does not execute only once overall. It executes completely once for every outer-loop iteration.

## 4. Why does the inner loop restart?

The declaration of `column` is inside the outer loop's body:

```java
for (int row = 1; row <= rows; row++) {
    for (int column = 1; column <= columns; column++) {
        System.out.print("*");
    }
}
```

Each time execution reaches the inner loop, its initialization runs again. Therefore, every row starts from column 1.

This is important: the column number describes a position within the current row, not a global position across the entire output.

## 5. Count the total iterations

For each row, the inner loop executes `C` times.

There are `R` rows. Therefore:

$
\text{Total inner-loop executions} = R \times C
$

For `R = 3` and `C = 4`:

$
3 \times 4 = 12
$

Twelve stars are printed.

This multiplication is the foundation of the time complexity:

$
O(R \times C)
$

Do not confuse the number of outer-loop iterations (`R`) with the total number of inner-loop executions (`R × C`).

## 6. Why use two loops instead of one?

A single loop can print `R × C` stars, but it does not naturally represent the row boundary. You would need extra logic to decide when to print a newline.

Nested loops mirror the two-dimensional structure directly:

- row loop: choose which row,
- column loop: choose a position inside that row.

Good code often reflects the shape of the problem.

## 7. Why is the newline outside the inner loop?

A newline ends a row. A row is complete only after all `C` columns have been printed.

If the newline is inside the inner loop, each star ends up on its own line.

If the newline is missing entirely, all stars appear on one line.

The placement of a statement relative to loop boundaries changes the structure of the output. Always ask: “What unit of work has just finished?” Here, the completed unit is one row.

## 8. Exact spacing

The output requires one space between stars and no leading or trailing spaces.

The solution prints a space before each star except the first one in a row:

```java
if (column > 1) {
    System.out.print(" ");
}
System.out.print("*");
```

The separator is associated with the position, not with the star itself. This avoids both leading and trailing spaces.

## 9. Common mistakes

### Mistake 1: Printing the newline inside the inner loop

This creates one star per line rather than one row per line.

### Mistake 2: Using `row <= columns`

The outer loop must use the row count. The inner loop must use the column count. Mixing them accidentally produces a square or an incorrectly sized rectangle.

### Mistake 3: Forgetting that the inner loop restarts

The inner loop is initialized for every row. Do not carry the previous row's column value forward.

### Mistake 4: Printing only once in the outer loop

The outer loop must contain the entire inner traversal and row-ending newline.

### Mistake 5: Adding a trailing space

Some judges compare output exactly. Use separator logic that prints spaces only between symbols.

## 10. Real systems that use this pattern

- **Image processing:** visit each row of pixels, then each pixel in that row.
- **Spreadsheets:** inspect every cell in each row.
- **Game boards:** render each row and each column position.
- **Matrix algorithms:** process elements using row and column indices.
- **Seat allocation:** inspect each seat in each theatre row.

## 11. Prerequisites path

Before this problem, understand:

1. A single `for` loop.
2. Initialization, condition, and update.
3. Nested block structure using braces.
4. `print()` versus `println()`.
5. Variables whose values are local to a loop.

## 12. What to learn next

- Inverted triangles, where the inner-loop limit changes with the row.
- Hollow rectangles, where a cell is printed only on a boundary.
- Number patterns, where output depends on row and column indices.
- Two-dimensional arrays, which use the same row-column traversal.
- Loop invariants for nested iteration.

## 13. Transferable lesson

Whenever a problem has two independent dimensions, ask whether one loop should control the first dimension and another should control the second.

Nested loops are not a special trick for printing patterns. They are a general way to enumerate combinations of positions in a two-dimensional space.
