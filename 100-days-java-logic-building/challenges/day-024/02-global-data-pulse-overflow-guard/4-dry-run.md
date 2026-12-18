# Dry Run — The Global Data Pulse Overflow Guard

The traces show both the GCD reduction and the arithmetic safety decision.

## Trace: A = 12, B = 18

Euclid's algorithm produces G = 6.

```text
reducedA = 12 / 6 = 2
Long.MAX_VALUE / 18 is much larger than 2
```

The overflow condition is false. The program calculates 2 × 18 = 36 and prints `36`.

## Trace: A = 9223372036854775807, B = 2

The GCD is 1, so reducedA is Long.MAX_VALUE.

The safety check asks whether:

```text
Long.MAX_VALUE > Long.MAX_VALUE / 2
```

This is true. The multiplication would exceed the maximum representable long value, so the program prints `OVERFLOW` without performing the multiplication.

## Trace: A = 9223372036854775807, B = 1

The GCD is 1 and reducedA is Long.MAX_VALUE.

The check becomes:

```text
Long.MAX_VALUE > Long.MAX_VALUE / 1
```

This is false because both sides are equal. The product is exactly Long.MAX_VALUE, which is valid. The program prints the maximum signed long value.

## Trace: A = 4000000000, B = 6000000000

The GCD is 2,000,000,000.

```text
reducedA = 4000000000 / 2000000000 = 2
LCM = 2 × 6000000000 = 12000000000
```

The large shared factor makes the result much smaller than the raw product. The program prints `12000000000`.
