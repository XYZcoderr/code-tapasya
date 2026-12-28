# Project 1 — RangeGuard: Compliance Window Analyzer

A monitoring console that scans a numeric window and identifies readings that satisfy a configurable mathematical rule. This project teaches the simplest useful form of enumeration: one candidate at a time.

## Run

```bash
javac Main.java
java Main
```

Input format:
```text
L R K
```
Find every integer `x` in the inclusive interval `[L, R]` such that:
- `x` is divisible by `K`;
- `x` is not divisible by 2 or 3.

Constraints: `-100000 <= L <= R <= 100000`, `1 <= K <= 100000`.

The project deliberately uses a bounded range so learners can focus on candidate generation and validation.
