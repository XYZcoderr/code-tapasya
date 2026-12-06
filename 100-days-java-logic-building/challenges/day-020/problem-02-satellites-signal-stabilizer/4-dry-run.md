# Dry Run — The Satellite's Signal Stabilizer

## Example A: Multiple transformations

Input:

```text
9875
```

Initial state:

```text
number = 9875
```

### Pass 1: digit sum of 9875

| Step | Remaining | Extracted digit | Running sum |
|---:|---:|---:|---:|
| 1 | 9875 | 5 | 5 |
| 2 | 987 | 7 | 12 |
| 3 | 98 | 8 | 20 |
| 4 | 9 | 9 | 29 |

After the inner loop:

```text
number = 29
```

### Pass 2: digit sum of 29

| Step | Remaining | Extracted digit | Running sum |
|---:|---:|---:|---:|
| 1 | 29 | 9 | 9 |
| 2 | 2 | 2 | 11 |

After the inner loop:

```text
number = 11
```

### Pass 3: digit sum of 11

| Step | Remaining | Extracted digit | Running sum |
|---:|---:|---:|---:|
| 1 | 11 | 1 | 1 |
| 2 | 1 | 1 | 2 |

After the inner loop:

```text
number = 2
```

The outer condition is now false.

Output:

```text
2
```

## Example B: A value that needs one transformation

Input:

```text
456
```

First pass:

```text
4 + 5 + 6 = 15
```

Second pass:

```text
1 + 5 = 6
```

Output:

```text
6
```

## Example C: Already stable

Input:

```text
7
```

The outer condition `number >= 10` is false immediately.

Output:

```text
7
```

No digit-sum pass is needed.

## Example D: Zero

Input:

```text
0
```

The outer condition is false. Zero is already a one-digit number.

Output:

```text
0
```

## State-tracking exercise

For input `1999`, complete this table before checking the answer:

| Pass | Starting number | Digit sum | New number |
|---:|---:|---:|---:|
| 1 | 1999 | ? | ? |
| 2 | ? | ? | ? |
| 3 | ? | ? | ? |

### Answer

| Pass | Starting number | Digit sum | New number |
|---:|---:|---:|---:|
| 1 | 1999 | 28 | 28 |
| 2 | 28 | 10 | 10 |
| 3 | 10 | 1 | 1 |

Final output: `1`.

## Questions to test understanding

1. Why does the inner loop use `remaining > 0`?
2. Why does the outer loop use `number >= 10`?
3. Why is `sum` initialized inside the outer loop?
4. Why does the inner loop use a copy rather than modifying `number`?
5. What is the inner-loop invariant?
6. What is the outer-loop invariant?
7. Why must the process terminate?

## Answers

1. The inner loop must continue while there are unprocessed digits.
2. Every non-negative integer at least 10 has two or more digits.
3. Each pass needs a fresh digit sum.
4. The original current value must remain available until its digit sum has been completed.
5. Accumulated digits plus remaining digits' sum equals the digit sum at the start of the pass.
6. `number` is exactly the result of applying the required digit-sum transformation the number of times already completed.
7. Every transformation of a multi-digit positive integer produces a smaller non-negative integer.
