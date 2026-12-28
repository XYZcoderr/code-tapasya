# Test Plan — Desert Sky Observatory

## Test strategy

The tests compare the reduced two-loop implementation against an independent three-loop enumeration of every strictly increasing triple.

| Test | Input `N P Q` | Expected valid triple count | Purpose |
|---:|---|---:|---|
| 1 | `10 12 62` | 2 | main example |
| 2 | `10 15 89` | 2 | single valid triple |
| 3 | `5 30 400` | 0 | sum above possible range |
| 4 | `3 6 14` | 1 | smallest N, valid triple |
| 5 | `3 6 13` | 0 | square sum mismatch |
| 6 | `5 9 35` | 1 | candidate verification |
| 7 | `8 12 56` | 1 | several possible triples |
| 8 | `20 30 350` | 1 | medium search |
| 9 | `100 150 8000` | 0 | larger search |
| 10 | `500 750 200000` | 0 | maximum N |

## Compilation
```bash
javac Main.java
```

## Execution
```bash
java Main
```

## Independent verification procedure

For each test, generate all strictly increasing triples with a separate three-loop oracle. Check both equations and compare the full ordered output with the reduced Java implementation.

## Required invariants

- `1 <= x < y < z <= N`.
- `x + y + z = P`.
- `x*x + y*y + z*z = Q`.
- Every valid triple appears once.
- Output is lexicographically ordered.
- Exhaustive and reduced implementations produce identical results.
