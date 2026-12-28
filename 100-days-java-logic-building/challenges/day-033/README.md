# Day 33 — Triple Enumeration & Bounded Search

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Enumerate all unordered index triples `(i, j, k)` with `i < j < k` using three nested loops.
- Use `long` arithmetic when summing three `int` values to prevent integer overflow.
- Sort `(value, originalIndex)` records so two-pointer search can run without losing original positions.
- Apply proven lower-bound and upper-bound pruning (`smallestPossible > target`, `largestPossible < target`) safely.
- Normalize and sort output index triples when the search order differs from the required output order.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Monsoon Relay Three-Beacon Coordinates](problem-01-monsoon-relay-three-beacon-coordinates/1-question.md) | Beginner | Cubic index-triple enumeration (`i < j < k`) | Published |
| 02 | [The Sahara Water Ration Triple Screen](problem-02-sahara-water-ration-triple-screen/1-question.md) | Beginner | Sorted two-pointer triple search with pruning | Published |

## Problem 01 — The Monsoon Relay Three-Beacon Coordinates

- [Question](problem-01-monsoon-relay-three-beacon-coordinates/1-question.md)
- [Standalone Java solution](problem-01-monsoon-relay-three-beacon-coordinates/Main.java)
- [Solution notes](problem-01-monsoon-relay-three-beacon-coordinates/2-solution.md)
- [Detailed explanation](problem-01-monsoon-relay-three-beacon-coordinates/3-explanation.md)
- [Dry run](problem-01-monsoon-relay-three-beacon-coordinates/4-dry-run.md)
- [Related practice](problem-01-monsoon-relay-three-beacon-coordinates/5-related-questions.md)
- [Tests and edge cases](problem-01-monsoon-relay-three-beacon-coordinates/6-tests.md)

## Problem 02 — The Sahara Water Ration Triple Screen

- [Question](problem-02-sahara-water-ration-triple-screen/1-question.md)
- [Standalone Java solution](problem-02-sahara-water-ration-triple-screen/Main.java)
- [Solution notes](problem-02-sahara-water-ration-triple-screen/2-solution.md)
- [Detailed explanation](problem-02-sahara-water-ration-triple-screen/3-explanation.md)
- [Dry run](problem-02-sahara-water-ration-triple-screen/4-dry-run.md)
- [Related practice](problem-02-sahara-water-ration-triple-screen/5-related-questions.md)
- [Tests and edge cases](problem-02-sahara-water-ration-triple-screen/6-tests.md)

## Concepts covered

- Triple enumeration (`i < j < k`)
- `O(n³)` cubic search vs. `O(n²)` sorted two-pointer search
- Tracking original indices alongside sorted values
- Proven lower/upper bound pruning
- Overflow-safe `long` three-term addition

## Practice objective

Extend pair enumeration to triples, then use sorting and two-pointer pruning to speed up the search while preserving original index triples.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
