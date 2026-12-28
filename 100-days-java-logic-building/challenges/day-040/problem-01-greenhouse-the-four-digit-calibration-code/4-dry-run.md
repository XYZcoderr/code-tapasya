# Detailed Dry Run — Greenhouse Grid

## Input

```text
7
```

We need four distinct digits `a`, `b`, `c`, and `d` such that:

\[
a+b+c+d=7
\]

and:

\[
(10c+d)\bmod 4=0
\]

## Exhaustive baseline perspective

The baseline begins at `1000` and examines every four-digit number.

For each number, it extracts four digits and checks all conditions.

This is complete, but it checks 9,000 numbers even though most cannot possibly have digit sum seven.

## Reduced enumeration perspective

The optimized algorithm chooses only the first three digits.

The fourth digit is calculated:

\[
d=7-a-b-c
\]

### First valid prefix: 1, 0, 2

```text
a = 1
b = 0
c = 2
```

Derive:

```text
d = 7 - 1 - 0 - 2
d = 4
```

Checks:

- `d` is between zero and nine.
- `d` differs from `1`, `0`, and `2`.
- Final two digits are `24`.
- `24 % 4 == 0`.

The number is:

```text
1024
```

Print it.

### Prefix: 1, 0, 3

Derive:

```text
d = 7 - 1 - 0 - 3
d = 3
```

The final digit repeats `c`.

Reject the candidate.

### Prefix: 1, 2, 0

Derive:

```text
d = 7 - 1 - 2 - 0
d = 4
```

The final two digits are `04`, divisible by four.

The number is:

```text
1204
```

Print it.

### Prefix: 1, 2, 4

Derive:

```text
d = 7 - 1 - 2 - 4
d = 0
```

The final two digits are `40`, divisible by four.

The number is:

```text
1240
```

Print it.

### Prefix: 1, 4, 2

Derive:

```text
d = 7 - 1 - 4 - 2
d = 0
```

The final two digits are `20`, divisible by four.

The number is:

```text
1420
```

Print it.

The same process continues through all prefixes in ascending order.

## Final output

```text
1024
1204
1240
1420
2104
2140
4012
4120
```

## What was saved?

The exhaustive baseline considers 9,000 complete numbers.

The reduced approach considers at most 900 first-three-digit prefixes and derives the last digit.

The optimized algorithm is still complete because every valid number has exactly one first-three-digit prefix.

## Dry-run checklist

- [x] First digit is nonzero.
- [x] The first three digits are distinct.
- [x] The fourth digit is derived from the sum.
- [x] The derived digit is in the decimal range.
- [x] The derived digit is distinct.
- [x] The final two digits are divisible by four.
- [x] Output is generated in ascending order.
