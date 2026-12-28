# Architecture — RangeGuard (Compliance Window Analyzer)

## System Overview

RangeGuard is a single-pass console pipeline that reads an inclusive numeric interval `[L, R]` and a divisor `K`, validates the input boundary, and emits every integer `x` in `[L, R]` that satisfies the compliance policy.

Its responsibilities are cleanly separated into four stages:

1. **Input Boundary & Validation:** Reads `L`, `R`, and `K`, rejecting malformed intervals (`L > R`) or non-positive divisors (`K <= 0`) before any candidate is generated.
2. **Candidate Generator:** Iterates deterministically from `L` to `R` in ascending order, guaranteeing that no valid reading is skipped and outputs are naturally sorted.
3. **Policy Evaluator:** Tests each candidate against the compliance predicate (`x % K == 0` and `x % 2 != 0` and `x % 3 != 0`).
4. **Output Formatter:** Prints qualifying readings one by one and tracks whether at least one match was found so it can emit the fallback message when the window is empty.

## Control-Flow Diagram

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

## Candidate Evaluation Sequence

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

## How Business Rules Map to Architecture

- **Interval Integrity (`L <= R`, `K > 0`):** Enforced once at the entry gate so the generator loop never runs on an inverted or undefined domain.
- **Divisibility & Exclusion (`x % K == 0 && x % 2 != 0 && x % 3 != 0`):** Encapsulated in the policy check. Short-circuit `&&` lets us order the cheapest or most selective checks first.
- **Empty-Window Fallback:** Tracked via a `boolean` flag rather than buffering all results in memory, keeping auxiliary space `O(1)`.

## Algorithm, Complexity & Trade-offs

- **Time Complexity:** `O(R - L + 1)` in the baseline scan, where each integer undergoes `O(1)` modulo checks. If `K` is large, stepping directly by multiples of `K` (starting from the first multiple `>= L`) reduces work to `O((R - L) / K)` while keeping the exact same output.
- **Space Complexity:** `O(1)` auxiliary space—candidates are streamed directly to output without storing a list.
- **Design Trade-off:** Streaming directly avoids heap allocation and scales to large intervals, at the cost of coupling candidate generation to immediate printing.
