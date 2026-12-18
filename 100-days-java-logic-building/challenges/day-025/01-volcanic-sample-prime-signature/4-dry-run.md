# Dry Run — The Volcanic Sample's Prime Signature

Follow the changing remainder carefully. The factors already removed and the remaining value always reconstruct the original input.

## Trace: N = 360

Start with `remaining = 360`.

| Candidate | Is it a divisor? | Factors printed now | New remaining |
|---:|---|---|---:|
| 2 | Yes | 2, 2, 2 | 45 |
| 3 | Yes | 3, 3 | 5 |
| 4 | No | — | 5 |
| 5 | The loop boundary is already passed after the remainder shrinks | Final leftover 5 | 1 conceptually |

The factor sequence is `2 2 2 3 3 5`. The product is 8 × 9 × 5 = 360.

A more precise control-flow view: after removing 3 twice, `remaining` is 5. The outer condition checks candidate 4 against `5 / 4`, which is 1, so the loop ends. The final leftover 5 is prime and is printed.

## Trace: N = 49

- Candidate 2 does not divide 49.
- Candidate 3 does not divide 49.
- Candidate 4 does not divide 49.
- Candidate 5 does not divide 49.
- Candidate 6 does not divide 49.
- Candidate 7 is still within the boundary because 7 ≤ 49 / 7.
- Divide 49 by 7: print 7 and leave 7.
- Divide 7 by 7: print 7 and leave 1.
- The loop ends. There is no leftover greater than one.

Output: `7 7`.

## Trace: N = 13

No candidate divisor is found before the square-root boundary. The remaining value is 13, which is prime, so it is printed once.
