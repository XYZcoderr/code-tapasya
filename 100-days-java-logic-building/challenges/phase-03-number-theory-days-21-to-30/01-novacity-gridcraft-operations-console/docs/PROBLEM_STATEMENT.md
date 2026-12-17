# Problem Statement — NovaCity GridCraft

## Context

NovaCity's urban operations team needs a small console tool that can generate repeatable visual layouts. A layout is represented as rows and columns. The program must render operational grids, identify boundaries, and generate symmetric displays.

## Objective

Build a deterministic Java console application that prints:
1. A rectangular checkerboard.
2. A hollow square.
3. A row-number ladder.
4. A centered pyramid.
5. A diamond.

## User and system boundary

- User: supplies dimensions.
- Program: validates the supplied dimensions through the stated constraints and prints each layout.
- Output: plain text in the terminal.
- Out of scope: graphical user interface, persistence, networking, city mapping, and dynamic editing.

## Input

Four positive integers:
- `rows`: checkerboard row count.
- `columns`: checkerboard column count.
- `squareSize`: side length of the hollow square.
- `height`: pyramid height and upper half of the diamond.

## Functional requirements

- FR-1: Print a checkerboard of `rows × columns` cells.
- FR-2: Alternate `#` and `.` based on `(row + column) % 2`.
- FR-3: Print a hollow square whose boundary uses `*` and whose interior is blank.
- FR-4: Print row number `r` exactly `r` times on row `r`.
- FR-5: Print a centered pyramid with `2r - 1` symbols on row `r`.
- FR-6: Print a vertically symmetric diamond without duplicating its middle row.

## Non-functional requirements

- NFR-1: Use only standard Java input/output.
- NFR-2: Output must be deterministic for the same input.
- NFR-3: Use nested loops to make row-column relationships explicit.
- NFR-4: Keep the implementation readable for learners who have completed Phase 2.

## Suggested input constraints

`1 ≤ rows, columns, squareSize, height ≤ 20`.

## Acceptance criteria

For input `3 4 4 3`, all five sections appear in the documented order and match the expected sample output in the project README.
