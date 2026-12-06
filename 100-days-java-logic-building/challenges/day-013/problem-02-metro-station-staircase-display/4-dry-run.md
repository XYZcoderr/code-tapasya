# Dry Run — The Metro Station Staircase Display

We will trace the program for `N = 4`.

## Initial input

```text
4
```

The outer loop selects rows `1`, `2`, `3`, and `4`.

## Detailed trace

| Outer row | Inner-loop values of `column` | Stars printed in this row |
|---:|---|---:|
| 1 | 1 | 1 |
| 2 | 1, 2 | 2 |
| 3 | 1, 2, 3 | 3 |
| 4 | 1, 2, 3, 4 | 4 |

### Row 1

- `row = 1`
- Inner loop runs for `column = 1`.
- One star is printed.
- Inner loop ends.
- Newline is printed.

Output so far:

```text
*
```

### Row 2

- `row = 2`
- Inner loop runs for `column = 1` and `column = 2`.
- Two stars are printed with one space between them.
- Newline is printed.

Output so far:

```text
*
* *
```

### Row 3

The inner loop runs three times and prints:

```text
* * *
```

### Row 4

The inner loop runs four times and prints:

```text
* * * *
```

## Final output

```text
*
* *
* * *
* * * *
```

## Total inner-loop executions

$
1 + 2 + 3 + 4 = 10
$

The program prints ten stars in total.

For a general height `N`:

$
1 + 2 + \cdots + N = \frac{N(N+1)}{2}
$

## Boundary dry run: `N = 1`

- Outer loop executes for row 1.
- Inner loop executes once.
- One star is printed.
- The next outer-loop condition fails.

Output:

```text
*
```

## Self-check questions

1. What is the inner-loop limit for row 3?
2. How many stars are printed for `N = 5`?
3. Why is the total not simply `N`?
4. What happens if the inner-loop condition is `column <= n`?
5. Where does the newline belong?

**Answers:**  
1. `column <= 3`.  
2. `5 × 6 / 2 = 15`.  
3. Each row prints a different number of stars.  
4. Every row prints `N` stars, producing a rectangle.  
5. After the inner loop, inside the outer loop.
