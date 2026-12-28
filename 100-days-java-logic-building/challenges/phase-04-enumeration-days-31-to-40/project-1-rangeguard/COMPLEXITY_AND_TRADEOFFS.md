# Complexity and Trade-offs

Let `W = R - L + 1`, the number of integers in the inclusive interval.

- **Time:** `O(W)`. Each candidate receives a constant number of remainder checks.
- **Auxiliary space:** `O(1)`. The algorithm stores only counters and a Boolean output flag.
- **Output space:** `O(A)` if results are collected, where A is the number of accepted values. This implementation streams results directly to the console and does not retain them.

The simple scan is easy to reason about and is a useful correctness baseline. A multiple-only scan can reduce candidate checks, but introduces more arithmetic and boundary reasoning. Optimization should preserve coverage.
