# Related Questions and Follow-up Practice

The following questions reuse the same nested-loop foundation but change the relationship between row, column, and printed value.

## 1. Print a Row Number Triangle with a Different Symbol

**Question:** Print a triangle where row `r` contains `r` copies of `#`.

**Learning point:** The repetition count depends on the row. Only the printed symbol changes.

## 2. Print Increasing Values Within Each Row

**Question:** Row `r` contains the values `1` through `r`.

For `N = 4`:

```text
1
1 2
1 2 3
1 2 3 4
```

**Learning point:** The inner-loop counter is now the printed value.

## 3. Print a Decreasing Number Triangle

**Question:** Row `r` contains `r` copies of the value `N - r + 1`.

For `N = 4`:

```text
4
3 3
2 2 2
1 1 1 1
```

**Learning point:** The number of repetitions still depends on the row, but the value is calculated from the row and input.

## 4. Print a Right-Aligned Number Triangle

**Question:** Print the same row-number triangle, but add leading spaces so that the right edges align.

**Learning point:** The row now controls both leading spaces and the number of values.

## 5. Calculate the Number of Values Without Printing

**Question:** Given `N`, calculate how many values the triangle would contain.

**Learning point:** Recognize the sum `1 + 2 + ... + N` and compare iterative and formula-based solutions.

## Interview-Style Follow-up Questions

### Why does the inner loop end at `row`?

Because row `r` must contain exactly `r` values.

### What would happen if the inner loop ended at `N`?

Every row would contain `N` values, producing a rectangle rather than a triangle.

### Why do we print `row`, not `count`?

The required value is the row number. `count` only tracks the number of repetitions.

### What is the total number of values printed?

`N * (N + 1) / 2`.

### Why is the time complexity `O(N^2)`?

The total number of inner-loop executions is the triangular sum, which grows proportionally to `N^2`.

## Mastery Exercise

For `N = 6`, answer without executing the program:

1. What is printed in row 4?
2. How many values are printed in row 6?
3. How many values are printed in the entire triangle?
4. How many spaces separate values in row 5?
5. What would change if the printed expression were `count` instead of `row`?
