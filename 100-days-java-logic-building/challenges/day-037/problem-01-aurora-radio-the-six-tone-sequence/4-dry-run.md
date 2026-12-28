# Detailed Dry Run — Aurora Radio

## Input

```text
3
2 5 8
```

After sorting, the digits are:

```text
[2, 5, 8]
```

Initially:

```text
sequence = [_, _, _]
used     = [false, false, false]
```

## Branch 1: Choose 2 for position 0

Mark the first digit as used:

```text
sequence = [2, _, _]
used     = [true, false, false]
```

### Choose 5 for position 1

```text
sequence = [2, 5, _]
used     = [true, true, false]
```

Only `8` remains available.

Choose `8`:

```text
sequence = [2, 5, 8]
used     = [true, true, true]
```

All positions are filled. Print:

```text
258
```

Return to the previous call and unmark `8`.

### Choose 8 for position 1

After restoring the previous state:

```text
sequence = [2, _, _]
used     = [true, false, false]
```

Choose `8`:

```text
sequence = [2, 8, _]
used     = [true, false, true]
```

The remaining digit is `5`.

Choose `5`, complete the sequence, and print:

```text
285
```

After this branch finishes, unmark `5` and then unmark `8` as the recursion returns.

## Branch 2: Choose 5 for position 0

The state has been restored:

```text
sequence = [_, _, _]
used     = [false, false, false]
```

Choose `5`:

```text
sequence = [5, _, _]
used     = [false, true, false]
```

The remaining choices are `2` and `8`.

They produce:

```text
528
582
```

## Branch 3: Choose 8 for position 0

The state is restored again.

Choose `8`:

```text
sequence = [8, _, _]
used     = [false, false, true]
```

The remaining choices are `2` and `5`.

They produce:

```text
825
852
```

## Final output

```text
258
285
528
582
825
852
```

## State restoration is essential

After every recursive branch, the selected digit must become available again.

If `used[i] = false` is omitted, the next branch starts with an incorrect state and some permutations disappear.

## Dry-run checklist

- [x] Input digits are sorted.
- [x] Each digit is selected only when unused.
- [x] A selected digit is marked before recursion.
- [x] A selected digit is unmarked after recursion.
- [x] A sequence is printed only when all positions are filled.
- [x] Every permutation appears exactly once.
- [x] Output is lexicographically ordered.
