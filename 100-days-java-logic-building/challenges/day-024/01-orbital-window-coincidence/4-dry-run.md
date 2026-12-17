# Dry Run — The Orbital Window Coincidence

The traces show both the GCD reduction and the arithmetic safety decision.

## Trace: A = 6, B = 8

First compute the GCD:

| Iteration | first | second | remainder | Updated pair |
|---:|---:|---:|---:|---|
| Start | 6 | 8 | — | (6, 8) |
| 1 | 6 | 8 | 6 | (8, 6) |
| 2 | 8 | 6 | 2 | (6, 2) |
| 3 | 6 | 2 | 0 | (2, 0) |

So G = 2.

Now calculate the LCM:

```text
LCM = (A / G) × B
    = (6 / 2) × 8
    = 3 × 8
    = 24
```

The program prints `24`.

## Trace: A = 12, B = 18

Euclid's algorithm produces (6, 0), so G = 6.

```text
LCM = (12 / 6) × 18
    = 2 × 18
    = 36
```

The program prints `36`.

## Trace: A = 2147483646, B = 2147483647

The values are adjacent, so their GCD is 1. The LCM is their product:

```text
2147483646 × 2147483647
= 4611686011984936962
```

This exceeds the maximum 32-bit signed integer, but it fits in a signed 64-bit long. This is why the code must promote before multiplying.
