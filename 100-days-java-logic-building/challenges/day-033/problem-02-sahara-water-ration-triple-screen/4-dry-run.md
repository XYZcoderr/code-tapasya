# Detailed Dry Run — Sahara Water Ledger

## Input

```text
7 12
2 4 6 1 5 7 3
```

## Step 1: Attach original indices

| Original index | Value |
|---:|---:|
| 0 | 2 |
| 1 | 4 |
| 2 | 6 |
| 3 | 1 |
| 4 | 5 |
| 5 | 7 |
| 6 | 3 |

## Step 2: Sort by value, retaining identity

| Sorted position | Value | Original index |
|---:|---:|---:|
| 0 | 1 | 3 |
| 1 | 2 | 0 |
| 2 | 3 | 6 |
| 3 | 4 | 1 |
| 4 | 5 | 4 |
| 5 | 6 | 2 |
| 6 | 7 | 5 |

Target: `12`.

## Step 3: Fix sorted position `i = 0`

Fixed value: `1`.

Lower bound:

`1 + 2 + 3 = 6`, which is not greater than `12`.

Upper bound:

`1 + 6 + 7 = 14`, which is not less than `12`.

The search is feasible.

Pointers:

- `left = 1`, value `2`
- `right = 6`, value `7`

Current sum:

`1 + 2 + 7 = 10`

Too small. Move `left` right.

Now:

- `left = 2`, value `3`
- `right = 6`, value `7`

Sum:

`1 + 3 + 7 = 11`

Too small. Move `left` right.

Now:

- `left = 3`, value `4`
- `right = 6`, value `7`

Sum:

`1 + 4 + 7 = 12`

Match found.

Original indices are:

- Value `1`: index `3`
- Value `4`: index `1`
- Value `7`: index `5`

Normalize them:

`(1, 3, 5)`

Record this triple.

The endpoint values `5` and `6` each occur once in this remaining interval, so this produces one additional match.

Original indices:

- Value `1`: index `3`
- Value `5`: index `4`
- Value `6`: index `2`

Normalized:

`(2, 3, 4)`

Record it. Then move both pointers inward; they meet, so this fixed-value search ends.

## Step 4: Fix sorted position `i = 1`

Fixed value: `2`.

Lower bound:

`2 + 3 + 4 = 9`, not too large.

Upper bound:

`2 + 6 + 7 = 15`, not too small.

Pointers begin at values `3` and `7`.

Sum:

`2 + 3 + 7 = 12`

Match found.

Original indices:

- Value `2`: index `0`
- Value `3`: index `6`
- Value `7`: index `5`

Normalized:

`(0, 5, 6)`

Record it. Move both pointers inward.

Next sum:

`2 + 4 + 6 = 12`

Match found.

Original indices:

- Value `2`: index `0`
- Value `4`: index `1`
- Value `6`: index `2`

Normalized:

`(0, 1, 2)`

Record it. Move both pointers inward; the search ends.

## Step 5: Remaining fixed positions

For `i = 2`, fixed value `3`:

- Lower bound: `3 + 4 + 5 = 12`.
- Upper bound: `3 + 6 + 7 = 16`.
- The two-pointer scan finds no additional pair.

For later fixed values, the lower bound eventually exceeds the target, and the outer loop can stop.

## Step 6: Sort answers by original indices

Collected answers, in discovery order:

- `(1, 3, 5)`
- `(2, 3, 4)`
- `(0, 5, 6)`
- `(0, 1, 2)`

After lexicographic sorting:

- `(0, 1, 2)`
- `(0, 5, 6)`
- `(1, 3, 5)`
- `(2, 3, 4)`

## Final output

```text
0 1 2
0 5 6
1 3 5
2 3 4
```

## Bound-pruning example

Suppose the sorted values are:

`[10, 20, 30, 40, 50]`

and the target is `25`.

For `i = 0`, the smallest possible triple sum is:

`10 + 20 + 30 = 60`

Since `60 > 25`, no triple beginning with `10` can work. Every later fixed value is at least `10`, so no later triple can work either. The outer loop can stop immediately.

## Dry-run checklist

- [x] Original indices remain attached to values during sorting.
- [x] The fixed position is smaller than both pointer positions.
- [x] Lower and upper bounds are applied before the two-pointer scan.
- [x] Pointer movements follow the sorted-sum direction.
- [x] Each discovered triple is converted to increasing original indices.
- [x] The final answer list is sorted according to the required output order.
