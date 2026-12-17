# Dry Run — The Tidal Observatory's Array Layouts

This trace follows the algorithm one candidate at a time and explains the role of the square-root boundary.

## Trace: N = 36

The first pass checks candidates while candidate ≤ 36 / candidate.

| Candidate | 36 % candidate | Action |
|---:|---:|---|
| 1 | 0 | Print 1 |
| 2 | 0 | Print 2 |
| 3 | 0 | Print 3 |
| 4 | 0 | Print 4 |
| 5 | 1 | Print nothing |
| 6 | 0 | Print 6 |

The next candidate is 7. The condition 7 ≤ 36 / 7 is false because integer division gives 5. The first pass ends.

The second pass starts at 6 and moves downward:

| Candidate | Paired divisor 36 / candidate | Action |
|---:|---:|---|
| 6 | 6 | Skip: this is the square-root midpoint already printed |
| 5 | — | Not a divisor |
| 4 | 9 | Print 9 |
| 3 | 12 | Print 12 |
| 2 | 18 | Print 18 |
| 1 | 36 | Print 36 |

The final line is:

```text
1 2 3 4 6 9 12 18 36
```

