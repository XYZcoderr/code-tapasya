# Requirements

## Functional
- Read N, target, and positive item weights.
- Explore all include/skip choices.
- Report all exact-target subsets.
- Preserve index identity.
- Handle no-solution input.

## Learning
- Explain a subset as a sequence of binary decisions.
- Explain recursion state: current index, current sum, selected indices.
- Explain backtracking and state restoration.
- Apply safe pruning only when its assumptions are true.
- Compare `2^N` exhaustive search with pruning behavior.

## Out of scope
Multi-dimensional packing, item values, approximate targets, real inventory, and optimization for maximum utility.
