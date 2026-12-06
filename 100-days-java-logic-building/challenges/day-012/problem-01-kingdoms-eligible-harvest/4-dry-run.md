# Dry Run — The Kingdom's Eligible Harvest

A dry run traces the loop and the counter after each condition check.

## Example 1: `L = 1`, `R = 10`, `K = 2`

Initial state:

- `count = 0`
- `number = 1`

The loop checks every integer through `10`.

| Step | Number | Remainder after division by 2 | Condition true? | Count |
|---:|---:|---:|---|---:|
| 1 | 1 | 1 | No | 0 |
| 2 | 2 | 0 | Yes | 1 |
| 3 | 3 | 1 | No | 1 |
| 4 | 4 | 0 | Yes | 2 |
| 5 | 5 | 1 | No | 2 |
| 6 | 6 | 0 | Yes | 3 |
| 7 | 7 | 1 | No | 3 |
| 8 | 8 | 0 | Yes | 4 |
| 9 | 9 | 1 | No | 4 |
| 10 | 10 | 0 | Yes | 5 |

After processing 10, the update changes `number` to 11. The condition `11 <= 10` is false, so the loop ends.

Final count: `5`.

Output:

```text
5
```

## Example 2: `L = 8`, `R = 12`, `K = 20`

| Number | `number % 20` | Qualifies? | Count |
|---:|---:|---|---:|
| 8 | 8 | No | 0 |
| 9 | 9 | No | 0 |
| 10 | 10 | No | 0 |
| 11 | 11 | No | 0 |
| 12 | 12 | No | 0 |

Final output:

```text
0
```

This verifies that a zero count is a valid result.

## Boundary example: `L = R = 6`, `K = 3`

Only one value is inspected:

- `6 % 3 = 0`
- The counter changes from `0` to `1`.
- The next loop condition fails.

Output:

```text
1
```

## Self-check questions

1. How many values are inspected from `L` through `R`?
2. Why does the counter remain unchanged when the condition is false?
3. What is the difference between `count++` and `count += number`?
4. What happens when no value is divisible by `K`?
5. Why is `number <= r` required?

**Answers:**  
1. `R - L + 1`.  
2. Only qualifying values should contribute to the count.  
3. The first adds one; the second adds the current value.  
4. The program prints zero.  
5. It includes the right endpoint.
