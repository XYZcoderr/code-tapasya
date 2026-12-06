# Dry Run — The Observatory's Number Ladder

## Example Input

```text
4
```

The program must create four rows. Row `r` contains `r` copies of the value `r`.

## Detailed Execution

### Outer-loop iteration 1: row = 1

The inner loop runs from `count = 1` through `count = 1`.

| count | Is this the first value? | Separator printed? | Value printed |
|---:|---|---|---|
| 1 | Yes | No | `1` |

Completed row:

```text
1
```

### Outer-loop iteration 2: row = 2

The inner loop runs twice.

| count | Is this the first value? | Separator printed? | Value printed |
|---:|---|---|---|
| 1 | Yes | No | `2` |
| 2 | No | One space | `2` |

Completed row:

```text
2 2
```

### Outer-loop iteration 3: row = 3

The inner loop runs three times.

| count | Is this the first value? | Separator printed? | Value printed |
|---:|---|---|---|
| 1 | Yes | No | `3` |
| 2 | No | One space | `3` |
| 3 | No | One space | `3` |

Completed row:

```text
3 3 3
```

### Outer-loop iteration 4: row = 4

The inner loop runs four times.

| count | Is this the first value? | Separator printed? | Value printed |
|---:|---|---|---|
| 1 | Yes | No | `4` |
| 2 | No | One space | `4` |
| 3 | No | One space | `4` |
| 4 | No | One space | `4` |

Completed row:

```text
4 4 4 4
```

## Final Output

```text
1
2 2
3 3 3
4 4 4 4
```

## Operation Count

The inner loop executes:

- 1 time for row 1.
- 2 times for row 2.
- 3 times for row 3.
- 4 times for row 4.

Total printed values:

`1 + 2 + 3 + 4 = 10`

The program prints four newline characters, one after each completed row.

## Boundary Dry Run: N = 1

Input:

```text
1
```

Only row 1 is generated. The inner loop executes once and prints `1`.

Output:

```text
1
```

This confirms that the first row is handled without special-case code.
