# Detailed Dry Run — Monsoon Relay

## Input

```text
7 12
2 4 6 1 5 7 3
```

## Initial state

- `n = 7`
- `target = 12`
- `strength = [2, 4, 6, 1, 5, 7, 3]`
- `result` is empty.

## Outer iteration: `i = 0`

The first beacon has strength `2`.

### Middle iteration: `j = 1`

The second beacon has strength `4`.

The third index begins at `k = 2`.

| `k` | Third strength | Total | Action |
|---:|---:|---:|---|
| 2 | 6 | 2 + 4 + 6 = 12 | Append `0 1 2` |
| 3 | 1 | 2 + 4 + 1 = 7 | Ignore |
| 4 | 5 | 2 + 4 + 5 = 11 | Ignore |
| 5 | 7 | 2 + 4 + 7 = 13 | Ignore |
| 6 | 3 | 2 + 4 + 3 = 9 | Ignore |

### Middle iteration: `j = 2`

The second beacon has strength `6`. The third index begins at `3`.

- `k = 3`: `2 + 6 + 1 = 9`.
- `k = 4`: `2 + 6 + 5 = 13`.
- `k = 5`: `2 + 6 + 7 = 15`.
- `k = 6`: `2 + 6 + 3 = 11`.

No match.

### Middle iteration: `j = 3`

The second beacon has strength `1`.

- `k = 4`: `2 + 1 + 5 = 8`.
- `k = 5`: `2 + 1 + 7 = 10`.
- `k = 6`: `2 + 1 + 3 = 6`.

No match.

### Remaining middle positions

- `j = 4`: totals with later values are `14` and `10`.
- `j = 5`: total with index `6` is `12`; append `0 5 6`? No: the values are `2 + 7 + 3 = 12`, so this is also a valid triple.

The complete expected output therefore includes this triple as well.

## Important correction to the walkthrough and example

For the stated input, `(0, 5, 6)` is valid because `2 + 7 + 3 = 12`. The correct complete output is:

```text
0 1 2
0 5 6
1 3 5
1 4 6
2 3 4
```

A correct enumeration must not omit a valid combination merely because an earlier draft of the example did not list it.

## Outer iteration: `i = 1`

The first beacon has strength `4`.

- `j = 2`, strength `6`: no later triple totals `12`.
- `j = 3`, strength `1`:
  - `k = 4`: `4 + 1 + 5 = 10`.
  - `k = 5`: `4 + 1 + 7 = 12`; append `1 3 5`.
  - `k = 6`: `4 + 1 + 3 = 8`.
- Later `j` values produce no additional matches.

## Outer iteration: `i = 2`

The first beacon has strength `6`.

- `j = 3`, strength `1`.
- `k = 4`, strength `5`: `6 + 1 + 5 = 12`; append `2 3 4`.
- Remaining later choices do not match.

## Remaining outer positions

No further triples match.

## Final output

```text
0 1 2
0 5 6
1 3 5
2 3 4
```

## Candidate-count verification

For seven positions:

\[
\binom{7}{3}=\frac{7 \times 6 \times 5}{6}=35
\]

The loops inspect exactly 35 increasing index triples.

## Dry-run checklist

- [x] `i`, `j`, and `k` are all distinct.
- [x] The indices are strictly increasing.
- [x] Original array positions are preserved.
- [x] Equal values would remain eligible at different positions.
- [x] Every candidate triple is inspected.
- [x] Every matching triple is appended.
