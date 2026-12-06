# Day 12 — Counting Loops

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Traverse an inclusive integer range `[L, R]` using a `for` loop.
- Use the modulo operator (`%`) to test divisibility inside a loop.
- Maintain a counter that increments only when a condition is true.
- Combine multiple divisibility conditions using logical `AND` (`&&`).
- Distinguish a counter from a sum accumulator.
- Handle ranges with zero qualifying values and single-element ranges (`L == R`).

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Kingdom's Eligible Harvest](problem-01-kingdoms-eligible-harvest/1-question.md) | Beginner | Conditional counting and divisibility | Published |
| 02 | [The Royal Festival's Double-Qualified Days](problem-02-royal-festivals-double-qualified-days/1-question.md) | Beginner | Compound Boolean `AND` counting | Published |

## Problem 01 — The Kingdom's Eligible Harvest

- [Question](problem-01-kingdoms-eligible-harvest/1-question.md)
- [Standalone Java solution](problem-01-kingdoms-eligible-harvest/Main.java)
- [Solution notes](problem-01-kingdoms-eligible-harvest/2-solution.md)
- [Detailed explanation](problem-01-kingdoms-eligible-harvest/3-explanation.md)
- [Dry run](problem-01-kingdoms-eligible-harvest/4-dry-run.md)
- [Related practice](problem-01-kingdoms-eligible-harvest/5-related-questions.md)
- [Tests and edge cases](problem-01-kingdoms-eligible-harvest/6-tests.md)

## Problem 02 — The Royal Festival's Double-Qualified Days

- [Question](problem-02-royal-festivals-double-qualified-days/1-question.md)
- [Standalone Java solution](problem-02-royal-festivals-double-qualified-days/Main.java)
- [Solution notes](problem-02-royal-festivals-double-qualified-days/2-solution.md)
- [Detailed explanation](problem-02-royal-festivals-double-qualified-days/3-explanation.md)
- [Dry run](problem-02-royal-festivals-double-qualified-days/4-dry-run.md)
- [Related practice](problem-02-royal-festivals-double-qualified-days/5-related-questions.md)
- [Tests and edge cases](problem-02-royal-festivals-double-qualified-days/6-tests.md)

## Concepts covered

- Inclusive range traversal (`L` through `R`, `R - L + 1` iterations)
- Divisibility testing with `number % k == 0`
- Counter initialization and conditional increment (`count++`)
- Compound conditions with logical `AND` (`&&`)
- Edge cases: empty qualifying sets (`0`) and single-value ranges (`L == R`)

## Practice objective

Combine iteration with conditional logic so you can filter and count qualifying values across any inclusive integer range.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
