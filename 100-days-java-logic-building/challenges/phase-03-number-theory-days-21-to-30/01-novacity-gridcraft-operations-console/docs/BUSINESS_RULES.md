# Business Rules — NovaCity GridCraft

1. Row and column counts describe how many cells are printed, not the last zero-based index.
2. The checkerboard begins with `#` at row 0, column 0.
3. Checkerboard cells alternate according to the parity of `row + column`.
4. The hollow square prints `*` when the current cell is in the first row, last row, first column, or last column.
5. A size-one hollow square contains exactly one `*`.
6. The row-number ladder is one-based: row 1 prints `1`; row 2 prints `2 2`; and so on.
7. Pyramid row `r` contains `height - r` leading spaces and `2r - 1` stars.
8. The diamond consists of rows `1..height` followed by `height-1..1`.
9. The diamond middle row appears exactly once.
10. Spaces are part of the output and must not be trimmed when comparing expected output.
