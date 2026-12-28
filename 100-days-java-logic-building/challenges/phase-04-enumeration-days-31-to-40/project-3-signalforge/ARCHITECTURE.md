# Architecture — SignalForge (Numeric Code Laboratory)

## System Overview

SignalForge supports two distinct code-generation modes: `CODES` (fixed-length numeric codes subject to digit-set, digit-sum, and divisibility rules) and `PERMUTE` (lexicographical permutations of distinct input digits).

Its architecture separates mode dispatch from the two specialized engines:

1. **Mode Dispatcher & Validator:** Reads the mode (`CODES` or `PERMUTE`) and mode-specific parameters, validating bounds before starting generation.
2. **Iterative Code Engine (`CODES`):** Enumerates fixed-length integer candidates, rejecting leading zeros (for multi-digit codes) and forbidden digits, then checking digit-sum and divisibility constraints.
3. **Recursive Backtracking Engine (`PERMUTE`):** Sorts the input digits first, then builds permutations position by position using a `boolean[] used` array and restores state on return.

## Control-Flow Diagram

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

## Backtracking State Lifecycle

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

Backtracking explores one choice, explores everything below that choice, then restores `used[i] = false` so the next branch sees a clean state.

## How Business Rules Map to Architecture

- **Lexicographical Output (`PERMUTE`):** Sorting `digits[]` before starting recursion ensures that iterating `i = 0..N-1` visits choices in ascending order, producing lexicographically sorted permutations automatically.
- **Leading-Zero Rule (`CODES`):** Enforced by setting the candidate range start to `10^(L-1)` when `L > 1` and `0` when `L == 1`, rather than filtering strings.
- **State Isolation:** `used[i] = true` before `generate(position + 1)` and `used[i] = false` immediately after guarantees no digit is reused within a single permutation and no state leaks across sibling branches.

## Algorithm, Complexity & Trade-offs

- **Time Complexity:**
  - `CODES`: `O(10^L · L)` in the worst case for length `L` (each candidate takes `O(L)` digit checks).
  - `PERMUTE`: `O(N · N!)`—there are `N!` permutations and each leaf takes `O(N)` to format/emit.
- **Space Complexity:** `O(N)` recursion stack + `O(N)` `used[]` and `sequence[]` arrays in `PERMUTE`; `O(1)` auxiliary space in `CODES`.
- **Design Trade-off:** Separating `CODES` (flat numeric range scan) from `PERMUTE` (recursive backtracking) keeps each engine small and easy to reason about, while making it straightforward to add positional pruning (e.g., adjacent-digit rules) inside the `PERMUTE` loop.
