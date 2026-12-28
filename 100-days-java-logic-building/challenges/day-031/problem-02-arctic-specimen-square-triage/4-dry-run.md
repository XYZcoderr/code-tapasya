# Detailed Dry Run — Arctic Specimen Vault

## Input

```text
10 200
```

We need perfect squares in the interval whose digit sum is divisible by three.

## Step 1: Calculate the integer root interval

The smallest integer root whose square is at least `10` is `4`, because:

- `3 * 3 = 9`, which is below the interval.
- `4 * 4 = 16`, which is inside the interval.

The largest integer root whose square is at most `200` is `14`, because:

- `14 * 14 = 196`, which is inside the interval.
- `15 * 15 = 225`, which is above the interval.

Therefore:

- `firstRoot = 4`
- `lastRoot = 14`

## Step 2: Move to the first root divisible by three

`4 % 3 = 1`

The adjustment is:

`3 - 1 = 2`

So:

`firstEligibleRoot = 4 + 2 = 6`

The loop will visit:

`6, 9, 12`

It will not visit `7`, `8`, `10`, `11`, `13`, or `14`, because none is divisible by three.

## Step 3: Generate squares

| Root | Root divisible by 3? | Square | Inside `[10, 200]`? | Output |
|---:|---|---:|---|---|
| 6 | Yes | 36 | Yes | 36 |
| 9 | Yes | 81 | Yes | 81 |
| 12 | Yes | 144 | Yes | 144 |

The next root would be `15`, which is greater than `lastRoot = 14`, so the loop ends.

## Step 4: Verify the original digit-sum rule

Although the implementation does not need to recalculate digit sums, verify the generated values:

- `36`: digit sum `3 + 6 = 9`, divisible by three.
- `81`: digit sum `8 + 1 = 9`, divisible by three.
- `144`: digit sum `1 + 4 + 4 = 9`, divisible by three.

All generated values satisfy the original requirement.

## Final output

```text
36 81 144
```

## Boundary dry run: input 80 150

- `ceil(sqrt(80)) = 9`, because `8² = 64` and `9² = 81`.
- `floor(sqrt(150)) = 12`, because `12² = 144` and `13² = 169`.
- The first root, `9`, is already divisible by three.
- The loop visits roots `9` and `12`.
- Their squares are `81` and `144`.

Output:

```text
81 144
```

## No-answer dry run: input 2 8

- `ceil(sqrt(2)) = 2`.
- `floor(sqrt(8)) = 2`.
- The only possible integer root is `2`.
- The first multiple of three not smaller than `2` is `3`.
- `3` is greater than the last root `2`.
- The loop executes zero times.

The result remains empty, so the program prints:

```text
-1
```

## Loop invariant

At the beginning of each loop iteration:

- `root` is divisible by three.
- Every earlier positive multiple of three in the root interval has already been processed.
- Every generated square is within the requested interval.

Because the loop increments by three, the divisibility property remains true. Because it stops after `lastRoot`, the upper boundary is respected.

## Dry-run checklist

- [x] The first root is the ceiling of the lower square-root boundary.
- [x] The last root is the floor of the upper square-root boundary.
- [x] The first root is adjusted to a multiple of three.
- [x] The loop advances by three.
- [x] Each generated square is inside the interval.
- [x] The mathematical implication guarantees the digit-sum condition.
- [x] An empty root interval correctly produces `-1`.
