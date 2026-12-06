# 7. Code Walkthrough

The menu loop repeats until option 9 changes the running flag to false. The switch statement routes each choice to one operation.

Grid methods use nested loops. The newline belongs after the inner loop; placing it inside the inner loop would print one cell per line.

The checkerboard calculates each cell directly from coordinates. No two-dimensional storage is necessary because the output depends only on row and column.

The hollow-square method evaluates four boundary conditions. A cell is on the perimeter if any one of them is true.

The number ladder's inner loop runs as many times as the current row number. The consecutive triangle keeps its sequence counter outside both loops so it continues between rows.

The pyramid calculates spaces and stars from the current row. The diamond reuses the same row renderer for its ascending and descending halves.

The range counter starts at zero and increments only for divisible values. Its inclusive condition uses `value <= right`.

Validation occurs before rendering so invalid sizes cannot create confusing or excessive output.
