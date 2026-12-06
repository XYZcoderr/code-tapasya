# Related Questions and Follow-up Practice

## 1. Inverted Centered Pyramid

**Question:** Given `N`, print an inverted pyramid with `N` rows.

For `N = 4`:

```text
*******
 *****
  ***
   *
```

**Learning point:** Leading spaces increase by one, while the odd star count decreases by two.

## 2. Centered Pyramid with a User-Selected Symbol

**Question:** Given `N` and a symbol, print the same centered pyramid using that symbol.

**Learning point:** Separate the geometric rule from the character being printed.

## 3. Print the Pyramid's Width

**Question:** Given `N`, calculate the number of asterisks in the final row.

**Answer:** `2 * N - 1`.

**Learning point:** Derive a property of the pattern without generating it.

## 4. Print a Symmetric Number Pyramid

**Question:** Print a centered number pattern where values increase toward the center and then decrease.

**Learning point:** Use the column's distance from the center to derive the printed value.

## 5. Build a Diamond

**Question:** Combine an expanding pyramid and an inverted pyramid to form a diamond.

**Learning point:** Reuse a row-based rule across two phases, while avoiding a duplicate middle row.

## Interview-Style Follow-up Questions

### Why does the star count increase by two?

A centered row expands on both sides: one additional position on the left and one on the right.

### Why are there `N - row` leading spaces?

The first row is shifted farthest right. Each subsequent row needs one fewer leading space.

### Why is the odd-number formula `2 * row - 1`?

It generates `1, 3, 5, 7, ...`, increasing by two each time and beginning at one.

### Can the pyramid be printed with one inner loop?

Yes, by using a conditional expression for each character position, but separate loops make the space and star rules easier to understand at this stage.

### What is the time complexity?

`O(N^2)`, because the total number of characters printed across all rows grows quadratically.

## Mastery Exercise

For `N = 6`, calculate without running code:

1. How many leading spaces are in row 2?
2. How many asterisks are in row 4?
3. How many asterisks are in the last row?
4. How many leading spaces are in the last row?
5. Why does the star count increase by two while the space count decreases by one?
