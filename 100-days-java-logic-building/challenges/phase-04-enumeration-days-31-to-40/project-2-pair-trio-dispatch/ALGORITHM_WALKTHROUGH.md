# Algorithm Walkthrough

## Pair enumeration

For every first index `i`, choose only later indices `j`. This generates each unordered pair of positions exactly once.

Time is `O(N²)` because the number of pairs is `N(N-1)/2`.

## Triple enumeration

For every `i`, choose `j > i`; for every such pair choose `k > j`. This generates each unordered triple of positions exactly once.

Time is `O(N³)` in the worst case. The exact number of candidates is `N(N-1)(N-2)/6`.

## Dry run — pair

Weights: `[2, 8, 4, 6, 5]`, target: `10`.

| i | j | Values | Sum | Decision |
|---:|---:|---|---:|---|
| 0 | 1 | 2 + 8 | 10 | Emit `(0,1)` |
| 0 | 2 | 2 + 4 | 6 | Reject |
| 0 | 3 | 2 + 6 | 8 | Reject |
| 0 | 4 | 2 + 5 | 7 | Reject |
| 1 | 2 | 8 + 4 | 12 | Reject |
| 1 | 3 | 8 + 6 | 14 | Reject |
| 1 | 4 | 8 + 5 | 13 | Reject |
| 2 | 3 | 4 + 6 | 10 | Emit `(2,3)` |
| 2 | 4 | 4 + 5 | 9 | Reject |
| 3 | 4 | 6 + 5 | 11 | Reject |

## Duplicate-value lesson

Input `[4, 4, 7]`, target `8` has one valid index pair `(0,1)`. The two fours are different items. A value-only set could accidentally erase that distinction.

## Optimization lens: sort + two pointers

For pair search, sort value-index records by value. Fix one record, then move a left and right pointer based on whether the sum is too small or too large. This can reduce search time to `O(N log N)` including sorting, but the implementation must preserve original indices and handle equal values carefully. It is a useful next exercise after the direct version is understood.

## Correctness

Coverage follows from the nested loops covering every increasing index tuple. Soundness follows from checking the exact sum before emitting. Strictly increasing indices guarantee distinct positions and prevent duplicate orderings.
