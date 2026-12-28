# Architecture

```mermaid
flowchart TD
    A([Start]) --> B[/Read N, target, weights/]
    B --> C[Initialize empty selection]
    C --> D["Search(index, currentSum)"]
    D --> E{currentSum = target?}
    E -- Yes --> F[Emit current selection]
    E -- No --> G{index = N?}
    G -- Yes --> Z[Return]
    G -- No --> H{currentSum > target?}
    H -- Yes --> Z
    H -- No --> I{currentSum + remainingSum < target?}
    I -- Yes --> Z
    I -- No --> J[Include current item]
    J --> K[Recurse to next index]
    K --> L[Undo inclusion]
    L --> M[Skip current item]
    M --> N[Recurse to next index]
    N --> Z
```

## Recursive decision tree

```mermaid
flowchart TD
    R[Item 0] -->|include| A[Item 1 with item 0 selected]
    R -->|skip| B[Item 1 without item 0]
    A --> C[Include or skip item 1]
    B --> D[Include or skip item 1]
    C --> E[Continue until target or no items]
    D --> E
```

Every item creates two possible decisions: include or exclude. That is why the unpruned search has `2^N` leaves.
