# Architecture and Flow

The project has three conceptual responsibilities:

1. **Input boundary:** reads and validates the requested interval.
2. **Candidate generator:** visits each integer from L through R.
3. **Policy evaluator/output:** checks the predicates and emits accepted candidates.

```mermaid
flowchart TD
    A([Start]) --> B[/Read L, R, K/]
    B --> C{L <= R and K > 0?}
    C -- No --> X[Print invalid input]
    C -- Yes --> D[Set x = L]
    D --> E{x <= R?}
    E -- No --> H{Any result printed?}
    E -- Yes --> F{Divisible by K and not by 2 or 3?}
    F -- Yes --> G[Print x]
    F -- No --> I[Skip x]
    G --> J[x = x + 1]
    I --> J
    J --> E
    H -- No --> K[Print no qualifying readings]
    H -- Yes --> Z([Finish])
    K --> Z
    X --> Z
```

## Sequence of one candidate

```mermaid
sequenceDiagram
    participant Loop as Candidate Generator
    participant Rule as Eligibility Policy
    participant Out as Console
    Loop->>Rule: evaluate(x, K)
    Rule-->>Loop: accepted / rejected
    alt accepted
        Loop->>Out: print x
    else rejected
        Loop-->>Loop: continue
    end
```
