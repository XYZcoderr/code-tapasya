# Problem Statement — Pair & Trio Dispatch Planner

## Story

A logistics hub has a set of sealed cargo units. Each unit has a recorded integer weight. A dispatch lane has a target capacity. The planner needs to identify every pair or trio of distinct physical units whose combined weight exactly equals that target.

## Problem

The first input token is either `PAIR` or `TRIO`.

- In `PAIR` mode, print every pair of indices `i < j` where `weights[i] + weights[j] == target`.
- In `TRIO` mode, print every triple of indices `i < j < k` where `weights[i] + weights[j] + weights[k] == target`.

Indices are zero-based. Preserve the original input order in the reported index tuple. If no solution exists, print `No matching dispatch`.

## Example — PAIR

Input:
```text
PAIR
5 10
2 8 4 6 5
```

Output:
```text
(0, 1) -> 10
(2, 3) -> 10
```

## Example — TRIO

Input:
```text
TRIO
6 12
1 4 5 3 6 7
```

Output:
```text
(0, 1, 5) -> 12
(0, 2, 4) -> 12
(1, 2, 3) -> 12
```

Each result uses three distinct indices in strictly increasing order.
