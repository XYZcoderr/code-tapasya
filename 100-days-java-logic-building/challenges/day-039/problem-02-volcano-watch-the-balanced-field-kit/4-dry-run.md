# Detailed Dry Run — Volcano Watch

## Input

```text
3 15
2 2 5
3 3 6 8
2 4 7
```

The categories are:

```text
Category 1: [2, 5]
Category 2: [3, 6, 8]
Category 3: [4, 7]
```

The target is fifteen.

## Precompute minimum remaining weights

Category minimums:

```text
Category 1: 2
Category 2: 3
Category 3: 4
```

Suffix minimums:

```text
minimumRemaining[3] = 0
minimumRemaining[2] = 4
minimumRemaining[1] = 3 + 4 = 7
minimumRemaining[0] = 2 + 3 + 4 = 9
```

## Precompute maximum remaining weights

Category maximums:

```text
Category 1: 5
Category 2: 8
Category 3: 7
```

Suffix maximums:

```text
maximumRemaining[3] = 0
maximumRemaining[2] = 7
maximumRemaining[1] = 8 + 7 = 15
maximumRemaining[0] = 5 + 8 + 7 = 20
```

At the root, the possible total lies between nine and twenty. The target fifteen is inside the interval, so search continues.

## Branch 1: Choose 2 from category 1

Current state:

```text
categoryIndex = 1
currentSum = 2
```

The remaining contribution is between seven and fifteen.

Possible final total:

```text
2 + 7 = 9
2 + 15 = 17
```

Target fifteen is still possible.

### Choose 3 from category 2

Current sum:

```text
2 + 3 = 5
```

Only category three remains. Its possible contribution is between four and seven.

Possible final total:

```text
9 through 12
```

The target fifteen is above the maximum. This branch is pruned.

### Choose 6 from category 2

Current sum:

```text
2 + 6 = 8
```

Category three contributes either four or seven.

Possible totals:

```text
12 through 15
```

The target remains possible.

Choose four:

```text
2 + 6 + 4 = 12
```

Not valid.

Choose seven:

```text
2 + 6 + 7 = 15
```

Valid selection:

```text
2 6 7
```

### Choose 8 from category 2

Current sum:

```text
2 + 8 = 10
```

The remaining category contributes four or seven.

Both final totals exceed fifteen or equal? 

- `10 + 4 = 14`
- `10 + 7 = 17`

The target is not reached, but the interval `[14, 17]` contains fifteen. The branch is explored. Neither final choice produces fifteen.

## Branch 2: Choose 5 from category 1

Current state:

```text
categoryIndex = 1
currentSum = 5
```

The remaining contribution is between seven and fifteen.

Possible final total:

```text
12 through 20
```

Target fifteen is possible.

### Choose 3 from category 2

Current sum:

```text
5 + 3 = 8
```

Category three contributes four or seven.

- `8 + 4 = 12`
- `8 + 7 = 15`

The second selection is valid:

```text
5 3 7
```

### Choose 6 from category 2

Current sum:

```text
5 + 6 = 11
```

Category three contributes four or seven.

- `11 + 4 = 15`
- `11 + 7 = 18`

The first selection is valid:

```text
5 6 4
```

### Choose 8 from category 2

Current sum:

```text
5 + 8 = 13
```

The smallest remaining contribution is four.

The minimum possible total is seventeen, greater than fifteen. The branch is pruned.

## Final output

```text
2 6 7
5 3 7
5 6 4
```

## Important observation

A bound can prove that a branch is impossible, but a bound inside the target interval does not prove that a solution exists.

For example, the interval `[14, 17]` contains fifteen, but the actual category choices may only produce fourteen and seventeen.

The algorithm must still explore the remaining choices.

## Dry-run checklist

- [x] Each category is sorted independently.
- [x] Minimum suffix sums are precomputed.
- [x] Maximum suffix sums are precomputed.
- [x] Exactly one value is selected per category.
- [x] Pruning uses only unprocessed categories.
- [x] A branch is rejected only when the target is outside its possible interval.
- [x] Complete selections are printed in lexicographic order.
