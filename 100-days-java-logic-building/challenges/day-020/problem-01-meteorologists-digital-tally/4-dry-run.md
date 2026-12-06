# Dry Run — The Meteorologist's Digital Tally

## Example A: A number containing zero in the middle

Input:

```text
50602
```

Initial values:

```text
number = 50602
sum = 0
```

| Step | `number` before processing | `number % 10` | `sum` after addition | `number / 10` |
|---:|---:|---:|---:|---:|
| 1 | 50602 | 2 | 2 | 5060 |
| 2 | 5060 | 0 | 2 | 506 |
| 3 | 506 | 6 | 8 | 50 |
| 4 | 50 | 0 | 8 | 5 |
| 5 | 5 | 5 | 13 | 0 |

The loop ends. Output:

```text
13
```

Zeros are processed like every other digit. They simply add zero to the accumulated sum.

## Example B: A single-digit number

Input:

```text
8
```

Initial state: `number = 8`, `sum = 0`.

One iteration:
- Extract `8 % 10 = 8`.
- Update `sum = 0 + 8 = 8`.
- Update `number = 8 / 10 = 0`.

Output:

```text
8
```

## Example C: Zero

Input:

```text
0
```

Initial state: `number = 0`, `sum = 0`.

The condition `number > 0` is false. No iteration runs.

Output:

```text
0
```

This is an example of a loop whose correct answer is already present in its initial state.

## Trace questions for learners

1. Why does `50602 % 10` return `2`?
2. Why does `50602 / 10` return `5060` rather than `5060.2`?
3. Why does the order of digit extraction not affect the sum?
4. What would happen if the division statement were removed?
5. Why is the loop condition `number > 0` rather than `number >= 0`?
6. At the end of the third iteration for `50602`, which digits have already contributed to `sum`?

## Answers

1. The remainder after division by 10 is the last decimal digit.
2. Both operands are integers, so Java performs integer division and discards the fractional part.
3. Addition is commutative and associative.
4. The same final digit would be processed repeatedly and the loop would not terminate.
5. At zero, dividing by 10 still gives zero, so `>= 0` would cause an infinite loop.
6. The digits `2`, `0`, and `6` have contributed, so the sum is `8`.
