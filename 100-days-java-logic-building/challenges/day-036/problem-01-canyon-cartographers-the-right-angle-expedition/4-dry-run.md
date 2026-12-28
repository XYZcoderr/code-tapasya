# Detailed Dry Run — Canyon Cartographers

## Input

```text
10
```

The maximum allowed hypotenuse is `H = 10`.

The program searches:

\[
1\leq a\leq b<c\leq10
\]

## Candidate triple: (3, 4, 5)

When the loops reach:

- `c = 5`
- `a = 3`
- `b = 4`

The calculations are:

| Expression | Value |
|---|---:|
| `a * a` | 9 |
| `b * b` | 16 |
| `a * a + b * b` | 25 |
| `c * c` | 25 |
| Equality | true |

The program prints:

```text
3 4 5
```

## Candidate triple: (3, 3, 5)

For the same hypotenuse, consider `a = 3`, `b = 3`.

| Expression | Value |
|---|---:|
| `a * a` | 9 |
| `b * b` | 9 |
| Sum | 18 |
| `c * c` | 25 |
| Equality | false |

The candidate is rejected.

## Candidate triple: (6, 8, 10)

Later, the outer loop reaches `c = 10`.

When `a = 6` and `b = 8`:

| Expression | Value |
|---|---:|
| `a * a` | 36 |
| `b * b` | 64 |
| Sum | 100 |
| `c * c` | 100 |
| Equality | true |

The program prints:

```text
6 8 10
```

## Why (8, 6, 10) is not checked

The loop for `b` begins at `a`. When `a = 6`, `b` can reach 8. When `a = 8`, `b` cannot go backward to 6.

The same triangle is therefore represented only once.

## Final output

```text
3 4 5
6 8 10
```

## Dry-run checklist

- [x] `c` never exceeds the supplied limit.
- [x] `a` and `b` are positive.
- [x] `a <= b`.
- [x] `b < c`.
- [x] The square equation is evaluated correctly.
- [x] Non-primitive triples are retained.
- [x] Output order follows the loop order.
