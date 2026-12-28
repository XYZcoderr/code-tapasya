# Architecture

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

## Why increasing indices matter

```mermaid
flowchart LR
    A[Choose first index i] --> B[Choose j greater than i]
    B --> C[For triples choose k greater than j]
    C --> D[Evaluate sum]
    D --> E[Emit once]
```

This ordering removes duplicate permutations such as `(0, 2)` and `(2, 0)` while retaining different physical units with equal values.
