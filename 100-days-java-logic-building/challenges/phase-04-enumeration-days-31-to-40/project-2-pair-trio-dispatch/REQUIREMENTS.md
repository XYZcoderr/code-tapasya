# Requirements

## Functional
- Read mode, number of units, target, and weights.
- Reject unknown modes and invalid N.
- Enumerate all valid pairs or triples.
- Preserve index identity and avoid index reuse.
- Print every valid result once.
- Report no-match cases.

## Learning constraints
- Use nested loops to make the search space visible.
- Use strict increasing indices to avoid permutations of the same selected positions.
- Explain the difference between `O(N²)` pair search and `O(N³)` triple search.
- Discuss a sorted two-pointer strategy as an optimization, not as a replacement for understanding the baseline.

## Out of scope
Real cargo measurement, decimal precision, routing, vehicle assignment, persistence, and concurrency.
