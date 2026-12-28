# Complexity and Trade-offs

- **Worst-case time:** `O(2^N × N)` when accounting for subset construction and output formatting. The search tree has `2^N` possible decision leaves.
- **Auxiliary recursion space:** `O(N)` for recursion depth and selected-index state.
- **Output:** can contain up to `2^N` subsets in general; output size can dominate runtime.

Pruning often reduces explored branches for particular inputs, but it does not change the worst-case exponential bound. Never claim that pruning turns an exponential algorithm into a polynomial one unless a separate proof establishes that.
