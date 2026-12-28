# Day 39 — Combination Sum & Multi-Category Pruning

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Generate all combinations summing to `target` when each positive element may be reused any number of times.
- Avoid order-based duplicates using a non-decreasing index rule (`generate(i, ...)`).
- Prune sorted combination-sum branches as soon as `currentSum + values[i] > target`.
- Precompute suffix minimum and maximum remaining sums across categories to prune unreachable targets early.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Coral Reef: The Rescue Supply Combinations](problem-01-coral-reef-the-rescue-supply-combinations/1-question.md) | Beginner | Combination sum with unlimited reuse | Published |
| 02 | [The Volcano Watch: The Balanced Field Kit](problem-02-volcano-watch-the-balanced-field-kit/1-question.md) | Beginner | Multi-category selection with suffix-bound pruning | Published |

## Problem 01 — The Coral Reef: The Rescue Supply Combinations

- [Question](problem-01-coral-reef-the-rescue-supply-combinations/1-question.md)
- [Standalone Java solution](problem-01-coral-reef-the-rescue-supply-combinations/Main.java)
- [Solution notes](problem-01-coral-reef-the-rescue-supply-combinations/2-solution.md)
- [Detailed explanation](problem-01-coral-reef-the-rescue-supply-combinations/3-explanation.md)
- [Dry run](problem-01-coral-reef-the-rescue-supply-combinations/4-dry-run.md)
- [Related practice](problem-01-coral-reef-the-rescue-supply-combinations/5-related-questions.md)
- [Tests and edge cases](problem-01-coral-reef-the-rescue-supply-combinations/6-tests.md)

## Problem 02 — The Volcano Watch: The Balanced Field Kit

- [Question](problem-02-volcano-watch-the-balanced-field-kit/1-question.md)
- [Standalone Java solution](problem-02-volcano-watch-the-balanced-field-kit/Main.java)
- [Solution notes](problem-02-volcano-watch-the-balanced-field-kit/2-solution.md)
- [Detailed explanation](problem-02-volcano-watch-the-balanced-field-kit/3-explanation.md)
- [Dry run](problem-02-volcano-watch-the-balanced-field-kit/4-dry-run.md)
- [Related practice](problem-02-volcano-watch-the-balanced-field-kit/5-related-questions.md)
- [Tests and edge cases](problem-02-volcano-watch-the-balanced-field-kit/6-tests.md)

## Concepts covered

- Combination sum with element reuse
- Non-decreasing choice order to prevent duplicate multisets
- Overshoot pruning on sorted positive values
- Suffix min/max remaining bounds across categories
- `No solution` fallback handling

## Practice objective

Use non-decreasing index recursion and proven remaining-sum bounds to prune infeasible branches in combination-sum and multi-category search problems.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
