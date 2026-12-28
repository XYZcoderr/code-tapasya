# Detailed Dry Run — Museum Vault

## Input

```text
3
1 2 4
```

The input digits are distinct. The program starts with:

```text
used = [false, false, false]
validCount = 0
```

The recursion begins with:

```text
generate(0, -1)
```

The previous digit is `-1`, meaning no digit has been selected yet.

## First choice: 1

Choose `1` for position zero.

```text
partial sequence: [1]
used:              [true, false, false]
```

There is no previous digit, so no adjacency check is needed.

### Try 2 next

Calculate:

\[
|2-1|=1
\]

This pair is forbidden.

The algorithm skips this branch. It does not recurse further.

### Try 4 next

Calculate:

\[
|4-1|=3
\]

This pair is allowed.

Choose `4`:

```text
partial sequence: [1, 4]
```

The remaining digit is `2`.

Calculate:

\[
|2-4|=2
\]

The pair is allowed. The complete sequence is `142`.

Increment the count to one.

## Second choice: 2

After backtracking, the state is restored.

Choose `2` for position zero.

Try `1` next:

\[
|1-2|=1
\]

Reject this branch.

Try `4` next:

\[
|4-2|=2
\]

Allowed. The remaining digit is `1`.

\[
|1-4|=3
\]

Allowed. The complete sequence is `241`.

Increment the count to two.

## Third choice: 4

Choose `4` for position zero.

Try `1` next:

\[
|1-4|=3
\]

Allowed. The remaining digit is `2`.

\[
|2-1|=1
\]

Reject the branch.

Try `2` next:

\[
|2-4|=2
\]

Allowed. The remaining digit is `1`.

\[
|1-2|=1
\]

Reject the branch.

No valid permutation begins with `4`.

## Final count

The valid sequences are:

```text
142
241
```

The program prints only their count:

```text
2
```

## Dry-run checklist

- [x] Every digit is used exactly once.
- [x] The first position has no previous digit.
- [x] Each new digit is compared with the immediately previous digit.
- [x] Both directions of difference one are rejected.
- [x] Invalid partial branches are pruned.
- [x] Only complete valid permutations increase the count.
- [x] State is restored after recursion.
