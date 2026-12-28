# Cross-Project System View

These four projects are separate console applications, but they share the same problem-solving pipeline.

```mermaid
flowchart LR
    A[Problem story] --> B[Formalize rules]
    B --> C[Define candidate]
    C --> D[Define search space]
    D --> E[Generate candidates]
    E --> F[Apply constraints]
    F --> G[Collect or print answers]
    G --> H[Validate with tests]
    H --> I[Analyze complexity]
    I --> J[Optimize safely]
```

## Mapping each project to the shared pipeline

| Stage | RangeGuard | Dispatch Planner | SignalForge | ExpeditionKit |
|---|---|---|---|---|
| Candidate | One integer | Pair or triple of indices | Digit sequence | Subset of item indices |
| Generator | One loop | Nested loops | Positional scan / recursion | Include/skip recursion |
| Constraint | Divisibility | Exact sum | Digit rules / permutation | Exact target sum |
| Duplicate policy | Each integer once | Index tuple once | Each ordering once | Each subset once |
| Optimization lens | Visit multiples only | Sorting and two pointers | Prune partial sequence | Bound-based pruning |

## Engineering lesson

The domain changes, but the reasoning pattern remains:

- The problem statement defines what counts as a candidate.
- Business rules define validity.
- The algorithm defines how candidates are explored.
- Tests challenge the boundary between valid and invalid.
- Complexity explains whether the search is practical.
- Optimization changes the search procedure but must preserve the answer set.
