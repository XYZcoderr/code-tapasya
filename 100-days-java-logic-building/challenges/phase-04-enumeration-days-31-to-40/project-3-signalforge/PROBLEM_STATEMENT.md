# Problem Statement — SignalForge Numeric Code Laboratory

## Story

A laboratory calibrates short numeric identifiers for a set of signal devices. Some identifiers must obey numeric rules; another diagnostic mode must list every possible ordering of a set of distinct signal digits.

## Mode 1: CODES

Input:
```text
CODES length targetDigitSum divisor
```

Generate every integer with exactly `length` decimal digits such that:
- the first digit is not zero;
- no digit is repeated;
- the sum of the digits equals `targetDigitSum`;
- the number is divisible by `divisor`.

Print the values in ascending order. Print `No valid codes` if none exist.

Example:
```text
CODES 2 9 3
```
Expected output:
```text
18 27 36 45 54 63 72 81 90
```

## Mode 2: PERMUTE

Input:
```text
PERMUTE N
d1 d2 ... dN
```

The digits are distinct. Print every ordering, one per line, in lexicographic order.

Example:
```text
PERMUTE 3
1 2 3
```

Output:
```text
123
132
213
231
312
321
```

A permutation uses every supplied digit exactly once. Unlike the CODES mode, a leading zero is allowed in a permutation because the output represents a sequence of symbols, not necessarily a conventional integer.
