# Deep Explanation — The Lighthouse Checkerboard

## 1. Understand the Alternation Rule

For `N = 5`, the expected pattern is:

```text
XOXOX
OXOXO
XOXOX
OXOXO
XOXOX
```

The symbol changes when moving one position horizontally or vertically.

A common first thought is to print `X`, then `O`, then `X`, then `O`, repeatedly. That approach describes what happens locally, but we can derive a more general rule from the coordinates of each cell.

The key observation is:

- The top-left position is `(1, 1)` and contains `X`.
- Every move right increases the column by one.
- Every move down increases the row by one.
- Either move changes whether the sum of the coordinates is even or odd.

That gives us a mathematical rule for every position.

## 2. Real-World Analogy: Alternating Floor Tiles

Imagine a floor made from two tile colors. A tile next to a dark tile must be light, and a tile next to a light tile must be dark.

Once the first tile is chosen, the arrangement is determined.

The same idea appears in:

- Chessboards.
- Alternating LED panels.
- Two-color seating arrangements.
- Grid-based game boards.
- Alternating backgrounds in tables.

The computer does not need to remember the previous tile if it can calculate the correct tile from its coordinates.

## 3. Derive the Coordinate Rule

Let:

- `row` be the one-based row number.
- `column` be the one-based column number.

The top-left cell has coordinates `(1, 1)`.

Its coordinate sum is:

`1 + 1 = 2`

Two is even, and this cell must contain `X`.

Now move one position to the right:

`1 + 2 = 3`

Three is odd, so the symbol becomes `O`.

Move one more position right:

`1 + 3 = 4`

Four is even, so the symbol becomes `X` again.

Therefore:

- Even coordinate sum means `X`.
- Odd coordinate sum means `O`.

In Java, an integer is even when its remainder after division by two is zero:

```java
(row + column) % 2 == 0
```

## 4. Why Does Moving Horizontally Switch the Symbol?

Suppose the current cell is `(r, c)`.

Its coordinate sum is:

`r + c`

The cell immediately to its right is `(r, c + 1)`.

Its coordinate sum is:

`r + c + 1`

The sum increases by exactly one. Adding one changes an even number into an odd number or an odd number into an even number.

Therefore, the symbol must switch.

## 5. Why Does Moving Vertically Switch the Symbol?

The cell immediately below `(r, c)` is `(r + 1, c)`.

Its coordinate sum is:

`r + 1 + c`

Again, the sum increases by exactly one. Its parity changes, so the symbol switches.

## 6. Why Can Diagonal Neighbors Match?

The cell diagonally down and right is `(r + 1, c + 1)`.

Its coordinate sum is:

`r + c + 2`

The sum increases by two. Adding two preserves parity:

- Even remains even.
- Odd remains odd.

Therefore, diagonal cells in that direction can contain the same symbol.

This is a useful way to test whether a coordinate formula really captures the intended geometry.

## 7. Why Use Nested Loops?

The grid has two dimensions.

- The outer loop selects the row.
- The inner loop selects each column in that row.

At every coordinate, the program evaluates the same condition. It does not need a special rule for the first row or alternating row starts.

This separation is valuable:

1. Traversal decides which position is being visited.
2. The coordinate condition decides what to print at that position.

## 8. A Second Way to Think About the Same Pattern

The first symbol of each row alternates:

- Odd-numbered rows start with `X`.
- Even-numbered rows start with `O`.

Within each row, symbols alternate from left to right.

This gives another valid implementation strategy: decide the row's starting symbol and switch after every column.

However, the coordinate-sum approach is especially useful because it directly describes the symbol at any position. It also generalizes naturally to larger grids and coordinate-based patterns.

## 9. Common Mistakes

### Mistake 1: Starting coordinates at zero without adjusting the rule

If loops start at zero, the top-left sum is zero. That can still work with an even check, but mixing zero-based and one-based formulas causes confusion. This problem explicitly uses one-based coordinates.

### Mistake 2: Using only `column % 2`

That alternates symbols horizontally but does not change the starting symbol on every new row. Every row would begin with the same symbol.

### Mistake 3: Using only `row % 2`

That changes the symbol by row but not by column. Each row would contain only one repeated symbol.

### Mistake 4: Using equality with zero incorrectly

The condition must check whether the remainder is zero:

`(row + column) % 2 == 0`

### Mistake 5: Printing spaces between symbols

The output requires adjacent symbols with no separators.

## 10. Prerequisites Path

Before this problem, learners should understand:

- Nested loops.
- Row and column coordinates.
- The remainder operator `%`.
- Even and odd numbers.
- Conditional statements.
- Boolean expressions.

## 11. What to Learn Next

After this problem, practice:

- Alternating rows with three or more symbols.
- Patterns based on `(row + column) % k`.
- Checkerboards with different row and column counts.
- Coordinate-based color selection.
- Two-dimensional arrays and grid traversal.

## 12. Transferable Lesson

When a grid alternates, do not immediately simulate the switching process.

Ask whether the desired value can be derived directly from the coordinates. Parity is often the simplest way to describe two-state alternation.

This principle appears in board games, image processing, grid coloring, and many algorithms that classify positions by coordinate properties.
