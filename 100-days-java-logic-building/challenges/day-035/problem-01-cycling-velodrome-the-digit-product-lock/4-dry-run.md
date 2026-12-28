# Detailed Dry Run — Cycling Velodrome

## Search rule

For a two-digit number `N`:

\[
N=2\times(\text{tens digit})\times(\text{units digit})
\]

The program examines every integer from 10 through 99.

## Candidate: 24

| Step | Value |
|---|---:|
| Candidate | 24 |
| Tens digit: `24 / 10` | 2 |
| Units digit: `24 % 10` | 4 |
| Product of digits | 8 |
| Twice the product | 16 |
| Compare `24 == 16` | false |

Candidate `24` is rejected.

## Candidate: 36

| Step | Value |
|---|---:|
| Candidate | 36 |
| Tens digit: `36 / 10` | 3 |
| Units digit: `36 % 10` | 6 |
| Product of digits | 18 |
| Twice the product | 36 |
| Compare `36 == 36` | true |

Candidate `36` is printed, and `found` becomes `true`.

## Candidate: 48

| Step | Value |
|---|---:|
| Candidate | 48 |
| Tens digit | 4 |
| Units digit | 8 |
| Product of digits | 32 |
| Twice the product | 64 |
| Compare `48 == 64` | false |

Candidate `48` is rejected.

## Full search result

The loop continues through every candidate from `10` to `99`. Only `36` satisfies the equation.

Output:

```text
36
```

## Dry-run checklist

- [x] The search begins at 10.
- [x] The search includes 99.
- [x] Tens and units digits are extracted correctly.
- [x] The equation is evaluated using the original candidate.
- [x] The search continues after a match.
- [x] The output is in increasing order.
