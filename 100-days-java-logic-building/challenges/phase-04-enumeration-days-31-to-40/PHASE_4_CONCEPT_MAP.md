# Phase 4 Concept Map

```mermaid
mindmap
  root((Enumeration))
    Search space
      Range
      Pairs
      Triples
      Digit sequences
      Permutations
      Combinations
    Candidate generation
      Single loop
      Nested loops
      Recursive construction
    Constraint validation
      Numeric predicates
      Digit predicates
      Positional rules
      Sum and perimeter
    Search reduction
      Mathematical bounds
      Fixed variables
      Derived variables
      Early rejection
    Correctness
      Coverage
      Soundness
      Uniqueness
      Termination
    Analysis
      Candidate count
      Time complexity
      Auxiliary space
      Output size
```

## The most important distinction: index versus value

Suppose the input is `[4, 4, 7]`.

- The two occurrences of `4` are different physical elements because they occupy different indices.
- An index-pair problem may consider `(0, 1)` as a valid pair.
- A unique-value-pair problem may report the value pair `(4, 7)` only once, even if multiple index combinations can produce it.

Never decide duplicate behavior accidentally. It is a requirement.

## Search-space growth

| Search shape | Candidate count (upper bound) | Typical growth |
|---|---:|---|
| One loop over N values | N | Linear |
| Two independent loops | N² | Quadratic |
| Three independent loops | N³ | Cubic |
| All permutations of N distinct items | N! | Factorial |
| All subsets of N items | 2^N | Exponential |

The actual number of valid answers may be much smaller than the number of candidates checked. Complexity analysis must account for candidate generation and output construction.
