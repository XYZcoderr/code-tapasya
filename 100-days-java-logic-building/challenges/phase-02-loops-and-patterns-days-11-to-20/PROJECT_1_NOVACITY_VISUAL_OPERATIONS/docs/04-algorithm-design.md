# 4. Algorithm Design

## Rectangular grid
Outer loop visits rows; inner loop visits columns. Print the newline after the inner loop.

## Checkerboard
For one-based coordinates, even `(row + column)` produces X; odd produces O. Increasing either coordinate by one flips parity.

## Hollow square
A cell is boundary when row or column equals its first or last valid coordinate.

## Repeated-row number ladder
For each row r, run the inner loop r times and print r. Total printed values are N(N+1)/2.

## Consecutive-number triangle
Keep one sequence counter outside both loops. Increment after each printed number; never reset at a row boundary.

## Pyramid
For row r, spaces = N-r and stars = 2r-1.

## Diamond
Reuse the pyramid row rule. Print rows 1..N and then N-1..1.

## Inclusive range count
Initialize count=0. Visit every value from L through R. Increment only when value % K == 0. The loop condition must include R.

## Correctness checklist
- Does each loop visit every required position?
- Does the condition match the rule exactly?
- Is the update made on every iteration?
- Is the newline at the correct nesting level?
- Does the loop stop after the final required item?
