# Detailed Dry Run — Orbit Rescue

## Input

```text
6 10
2 8 4 6 5 5
```

## Initial state

- `n = 6`
- `target = 10`
- `mass = [2, 8, 4, 6, 5, 5]`
- `result` is empty.

## Outer-loop iteration: `i = 0`

The first crate has mass `2`. The inner loop starts at `j = 1`.

| `j` | Partner mass | Calculation | Result |
|---:|---:|---|---|
| 1 | 8 | 2 + 8 = 10 | Append `0 1` |
| 2 | 4 | 2 + 4 = 6 | Ignore |
| 3 | 6 | 2 + 6 = 8 | Ignore |
| 4 | 5 | 2 + 5 = 7 | Ignore |
| 5 | 5 | 2 + 5 = 7 | Ignore |

Current output:

```text
0 1
```

## Outer-loop iteration: `i = 1`

The first crate has mass `8`. The inner loop starts at `j = 2`.

| `j` | Partner mass | Calculation | Result |
|---:|---:|---|---|
| 2 | 4 | 8 + 4 = 12 | Ignore |
| 3 | 6 | 8 + 6 = 14 | Ignore |
| 4 | 5 | 8 + 5 = 13 | Ignore |
| 5 | 5 | 8 + 5 = 13 | Ignore |

Output remains:

```text
0 1
```

## Outer-loop iteration: `i = 2`

The first crate has mass `4`. The inner loop starts at `j = 3`.

| `j` | Partner mass | Calculation | Result |
|---:|---:|---|---|
| 3 | 6 | 4 + 6 = 10 | Append `2 3` |
| 4 | 5 | 4 + 5 = 9 | Ignore |
| 5 | 5 | 4 + 5 = 9 | Ignore |

Current output:

```text
0 1
2 3
```

## Outer-loop iteration: `i = 3`

The first crate has mass `6`.

- `j = 4`: `6 + 5 = 11`, ignore.
- `j = 5`: `6 + 5 = 11`, ignore.

## Outer-loop iteration: `i = 4`

The first crate has mass `5`.

- `j = 5`: `5 + 5 = 10`, append `4 5`.

Current output:

```text
0 1
2 3
4 5
```

## Outer-loop iteration: `i = 5`

There is no later position. The inner loop performs zero iterations.

## Final output

```text
0 1
2 3
4 5
```

## Pair-count verification

For six positions, the expected number of candidate pairs is:

\[
\frac{6 \times 5}{2}=15
\]

The dry run examines exactly fifteen pairs.

## Boundary verification

- `i` ranges from `0` through `N - 1`.
- `j` begins at `i + 1`.
- The largest possible `j` is `N - 1`.
- No self-pair is generated.
- No reverse pair is generated.
- The final position has no partner after it, which is correct.

## Dry-run checklist

- [x] Every pair uses distinct indices.
- [x] Only the `i < j` representation is generated.
- [x] Duplicate values at different indices remain eligible.
- [x] All candidate pairs are examined.
- [x] The algorithm does not stop at the first match.
- [x] Output follows increasing `i`, then increasing `j`.
