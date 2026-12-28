# Detailed Dry Run — Volcanic Sensor Array

## Input

```text
2 2
```

- Required length: `L = 2`.
- Multiplier: `K = 2`.
- Candidate range: `10` through `99`.

## Candidate 36

Initial values:

- `remaining = 36`
- `digitProduct = 1`

| Iteration | Remaining before extraction | Extracted digit | Product after multiplication | Remaining after division |
|---:|---:|---:|---:|---:|
| 1 | 36 | 6 | 6 | 3 |
| 2 | 3 | 3 | 18 | 0 |

Now calculate:

\[
expectedValue=K\times digitProduct
\]

\[
expectedValue=2\times18=36
\]

Compare:

\[
candidate=36=expectedValue
\]

The candidate is printed.

## Candidate 48

Initial values:

- `remaining = 48`
- `digitProduct = 1`

| Iteration | Remaining before extraction | Extracted digit | Product after multiplication | Remaining after division |
|---:|---:|---:|---:|---:|
| 1 | 48 | 8 | 8 | 4 |
| 2 | 4 | 4 | 32 | 0 |

Now:

\[
expectedValue=2\times32=64
\]

Since `48` is not equal to `64`, the candidate is rejected.

## Candidate containing zero: 40

- Extract digit `0`: product becomes zero.
- Extract digit `4`: product remains zero.
- Expected value: `2 × 0 = 0`.
- Candidate: `40`.

The candidate is rejected.

## Complete result for the example

The loop checks every two-digit candidate. Only `36` satisfies the equation.

Output:

```text
36
```

## One-digit example

Input:

```text
1 1
```

Candidate range: `1` through `9`.

For each one-digit candidate `N`, the digit product is `N` itself.

The equation becomes:

\[
N=1\times N
\]

Every one-digit positive integer satisfies it.

Output:

```text
1
2
3
4
5
6
7
8
9
```

## Dry-run checklist

- [x] The candidate range has exactly the requested length.
- [x] Every digit is extracted once.
- [x] The product starts at one.
- [x] Repeated digits contribute repeatedly.
- [x] Zero makes the product zero.
- [x] The candidate is compared with `K × digitProduct`.
- [x] The search continues after a match.
