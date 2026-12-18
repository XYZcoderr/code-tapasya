# Algorithm Walkthrough — NovaCity GridCraft

## First principle: a pattern is a rule over coordinates

A grid cell can be identified by `(row, column)`. The outer loop chooses the row; the inner loop visits every column in that row. This creates a two-dimensional iteration space.

## Checkerboard

For every row and column:
- If `(row + column) % 2 == 0`, print `#`.
- Otherwise print `.`.

For a 3 × 4 board:

| row | column 0 | column 1 | column 2 | column 3 |
|---:|---|---|---|---|
| 0 | # | . | # | . |
| 1 | . | # | . | # |
| 2 | # | . | # | . |

## Hollow square

A cell is on the boundary if:

`row == 0 || row == size - 1 || column == 0 || column == size - 1`

All remaining cells are interior cells.

## Row-number ladder

For row `r` from 1 through height, run a second loop from 1 through r and print r. The inner loop count grows with the row number.

## Centered pyramid

For row r:
- Leading spaces = `height - r`.
- Stars = `2 * r - 1`.

The number of stars is always odd and increases by two per row.

## Diamond

Print the pyramid rows `1..height`, then print rows `height-1..1`. Starting the lower half at `height-1` prevents duplicating the widest middle row.

## Dry run: height = 3

| row | spaces | stars | rendered row |
|---:|---:|---:|---|
| 1 | 2 | 1 | `  *` |
| 2 | 1 | 3 | ` ***` |
| 3 | 0 | 5 | `*****` |

The diamond then prints rows 2 and 1 in reverse order.

## Complexity

- Checkerboard: O(rows × columns).
- Hollow square: O(size²).
- Row ladder: O(height²) total printed cells.
- Pyramid and diamond: O(height²) characters in the general two-loop construction.
- Auxiliary space: O(1), excluding terminal output.
