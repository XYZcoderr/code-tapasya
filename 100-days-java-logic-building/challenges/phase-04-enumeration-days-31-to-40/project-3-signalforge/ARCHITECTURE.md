# Architecture

```mermaid
flowchart TD
    A([Start]) --> B[/Read mode/]
    B --> C{Mode?}
    C -- CODES --> D[Enumerate fixed-length candidates]
    D --> E[Reject leading zero or repeated digit]
    E --> F[Check digit sum]
    F --> G[Check divisibility]
    G --> H[Emit valid code]
    C -- PERMUTE --> I[Sort input digits]
    I --> J[Backtracking state: position + used array]
    J --> K{All positions filled?}
    K -- Yes --> L[Emit permutation]
    K -- No --> M[Choose an unused digit]
    M --> N[Mark used and recurse]
    N --> O[Unmark digit]
    O --> J
    H --> P([Finish])
    L --> P
```

## Backtracking state

```mermaid
stateDiagram-v2
    [*] --> EmptyPrefix
    EmptyPrefix --> PrefixChosen: choose unused digit
    PrefixChosen --> DeeperPrefix: recurse
    DeeperPrefix --> Complete: prefix length = N
    Complete --> UndoChoice: emit result
    UndoChoice --> PrefixChosen: try next unused digit
    PrefixChosen --> EmptyPrefix: undo when choices exhausted
```

Backtracking explores one choice, explores everything below that choice, then restores the state so the next choice can be tested.
