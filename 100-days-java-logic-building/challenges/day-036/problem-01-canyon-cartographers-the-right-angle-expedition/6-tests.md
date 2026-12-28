# Test Plan — Canyon Cartographers: The Right-Angle Expedition

## Test strategy

The tests cover:

- Limits below the first possible triple.
- The first known triple.
- Inclusion of non-primitive triples.
- Inclusion of the exact upper boundary.
- Multiple triples.
- A larger range with many results.
- Correct uniqueness and output ordering.

## Test cases

| Test | Input | Expected output | Purpose |
|---:|---:|---|---|
| 1 | `1` | `-1` | Smallest limit |
| 2 | `4` | `-1` | Just below first triple |
| 3 | `5` | `3 4 5` | First triple |
| 4 | `10` | `3 4 5`, `6 8 10` | Non-primitive triple included |
| 5 | `12` | `3 4 5`, `6 8 10` | No new triple at 11 or 12 |
| 6 | `13` | Previous results plus `5 12 13` | New hypotenuse boundary |
| 7 | `17` | All triples with `c <= 17` | Multiple primitive and scaled triples |
| 8 | `25` | Eight triples shown in the question example | Full example |
| 9 | `30` | All triples with `c <= 30` | Wider enumeration |
| 10 | `300` | All valid triples through hypotenuse 300 | Maximum constraint |

## Expected output for test 7

Input:
```text
17
```

Output:
```text
3 4 5
6 8 10
5 12 13
9 12 15
8 15 17
```

## Compilation

```bash
javac Main.java
```

## Execution

```bash
java Main
```

## Independent verification method

For each printed triple:

1. Check that all three values are positive.
2. Check `a <= b < c`.
3. Check `c <= H`.
4. Calculate `a * a + b * b`.
5. Calculate `c * c`.
6. Confirm the values are equal.

To verify completeness, independently enumerate all integer triples satisfying the ordering and compare the complete result lists.

## Manual verification checklist

- No invalid triple appears.
- No valid triple is omitted.
- No swapped duplicate appears.
- Non-primitive triples are included.
- Results are ordered by `c`, then `a`, then `b`.
