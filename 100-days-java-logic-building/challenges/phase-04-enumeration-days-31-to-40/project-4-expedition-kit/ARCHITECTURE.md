# Architecture — ExpeditionKit (Resource Combination Optimizer)

## System Overview

ExpeditionKit solves exact-target subset selection: given `N` positive item weights and a target weight `T`, it finds all combinations that sum to `T`. Rather than generating all `2^N` subsets and filtering at the leaves, the architecture integrates **branch-and-bound pruning** directly into the recursive search.

Its responsibilities are organized into four parts:

1. **Input & Suffix-Bound Precomputation:** Reads `N`, `T`, and `weights[]`, then precomputes `remainingSum[index]` (the total weight of items from `index` to `N - 1`) so every recursive call can check reachability in `O(1)` time.
2. **Recursive Include/Exclude Engine:** At each `index`, decides whether to include `weights[index]` or skip it.
3. **Early-Pruning Gates:** Stops a branch immediately if `currentSum > target` (overshoot) or `currentSum + remainingSum[index] < target` (unreachable target).
4. **Solution Collector:** Emits valid combinations when `currentSum == target`, or prints the no-solution fallback if no branch succeeds.

## Control-Flow Diagram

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

## Recursive Decision Tree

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

## How Business Rules Map to Architecture

- **Positive Weights Invariant:** Because all weights are positive, `currentSum` only increases along any branch. This makes overshoot pruning (`currentSum > target`) 100% sound—no future item can bring the sum back down.
- **Suffix-Sum Lower Bound:** Even if all remaining items are included, the maximum achievable sum from `index` onward is `currentSum + remainingSum[index]`. If that is already less than `target`, the branch is dead and pruned in `O(1)`.
- **Exact-Match Base Case:** Checking `currentSum == target` *before* `index == N` stops immediately once the target is hit (since remaining positive weights would only overshoot).

## Algorithm, Complexity & Trade-offs

- **Time Complexity:** `O(2^N)` worst-case (when many combinations exist or bounds do not prune early), but dramatically fewer recursive calls in practice whenever `target` is small or large relative to total weight. Precomputing `remainingSum[]` takes `O(N)`.
- **Space Complexity:** `O(N)` for the recursion stack, current selection buffer, and `remainingSum[]` suffix array.
- **Design Trade-off:** Precomputing `remainingSum[]` costs `O(N)` extra space and a single backward pass, in exchange for `O(1)` reachability pruning at every node of the `2^N` tree.
