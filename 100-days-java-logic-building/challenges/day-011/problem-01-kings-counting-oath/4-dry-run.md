# Dry Run — The King's Counting Oath

A dry run means executing the program manually, statement by statement, while tracking the values of important variables. It helps us verify the algorithm before trusting the code.

## Example: `N = 5`

Initial state:

- `n = 5`
- `sum = 0`
- `number` starts at `1`

The loop condition is `number <= n`.

### Iteration table

| Iteration | `number` before body | Condition | Printed value | `sum` before | `sum` after |
|---:|---:|---|---:|---:|---:|
| 1 | 1 | `1 <= 5` → true | 1 | 0 | 1 |
| 2 | 2 | `2 <= 5` → true | 2 | 1 | 3 |
| 3 | 3 | `3 <= 5` → true | 3 | 3 | 6 |
| 4 | 4 | `4 <= 5` → true | 4 | 6 | 10 |
| 5 | 5 | `5 <= 5` → true | 5 | 10 | 15 |

After the fifth body execution, the update changes `number` from `5` to `6`.

The next condition check is:

$
6 \leq 5 \quad \Rightarrow \quad false
$

The loop ends.

### Output construction

The first line is built as follows:

| Iteration | Separator printed first? | Value printed |
|---:|---|---:|
| 1 | No | 1 |
| 2 | Yes | 2 |
| 3 | Yes | 3 |
| 4 | Yes | 4 |
| 5 | Yes | 5 |

The second line prints the final accumulator value, `15`.

Final output:

```text
1 2 3 4 5
15
```

## Boundary dry run: `N = 1`

Initial state: `sum = 0`, `number = 1`.

- `1 <= 1` is true.
- The program prints `1`.
- The sum becomes `0 + 1 = 1`.
- The update makes `number = 2`.
- `2 <= 1` is false.

Output:

```text
1
1
```

This boundary case is important because it confirms that the smallest valid input is processed exactly once.

## Trace the loop count

For `N = 5`, the body runs for the values:

$
1, 2, 3, 4, 5
$

That is exactly five executions. In general, the loop executes exactly `N` times because it begins at `1`, increases by one, and includes `N`.

## Self-check questions

1. What would the first output line contain if the condition were `number < n`?
2. Why must `sum` be initialized before the loop?
3. What would the final sum be for `N = 3`?
4. After the final iteration for `N = 5`, what value does `number` hold when the condition is checked again?

**Answers:**  
1. `1 2 3 4` — the final value would be omitted.  
2. So the accumulated result is preserved across iterations.  
3. `6`.  
4. `6`.
