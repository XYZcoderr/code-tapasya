# Dry Run — The Signal Tower's Counting Cascade

## Example Input

```text
4
```

Initial state:

- `n = 4`
- `number = 1`

The outer loop generates rows 1 through 4. The inner loop executes once for row 1, twice for row 2, and so on.

## Row 1

At the beginning of row 1:

- `row = 1`
- `number = 1`

The inner loop executes once.

| count | Value printed | number after increment |
|---:|---:|---:|
| 1 | 1 | 2 |

Completed row:

```text
1
```

The next row begins with `number = 2`.

## Row 2

At the beginning of row 2:

- `row = 2`
- `number = 2`

The inner loop executes twice.

| count | Value printed | number after increment |
|---:|---:|---:|
| 1 | 2 | 3 |
| 2 | 3 | 4 |

Completed row:

```text
2 3
```

The next row begins with `number = 4`.

## Row 3

At the beginning of row 3:

- `row = 3`
- `number = 4`

The inner loop executes three times.

| count | Value printed | number after increment |
|---:|---:|---:|
| 1 | 4 | 5 |
| 2 | 5 | 6 |
| 3 | 6 | 7 |

Completed row:

```text
4 5 6
```

The next row begins with `number = 7`.

## Row 4

At the beginning of row 4:

- `row = 4`
- `number = 7`

The inner loop executes four times.

| count | Value printed | number after increment |
|---:|---:|---:|
| 1 | 7 | 8 |
| 2 | 8 | 9 |
| 3 | 9 | 10 |
| 4 | 10 | 11 |

Completed row:

```text
7 8 9 10
```

## Final Output

```text
1
2 3
4 5 6
7 8 9 10
```

## Running-State Summary

| After completing row | Values printed in that row | Next `number` |
|---:|---|---:|
| 1 | `1` | 2 |
| 2 | `2 3` | 4 |
| 3 | `4 5 6` | 7 |
| 4 | `7 8 9 10` | 11 |

The important observation is that `number` is not reset when a new row starts.

## Operation Count

The total number of inner-loop executions is:

`1 + 2 + 3 + 4 = 10`

Exactly ten numbers are printed. The running number starts at `1`, so the last printed number is `10`.

## Smallest-Input Dry Run

Input:

```text
1
```

- The outer loop runs once.
- The inner loop runs once.
- The program prints `1`.
- The running number becomes `2`, but no more positions remain.

Output:

```text
1
```
