# 2. Requirements and Business Rules

## Functional requirements
| ID | Requirement |
|---|---|
| FR-01 | Show a menu and allow repeated operations |
| FR-02 | Render an R × C rectangular grid |
| FR-03 | Render an R × C checkerboard, top-left X |
| FR-04 | Render an N × N hollow square |
| FR-05 | Render row r containing r copies of r |
| FR-06 | Render consecutive integers across triangular rows |
| FR-07 | Render a centered pyramid |
| FR-08 | Render a diamond with its middle row once |
| FR-09 | Count divisible integers in inclusive [L,R] |

## Non-functional requirements
- Deterministic output.
- Readable, beginner-friendly implementation.
- Dimensions bounded to keep output manageable.
- No external libraries.

## Business rules
**BR-01 Dimensions:** Each row/column/size is between 1 and 20 inclusive.

**BR-02 Checkerboard:** Using one-based coordinates, print `X` when `(row + column) % 2 == 0`, otherwise `O`.

**BR-03 Hollow square:** Print `*` when `row == 1 || row == N || column == 1 || column == N`; print a space otherwise. For N=1 or N=2 every cell is boundary.

**BR-04 Number ladder:** For row r from 1 through N, print r exactly r times, separated by one space.

**BR-05 Consecutive triangle:** Start at 1 and increment after every printed position; do not reset at row boundaries.

**BR-06 Pyramid:** Row r has N-r leading spaces and 2r-1 stars.

**BR-07 Diamond:** Print pyramid rows 1..N, then rows N-1..1. Do not print the middle row twice.

**BR-08 Range count:** Count x satisfying L <= x <= R and x % K == 0. Require K > 0 and L <= R.

## Validation
Menu option must be 1..9. Dimensions must be 1..20. Divisor must be positive. Lower bound must not exceed upper bound. The learning version expects valid integer tokens; non-integer tokens are outside its input contract.
