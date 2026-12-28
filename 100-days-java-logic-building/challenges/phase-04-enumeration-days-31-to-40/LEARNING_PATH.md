# Phase 4 Learning Path

## The central question

**When should we examine every possibility, and when should we avoid doing so?**

Enumeration is a disciplined process:

1. Define what one candidate looks like.
2. Define the complete set of candidates.
3. Generate each candidate systematically.
4. Evaluate the constraints.
5. Keep valid candidates and reject invalid ones.
6. Prove that the generator covers the required search space exactly as intended.

## How the four projects connect

### Project 1 — RangeGuard

Start with a single loop. The candidate is one integer in a closed interval. A predicate decides whether that integer qualifies. Then compare checking every value with skipping values that cannot possibly qualify.

### Project 2 — Pair & Trio Dispatch Planner

Move from one-dimensional search to combinations of positions. Two loops produce pairs; three loops produce triples. Learn why `i < j` and `i < j < k` avoid reordering the same selected positions. Learn the difference between index identity and value identity.

### Project 3 — SignalForge

Candidates become digit sequences. A fixed-length code can be generated through positional choices or recursive construction. Permutations add the constraint that each input digit is used exactly once. Positional restrictions can be checked as the candidate is being built.

### Project 4 — ExpeditionKit

Candidates become selections from a collection. Recursion represents a sequence of decisions: choose or skip an item. Pruning uses a fact about the remaining search space to stop a branch that cannot succeed. The project also compares brute-force search with a reduced search.

## Concept hierarchy

```mermaid
flowchart TD
    A[Enumeration] --> B[Define candidate space]
    B --> C[Generate candidates]
    C --> D[Validate constraints]
    D --> E[Collect valid candidates]
    C --> F[Search-space size]
    F --> G[Nested loops]
    F --> H[Permutations and combinations]
    D --> I[Constraint checks]
    I --> J[Bounds]
    J --> K[Pruning]
    E --> L[Correctness and complexity]
    L --> M[Exhaustive vs optimized search]
```

## The correctness questions learners must answer

- **Coverage:** Can every valid answer be generated?
- **Soundness:** Does every returned answer satisfy all constraints?
- **Uniqueness:** Can the same logical answer be emitted more than once?
- **Termination:** Does every loop or recursive branch eventually finish?
- **Complexity:** How many candidates can be generated in the worst case?

## Transfer to larger engineering topics

- Test generation: enumerate input combinations and validate expected properties.
- Scheduling: enumerate feasible assignments before choosing the best one.
- Configuration search: explore permitted combinations of settings.
- Constraint satisfaction: build candidates and reject impossible partial states.
- Optimization: reduce a search space without removing valid solutions.
- Security: understand how quickly a brute-force search space grows.

These are conceptual connections, not claims that production systems should use these small teaching implementations unchanged.
