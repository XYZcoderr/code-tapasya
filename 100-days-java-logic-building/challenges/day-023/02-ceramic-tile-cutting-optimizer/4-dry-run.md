# Dry Run — The Ceramic Tile Cutting Optimizer

The following traces show how the Euclidean transformations preserve the greatest common divisor and how the final value is used.

## Trace: A = 84, B = 60

Euclid's algorithm:

| Iteration | A | B | A % B | Updated pair |
|---:|---:|---:|---:|---|
| Start | 84 | 60 | — | (84, 60) |
| 1 | 84 | 60 | 24 | (60, 24) |
| 2 | 60 | 24 | 12 | (24, 12) |
| 3 | 24 | 12 | 0 | (12, 0) |

The GCD is 12.

Now use the original dimensions:
- Tiles along A = 84 / 12 = 7.
- Tiles along B = 60 / 12 = 5.

The program prints:

```text
12 7 5
```

## Trace: A = 17, B = 29

The Euclidean transformations eventually produce (1, 0), so G = 1. The tile counts are 17 / 1 = 17 and 29 / 1 = 29. The output is `1 17 29`.

## Trace: A = 25, B = 25

The first remainder is zero, so G = 25. Each original dimension divided by 25 gives one tile length. The output is `25 1 1`.
