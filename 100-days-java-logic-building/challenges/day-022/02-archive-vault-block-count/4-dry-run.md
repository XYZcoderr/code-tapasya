# Dry Run — The Archive Vault's Block-Size Audit

This trace follows the algorithm one candidate at a time and explains the role of the square-root boundary.

## Trace: N = 36

| Candidate | Divides 36? | Paired divisor | Contribution | Running count |
|---:|---|---:|---:|---:|
| 1 | Yes | 36 | +2 | 2 |
| 2 | Yes | 18 | +2 | 4 |
| 3 | Yes | 12 | +2 | 6 |
| 4 | Yes | 9 | +2 | 8 |
| 5 | No | — | +0 | 8 |
| 6 | Yes | 6 | +1 | 9 |

The candidate 6 pairs with itself. It contributes one distinct divisor, not two. The next candidate would be 7, which is beyond the square-root boundary, so the loop ends. The final answer is 9.

## Trace: N = 49

Successful candidates are 1 and 7:
- Candidate 1 pairs with 49, so add 2.
- Candidate 7 pairs with itself, so add 1.

The count is 3, corresponding to 1, 7, and 49.

