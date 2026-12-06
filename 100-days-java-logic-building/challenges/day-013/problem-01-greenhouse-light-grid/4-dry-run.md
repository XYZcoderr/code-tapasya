# Dry Run — The Greenhouse Light Grid

We will trace the loop variables and output for `R = 2` and `C = 3`.

## Initial input

```text
2 3
```

- `rows = 2`
- `columns = 3`

## Step-by-step execution

### Outer iteration 1: `row = 1`

The inner loop starts at `column = 1`.

| Inner iteration | `row` | `column` | Action | Current line |
|---:|---:|---:|---|---|
| 1 | 1 | 1 | Print `*` | `*` |
| 2 | 1 | 2 | Print space, then `*` | `* *` |
| 3 | 1 | 3 | Print space, then `*` | `* * *` |

The inner loop ends. The program prints a newline.

### Outer iteration 2: `row = 2`

The inner loop is initialized again, so `column` starts at 1.

| Inner iteration | `row` | `column` | Action | Current line |
|---:|---:|---:|---|---|
| 1 | 2 | 1 | Print `*` | `*` |
| 2 | 2 | 2 | Print space, then `*` | `* *` |
| 3 | 2 | 3 | Print space, then `*` | `* * *` |

The inner loop ends. The program prints another newline.

The outer loop advances to `row = 3`. The condition `3 <= 2` is false, so execution ends.

## Final output

```text
* * *
* * *
```

## Iteration count

- Outer loop: 2 executions.
- Inner loop: 3 executions for each outer iteration.
- Total inner-loop executions: `2 × 3 = 6`.
- Total stars printed: 6.

## Boundary dry run: `R = 1`, `C = 1`

The outer loop executes once. The inner loop executes once. One star is printed, followed by a newline.

Output:

```text
*
```

## Self-check questions

1. How many times does the outer loop execute?
2. How many times does the inner loop execute for each row?
3. How many stars are printed in total?
4. Why does the column variable start at 1 again for the second row?
5. Where should the newline statement be placed?

**Answers:**  
1. `R` times.  
2. `C` times.  
3. `R × C` stars.  
4. The inner loop is initialized again for each outer iteration.  
5. Immediately after the inner loop, inside the outer loop.
