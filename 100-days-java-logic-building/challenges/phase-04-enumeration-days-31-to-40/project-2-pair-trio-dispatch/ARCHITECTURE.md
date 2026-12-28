# Architecture — Pair & Trio Dispatch Planner

## System Overview

The Pair & Trio Dispatch Planner matches shipment unit weights against a target capacity in two modes (`PAIR` and `TRIO`). Instead of generating all ordered permutations and deduplicating later, the architecture enforces canonical index ordering (`i < j` for pairs, `i < j < k` for triples) directly in the loop bounds.

Its responsibilities are divided into four layers:

1. **Mode & Input Boundary:** Reads the dispatch mode (`PAIR` or `TRIO`), unit count `N`, target capacity, and the `weights[]` array, validating sizes and modes before searching.
2. **Canonical Index Generator:** Uses nested loops with strictly increasing indices (`i < j` or `i < j < k`) so every physical subset is visited once.
3. **Capacity Evaluator:** Sums the selected unit weights (using `long` to prevent `int` overflow) and compares against `target`.
4. **Output & Empty-Match Handler:** Emits matching index tuples in lexicographic order, or prints the no-match message if none qualify.

## Control-Flow Diagram

```mermaid
flowchart TD
    A([Start]) --> B[/Read mode, N, target, weights/]
    B --> C{Valid input?}
    C -- No --> X[Print invalid input]
    C -- Yes --> D{Mode}
    D -- PAIR --> E[Enumerate i from 0 to N-1]
    E --> F[Enumerate j from i+1 to N-1]
    F --> G{"weights[i] + weights[j] = target?"}
    G -- Yes --> H[Emit index pair]
    G -- No --> I[Continue]
    D -- TRIO --> J[Enumerate i, j, k with i < j < k]
    J --> K{Three weights sum to target?}
    K -- Yes --> L[Emit index triple]
    K -- No --> M[Continue]
    H --> N[Continue search]
    I --> N
    L --> N
    M --> N
    N --> O{Search complete?}
    O -- No --> E
    O -- Yes --> P{Any result?}
    P -- No --> Q[Print no matching dispatch]
    P -- Yes --> R([Finish])
    Q --> R
    X --> R
```

## Why Increasing Indices Matter

```mermaid
flowchart LR
    A[Choose first index i] --> B[Choose j greater than i]
    B --> C[For triples choose k greater than j]
    C --> D[Evaluate sum]
    D --> E[Emit once]
```

This ordering removes duplicate permutations such as `(0, 2)` and `(2, 0)` while retaining distinct physical units that happen to share the same weight.

## How Business Rules Map to Architecture

- **Physical Identity vs. Value Equality:** Because the planner outputs *indices* rather than *weights*, sorting the array in place without tracking original indices would break the contract. Keeping `weights[]` in original order and iterating `i < j` preserves physical unit identity.
- **Overflow Protection:** Summing two or three `int` weights in `long` prevents silent 32-bit wraparound near `Integer.MAX_VALUE`.
- **Zero-Allocation Deduplication:** Loop invariants (`j = i + 1`, `k = j + 1`) guarantee uniqueness by construction—no `Set` or post-filtering is needed.

## Algorithm, Complexity & Trade-offs

- **Time Complexity:** `O(N²)` in `PAIR` mode (`N(N - 1)/2` checks) and `O(N³)` in `TRIO` mode (`N(N - 1)(N - 2)/6` checks).
- **Space Complexity:** `O(N)` to store the `weights[]` array, with `O(1)` extra space during enumeration.
- **Design Trade-off:** Nested index enumeration is simple, preserves original index order, and requires no sorting or extra memory. For much larger `N` where only *value* pairs or *existence* is needed, sorting + two-pointers reduces `TRIO` to `O(N²)` at the cost of tracking `(value, originalIndex)` pairs and sorting the output.
