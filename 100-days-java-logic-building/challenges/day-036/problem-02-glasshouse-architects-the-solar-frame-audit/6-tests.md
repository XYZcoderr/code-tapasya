# Test Plan — Glasshouse Architects: The Solar Frame Audit

## Test strategy

The tests cover:

- A valid triple with an exact perimeter.
- A hypotenuse limit that is too small.
- A perimeter that matches no triple.
- A non-primitive triple.
- A larger hypotenuse bound.
- Multiple simultaneous constraints.
- Exact boundary behavior.

## Test cases

| Test | Input | Expected output | Purpose |
|---:|---|---|---|
| 1 | `20 12` | `3 4 5` | Main example |
| 2 | `30 30` | `5 12 13` | Second example |
| 3 | `10 13` | `-1` | No matching perimeter |
| 4 | `4 12` | `-1` | Bound below first triple |
| 5 | `10 24` | `6 8 10` | Non-primitive triple |
| 6 | `25 40` | `-1` | No matching triple at this perimeter |
| 7 | `25 60` | `-1` | Larger perimeter with no match under bound |
| 8 | `13 30` | `5 12 13` | Hypotenuse exactly at limit |
| 9 | `17 40` | `8 15 17` | Another exact-perimeter match |
| 10 | `300 12` | `3 4 5` | Large bound with small target perimeter |

## Compilation

```bash
javac Main.java
```

## Execution

```bash
java Main
```

## Independent verification procedure

For each printed triple:

1. Verify positive side lengths.
2. Verify `a <= b < c`.
3. Verify `c <= H`.
4. Verify `a * a + b * b == c * c`.
5. Verify `a + b + c == P`.

To verify completeness, independently enumerate all triples satisfying the ordering and compare the complete output.

## Manual verification checklist

- No triple violates the hypotenuse limit.
- No triple violates the exact perimeter.
- Every printed triple is a right triangle.
- All matching triples are printed.
- No swapped duplicate is printed.
- Output order is increasing by `c`, then `a`, then `b`.
