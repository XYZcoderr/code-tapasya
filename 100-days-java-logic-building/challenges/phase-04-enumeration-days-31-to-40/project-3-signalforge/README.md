# Project 3 — SignalForge: Numeric Code Laboratory

A small code-generation laboratory for fixed-length numeric signals. It demonstrates positional digit enumeration, digit constraints, and permutation generation with backtracking.

## Run

```bash
javac Main.java
java Main
```

Input modes:

```text
CODES length digitSum divisor
```
Generate every `length`-digit number with distinct digits, no leading zero, exact digit sum, and divisibility by `divisor`.

```text
PERMUTE N
d1 d2 ... dN
```
Generate every permutation of the supplied distinct digits in lexicographic order.

Constraints: `1 <= length <= 4`, `1 <= divisor <= 1000`, and `1 <= N <= 8`. Digits are decimal digits 0–9.
