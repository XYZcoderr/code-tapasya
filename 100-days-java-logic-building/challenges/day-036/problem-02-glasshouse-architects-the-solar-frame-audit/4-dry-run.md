# Detailed Dry Run — Glasshouse Architects

## Input

```text
20 12
```

- Maximum hypotenuse: `H = 20`.
- Exact perimeter: `P = 12`.

The candidate ordering is:

\[
1\leq a\leq b<c\leq20
\]

A candidate must pass both:

\[
a^2+b^2=c^2
\]

and:

\[
a+b+c=12
\]

## Candidate: (3, 4, 5)

| Check | Calculation | Result |
|---|---|---|
| Side ordering | `3 <= 4 < 5` | Pass |
| Hypotenuse limit | `5 <= 20` | Pass |
| Right-triangle condition | `9 + 16 = 25` | Pass |
| Perimeter | `3 + 4 + 5 = 12` | Pass |

The candidate is printed.

## Candidate: (6, 8, 10)

| Check | Calculation | Result |
|---|---|---|
| Side ordering | `6 <= 8 < 10` | Pass |
| Hypotenuse limit | `10 <= 20` | Pass |
| Right-triangle condition | `36 + 64 = 100` | Pass |
| Perimeter | `6 + 8 + 10 = 24` | Fail |

The candidate is rejected because its perimeter is not twelve.

## Candidate: (5, 12, 13)

| Check | Calculation | Result |
|---|---|---|
| Side ordering | `5 <= 12 < 13` | Pass |
| Hypotenuse limit | `13 <= 20` | Pass |
| Right-triangle condition | `25 + 144 = 169` | Pass |
| Perimeter | `5 + 12 + 13 = 30` | Fail |

The candidate is rejected because its perimeter is not twelve.

## Final output

```text
3 4 5
```

The program continues searching after this match, ensuring that no other qualifying triple is missed.

## Dry-run checklist

- [x] The hypotenuse does not exceed `H`.
- [x] The shorter sides are in canonical order.
- [x] The Pythagorean equality is checked.
- [x] The exact perimeter is checked.
- [x] Both conditions must pass.
- [x] The search continues after a match.
