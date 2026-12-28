# Project 2 — Pair & Trio Dispatch Planner

A dispatch planning tool that searches shipment-unit weights for pairs and triples that exactly match a capacity target. It demonstrates nested enumeration, index identity, duplicate values, and a two-pointer optimization.

## Run

```bash
javac Main.java
java Main
```

Input:
```text
PAIR
N TARGET
w1 w2 ... wN
```
or
```text
TRIO
N TARGET
w1 w2 ... wN
```

The program reports all index combinations (zero-based) whose values sum to the target. Constraints: `1 <= N <= 250`, each weight is between `-100000` and `100000`, and target is within the same broad range.

For `TRIO`, a direct triple search is used to keep the core enumeration visible. The accompanying walkthrough explains a sorted two-pointer alternative.
