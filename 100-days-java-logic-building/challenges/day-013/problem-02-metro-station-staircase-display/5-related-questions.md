# Related Questions and Follow-ups

These problems extend the relationship between row number and inner-loop work.

## Level 1 — Reverse the growth

### 1. Print an inverted left-aligned triangle

For `N = 4`:

```text
* * * *
* * *
* *
*
```

**Hint:** The inner-loop limit is `N - row + 1`.

**Concept tested:** Decreasing inner-loop bounds.

### 2. Print a triangle of row numbers

For `N = 4`:

```text
1
2 2
3 3 3
4 4 4 4
```

**Concept tested:** Printing the outer-loop variable.

### 3. Print a triangle of column numbers

For `N = 4`:

```text
1
1 2
1 2 3
1 2 3 4
```

**Concept tested:** Printing the inner-loop variable.

## Level 2 — Combine spaces and symbols

### 4. Print a right-aligned triangle

For `N = 4`:

```text
      *
    * *
  * * *
* * * *
```

**Hint:** Each row has leading spaces before its stars. Derive both counts from the row number.

**Concept tested:** Two inner-loop regions and row-based spacing.

### 5. Print a centered pyramid

For `N = 4`:

```text
      *
    * * *
  * * * * *
* * * * * * *
```

**Hint:** The number of leading spaces decreases while the number of stars increases by two.

**Concept tested:** Symmetry and two row-dependent quantities.

## Level 3 — Connect patterns to data structures

### 6. Print the lower triangular part of a matrix

For a square matrix of size 4, visit only cells where `column <= row`.

**Concept tested:** Index constraints and triangular traversal.

### 7. Count all positions in a triangular arrangement

Given `N`, calculate the number of positions without printing them.

**Hint:** Use the sum `1 + 2 + ... + N`.

**Concept tested:** Replacing repeated enumeration with a formula.

## Interview-style follow-ups

1. Why does the inner-loop bound depend on `row`?
2. How many times does the inner loop execute in total?
3. Derive the formula for the total number of stars.
4. Why is the time complexity `O(N^2)`?
5. What change creates an inverted triangle?
6. How would you right-align the same triangle?
7. What is the difference between a row index and a column index?
8. How does this pattern relate to lower triangular matrices?
9. Why is the newline outside the inner loop?
10. Can the output be generated without storing the complete pattern?

## Answers to conceptual follow-ups

- The required number of stars in row `i` is `i`.
- The total is `1 + 2 + ... + N`.
- Pair the sum forward and backward to obtain `N(N+1)/2`.
- The triangular sum grows proportionally to $1$.
- Make the inner-loop limit decrease as the row increases.
- Print a row-dependent number of leading spaces before the stars.
- The row index identifies the line; the column index identifies a position within that line.
- A lower triangular matrix includes cells satisfying `column <= row`.
- A newline ends one complete row.
- Yes. Print each symbol as it is generated.
