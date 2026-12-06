# Related Questions and Follow-up Practice

These problems extend the idea of a running value that continues across row boundaries.

## 1. Floyd's Triangle

**Question:** Print consecutive numbers in a triangle, with row `r` containing `r` values.

For `N = 4`:

```text
1
2 3
4 5 6
7 8 9 10
```

This is the same core sequence as the current problem. The common name is Floyd's triangle.

**Learning point:** Understand the relationship between triangular row lengths and a continuous counter.

## 2. Start the Sequence at a Given Number

**Question:** Given `N` and a starting value `S`, print the same triangle beginning at `S`.

**Learning point:** The running state is initialized from input rather than a fixed constant.

## 3. Print a Decreasing-Length Cascade

**Question:** Print consecutive numbers, but make the first row contain `N` values, the next row `N - 1`, and continue until one value remains.

**Learning point:** The running counter remains continuous while the inner-loop bound decreases.

## 4. Print the Sum of Each Row

**Question:** Generate the same consecutive-number rows, but print the sum of the values in each row.

**Learning point:** Maintain a row-level accumulator and reset that accumulator at the start of each row, while keeping the sequence counter global.

## 5. Print the Final Number Without Generating the Pattern

**Question:** Given `N`, determine the final number that would appear in the triangle.

**Learning point:** The total number of positions is `N * (N + 1) / 2`, and the sequence begins at `1`.

## Interview-Style Follow-up Questions

### Why do we need a separate `number` variable?

Because the printed sequence must continue across rows, while the row and position counters restart for each new row.

### Where should `number` be initialized?

Before the outer loop, because its value must persist across all rows.

### Where should `number` be incremented?

Immediately after printing each number, so the next position receives the next consecutive value.

### Why does the inner loop run `row` times?

The problem defines row `r` to contain exactly `r` numbers.

### What is the final number printed?

`N * (N + 1) / 2`.

### What is the time complexity?

`O(N^2)`, because the program prints the triangular number of positions.

## Mastery Exercise

For `N = 6`, answer without executing the program:

1. How many values are printed in row 4?
2. What is the first value in row 5?
3. What is the last value in row 5?
4. What is the final value in the entire triangle?
5. What value does the running counter hold after the final increment?
6. Why must the running counter not be initialized inside the outer loop?
