# Related Questions and Follow-up Practice

## 1. Inverted Centered Pyramid

**Question:** Print only the contracting half of the diamond.

For `N = 4`:

```text
*******
 *****
  ***
   *
```

**Learning point:** Reverse the row progression while retaining the same relationship between row number, spaces, and stars.

## 2. Hourglass Pattern

**Question:** Print a diamond-like pattern that starts wide, contracts to one asterisk, and then expands again.

**Learning point:** Combine decreasing and increasing phases around a center row.

## 3. Hollow Diamond

**Question:** Print only the boundary of a diamond, leaving its interior empty.

**Learning point:** Convert a filled region into a boundary condition. Determine whether a position is on the left or right edge of the current row.

## 4. Number Diamond

**Question:** Print a centered diamond where values increase toward the middle and then decrease symmetrically.

**Learning point:** Derive printed values from a row's distance from the center.

## 5. Diamond with a Different Symbol per Row

**Question:** Given a sequence of symbols, use one symbol for each row while preserving the diamond geometry.

**Learning point:** Separate shape generation from the data printed inside the shape.

## Interview-Style Follow-up Questions

### Why does a diamond contain `2N - 1` rows?

It contains `N` rows in the expanding half, including the middle, and `N - 1` rows in the contracting half.

### Why does the lower loop begin at `N - 1`?

The middle row was already printed by the upper loop. Starting at `N - 1` prevents duplication.

### Can the lower half use the same formulas?

Yes. It is the same set of row definitions visited in reverse order.

### What happens when `N = 1`?

The upper loop prints one asterisk. The lower loop does not execute.

### What is the time complexity?

`O(N^2)`, because the total number of printed characters grows quadratically with `N`.

## Mastery Exercise

For `N = 6`, answer without running the program:

1. How many total rows are printed?
2. How many asterisks are in the middle row?
3. Which row value does the lower loop start with?
4. How many rows are in the lower half?
5. Why must the middle row not be repeated?
6. What is printed by the lower half, in order?
