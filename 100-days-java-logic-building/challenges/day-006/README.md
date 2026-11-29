# Day 06 — Boundary Conditions

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Reason about the exact edges of a permitted range.
- Distinguish inclusive endpoints (`>=`, `<=`) from exclusive endpoints (`>`, `<`).
- Model closed intervals `[a, b]` and half-open intervals `[a, b)` in Java.
- Combine lower and upper boundary checks using `&&`.
- Test values immediately below, at, and above each boundary.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Aurora Rescue Drone's Launch Check](problem-01-aurora-rescue-drone-launch-check/1-question.md) | Beginner | Closed interval `[minimumSafe, maximumSafe]` | Published |
| 02 | [The Midnight Museum's Entry Window](problem-02-midnight-museum-entry-window/1-question.md) | Beginner | Half-open interval `[openingMinute, closingMinute)` | Published |

## Problem 01 — The Aurora Rescue Drone's Launch Check

- [Question](problem-01-aurora-rescue-drone-launch-check/1-question.md)
- [Standalone Java solution](problem-01-aurora-rescue-drone-launch-check/Main.java)
- [Solution notes](problem-01-aurora-rescue-drone-launch-check/2-solution.md)
- [Detailed explanation](problem-01-aurora-rescue-drone-launch-check/3-explanation.md)
- [Dry run](problem-01-aurora-rescue-drone-launch-check/4-dry-run.md)
- [Related practice](problem-01-aurora-rescue-drone-launch-check/5-related-questions.md)
- [Tests and edge cases](problem-01-aurora-rescue-drone-launch-check/6-tests.md)

## Problem 02 — The Midnight Museum's Entry Window

- [Question](problem-02-midnight-museum-entry-window/1-question.md)
- [Standalone Java solution](problem-02-midnight-museum-entry-window/Main.java)
- [Solution notes](problem-02-midnight-museum-entry-window/2-solution.md)
- [Detailed explanation](problem-02-midnight-museum-entry-window/3-explanation.md)
- [Dry run](problem-02-midnight-museum-entry-window/4-dry-run.md)
- [Related practice](problem-02-midnight-museum-entry-window/5-related-questions.md)
- [Tests and edge cases](problem-02-midnight-museum-entry-window/6-tests.md)

## Concepts covered

- Closed intervals `[a, b]` vs. half-open intervals `[a, b)`
- Inclusive vs. exclusive relational operators (`>=`, `<=`, `>`, `<`)
- Off-by-one boundary reasoning
- Combining range checks with logical AND (`&&`)
- Boundary-value testing (below, at, and above limits)

## Practice objective

Translate range limits into exact relational operators, and verify every boundary with inputs just inside and just outside the permitted window.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
