# Day 38 — Combinations & Pruned Subset Counting

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Distinguish combinations (unordered selections) from permutations (ordered arrangements).
- Generate all `K`-element combinations from `N` distinct sorted elements using increasing indices (`startIndex`).
- Prune impossible branches early using `lastPossibleIndex = n - remainingNeeded`.
- Count `K`-element combinations summing to `target` using min/max remaining-sum bounds.
- Handle `K = 0` cleanly (one empty combination with sum `0`).

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Tidepool: The Specimen Selection](problem-01-tidepool-the-specimen-selection/1-question.md) | Beginner | Lexicographical `K`-combination generation | Published |
| 02 | [The Aurora Array: The Exact Energy Crew](problem-02-aurora-array-the-exact-energy-crew/1-question.md) | Beginner | `K`-combination sum counting with min/max pruning | Published |

## Problem 01 — The Tidepool: The Specimen Selection

- [Question](problem-01-tidepool-the-specimen-selection/1-question.md)
- [Standalone Java solution](problem-01-tidepool-the-specimen-selection/Main.java)
- [Solution notes](problem-01-tidepool-the-specimen-selection/2-solution.md)
- [Detailed explanation](problem-01-tidepool-the-specimen-selection/3-explanation.md)
- [Dry run](problem-01-tidepool-the-specimen-selection/4-dry-run.md)
- [Related practice](problem-01-tidepool-the-specimen-selection/5-related-questions.md)
- [Tests and edge cases](problem-01-tidepool-the-specimen-selection/6-tests.md)

## Problem 02 — The Aurora Array: The Exact Energy Crew

- [Question](problem-02-aurora-array-the-exact-energy-crew/1-question.md)
- [Standalone Java solution](problem-02-aurora-array-the-exact-energy-crew/Main.java)
- [Solution notes](problem-02-aurora-array-the-exact-energy-crew/2-solution.md)
- [Detailed explanation](problem-02-aurora-array-the-exact-energy-crew/3-explanation.md)
- [Dry run](problem-02-aurora-array-the-exact-energy-crew/4-dry-run.md)
- [Related practice](problem-02-aurora-array-the-exact-energy-crew/5-related-questions.md)
- [Tests and edge cases](problem-02-aurora-array-the-exact-energy-crew/6-tests.md)

## Concepts covered

- Combinations (`C(N, K)`) vs. permutations
- Increasing-index recursion (`startIndex`)
- Remaining-count bound (`n - remainingNeeded`)
- Min/max reachable-sum pruning on sorted arrays
- Empty-selection edge case (`K = 0`)

## Practice objective

Generate `K`-element combinations in lexicographical order and count target-sum combinations efficiently using proven upper and lower bounds.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
