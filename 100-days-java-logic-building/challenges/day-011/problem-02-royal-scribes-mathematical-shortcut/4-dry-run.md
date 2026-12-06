# Dry Run — The Royal Scribe's Mathematical Shortcut

We will trace both calculations independently, then compare their final values.

## Example: `N = 5`

Initial state:

- `n = 5`
- `iterativeSum = 0`

### Part A: Iterative calculation

The loop visits every integer from `1` through `5`.

| Iteration | `number` | `iterativeSum` before | Addition | `iterativeSum` after |
|---:|---:|---:|---|---:|
| 1 | 1 | 0 | `0 + 1` | 1 |
| 2 | 2 | 1 | `1 + 2` | 3 |
| 3 | 3 | 3 | `3 + 3` | 6 |
| 4 | 4 | 6 | `6 + 4` | 10 |
| 5 | 5 | 10 | `10 + 5` | 15 |

After the fifth iteration, the update changes `number` to `6`. The condition `6 <= 5` is false, so the loop ends.

Therefore:

$
iterativeSum = 15
$

### Part B: Formula calculation

Use:

$
formulaSum = \frac{N(N+1)}{2}
$

Substitute `N = 5`:

$
formulaSum = \frac{5(5+1)}{2}
$

$
= \frac{5 \times 6}{2}
$

$
= \frac{30}{2} = 15
$

Therefore:

$
formulaSum = 15
$

### Part C: Verification

Compare:

$
15 = 15
$

The condition is true, so the program prints `MATCH`.

Final output:

```text
15
15
MATCH
```

## Boundary dry run: `N = 1`

### Iterative method

- Start with `iterativeSum = 0`.
- Process `number = 1`.
- New sum: `0 + 1 = 1`.
- The next loop condition fails.

### Formula method

$
\frac{1(1+1)}{2} = \frac{2}{2} = 1
$

Both methods return `1`.

Output:

```text
1
1
MATCH
```

## Large-value arithmetic check

For:

$
N = 1{,}000{,}000{,}000
$

The formula gives:

$
\frac{1{,}000{,}000{,}000 \times 1{,}000{,}000{,}001}{2}
= 500{,}000{,}000{,}500{,}000{,}000
$

This value fits in Java `long`, but not in Java `int`.

The iterative loop would require one billion iterations. This input is useful for understanding the difference in work between the two methods, even though the required complete program still performs the loop.

## Self-check questions

1. Why do we calculate `iterativeSum` and `formulaSum` separately?
2. What is the formula result for `N = 10`?
3. Why is `long` necessary?
4. If the formula takes constant time, why is the complete program still linear time?
5. Why is `N * (N + 1)` always even?

**Answers:**  
1. To compare two independent implementations of the same mathematical result.  
2. `55`.  
3. The maximum sum exceeds the range of Java `int`.  
4. The required loop executes `N` times.  
5. One of two consecutive integers must be even.
