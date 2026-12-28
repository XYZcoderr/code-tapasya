# Problem Statement — ExpeditionKit Resource Combination Optimizer

## Story

A field research team is preparing a portable equipment kit. Every piece of equipment has a known positive weight. The transport case has an exact target weight. The planner must list every possible selection of distinct items whose total weight exactly matches the target.

## Problem

Given N item weights and a target T, find every subset of item indices whose weights sum to T.

Rules:
- Each item can be selected zero or one time.
- Different items remain distinct even if they have equal weights.
- Print each valid index selection once.
- Indices in each selection are ascending.
- If no selection exists, print `No feasible kit`.

## Input

```text
N T
w1 w2 ... wN
```

## Example

Input:
```text
5 10
2 3 4 6 7
```

Output:
```text
[1, 4] -> 10
[2, 3] -> 10
```
