# Project 4 — ExpeditionKit: Resource Combination Optimizer

An expedition planning console that finds equipment selections meeting an exact target weight. It demonstrates combinations, recursive search, pruning, and comparison between exhaustive and reduced enumeration.

## Run

```bash
javac Main.java
java Main
```

Input:
```text
N TARGET
w1 w2 ... wN
```

Find every subset of distinct item positions whose total weight equals `TARGET`. Each item can be selected at most once. Print selected zero-based indices in ascending order. Constraints: `1 <= N <= 20`, item weights are positive integers no greater than 1000, target is between 1 and 20000.

The implementation uses recursive include/skip decisions and safe pruning based on the remaining sum.
