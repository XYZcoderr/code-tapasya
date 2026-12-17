# Phase 2 Concept Map

```mermaid
mindmap
  root((Phase 2: Loops and Pattern Intelligence))
    Iteration
      Basic traversal
      Counting loops
      Running totals
      Loop invariants
    Nested iteration
      Outer loop selects row
      Inner loop selects column
      Rectangular grids
      Boundary checks
    Pattern intelligence
      Row-number relationships
      Consecutive values
      Alternating cells
      Centered pyramid
      Symmetry
    Digit processing
      Remainder extracts digit
      Division removes digit
      Count digits
      Sum digits
      Reverse number
      Palindrome
    Repeated transformations
      Repeated digit sum
      Stop condition
      Progress toward termination
```

## Transferable mental models

### 1. A loop is a state transition repeated under a rule

At each iteration, the program has a state, performs one transition, and checks whether another transition is required.

### 2. Nested loops create a product of iteration spaces

If the outer loop has R iterations and the inner loop has C iterations for every outer iteration, the body runs R × C times.

### 3. Patterns are functions of coordinates

For a grid, output is not a memorized shape. It is a rule over `(row, column)`. Examples:
- Checkerboard: parity of `row + column`.
- Hollow square: row or column is on a boundary.
- Pyramid: number of spaces and symbols depends on row.
- Row-number ladder: print the row value for each column up to that row.

### 4. Digit processing is repeated quotient and remainder

For positive integer N:
- Last digit = N % 10.
- Remaining prefix = N / 10 using integer division.

### 5. Loop invariants explain correctness

An invariant is a statement that is true before the loop begins and remains true after each iteration. For a running total, after processing i readings, the total equals the sum of exactly those i readings.
