# Day 23 — GCD and Euclidean Algorithm

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Understand the Greatest Common Divisor (GCD) as the largest positive integer dividing two numbers evenly.
- Implement the Euclidean algorithm using `while (b != 0)` and `%`.
- Preserve original input values when downstream calculations depend on them.
- Explain `O(log(min(a, b)))` time and `O(1)` space complexity.
- Test edge cases including coprime numbers, multiples, equal inputs, and `1`.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Rescue Beacon Synchronization](01-rescue-beacon-synchronization/1-question.md) | Beginner | Euclidean algorithm for GCD | Published |
| 02 | [The Ceramic Tile Cutting Optimizer](02-ceramic-tile-cutting-optimizer/1-question.md) | Beginner | GCD applied to grid tiling | Published |

## Problem 01 — The Rescue Beacon Synchronization

- [Question](01-rescue-beacon-synchronization/1-question.md)
- [Standalone Java solution](01-rescue-beacon-synchronization/Main.java)
- [Solution notes](01-rescue-beacon-synchronization/2-solution.md)
- [Detailed explanation](01-rescue-beacon-synchronization/3-explanation.md)
- [Dry run](01-rescue-beacon-synchronization/4-dry-run.md)
- [Related practice](01-rescue-beacon-synchronization/5-related-questions.md)
- [Tests and edge cases](01-rescue-beacon-synchronization/6-tests.md)

## Problem 02 — The Ceramic Tile Cutting Optimizer

- [Question](02-ceramic-tile-cutting-optimizer/1-question.md)
- [Standalone Java solution](02-ceramic-tile-cutting-optimizer/Main.java)
- [Solution notes](02-ceramic-tile-cutting-optimizer/2-solution.md)
- [Detailed explanation](02-ceramic-tile-cutting-optimizer/3-explanation.md)
- [Dry run](02-ceramic-tile-cutting-optimizer/4-dry-run.md)
- [Related practice](02-ceramic-tile-cutting-optimizer/5-related-questions.md)
- [Tests and edge cases](02-ceramic-tile-cutting-optimizer/6-tests.md)

## Concepts covered

- Greatest Common Divisor (GCD)
- Euclidean algorithm (`gcd(a, b) = gcd(b, a % b)`)
- Preserving original inputs before in-place reduction
- `O(log(min(a, b)))` time complexity
- Coprime and boundary-case testing

## Practice objective

Implement the Euclidean algorithm cleanly in Java and apply GCD to solve exact-division layout problems.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
