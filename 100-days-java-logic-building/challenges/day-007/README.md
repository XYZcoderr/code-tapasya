# Day 07 — Piecewise Logic

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Divide an input domain into ordered, non-overlapping cases.
- Distinguish flat category pricing from progressive (cumulative) band pricing.
- Order `if-else if-else` thresholds cleanly so each branch handles its exact range.
- Use `long` arithmetic when cumulative totals can exceed `int` range.
- Test values below, at, and above every pricing threshold.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Skyrail Courier Guild's Cargo Insurance](problem-01-skyrail-cargo-insurance/1-question.md) | Beginner | Flat category pricing with ordered thresholds | Published |
| 02 | [The Undersea City's Water Conservation Bill](problem-02-undersea-city-water-bill/1-question.md) | Beginner | Progressive band pricing and `long` arithmetic | Published |

## Problem 01 — The Skyrail Courier Guild's Cargo Insurance

- [Question](problem-01-skyrail-cargo-insurance/1-question.md)
- [Standalone Java solution](problem-01-skyrail-cargo-insurance/Main.java)
- [Solution notes](problem-01-skyrail-cargo-insurance/2-solution.md)
- [Detailed explanation](problem-01-skyrail-cargo-insurance/3-explanation.md)
- [Dry run](problem-01-skyrail-cargo-insurance/4-dry-run.md)
- [Related practice](problem-01-skyrail-cargo-insurance/5-related-questions.md)
- [Tests and edge cases](problem-01-skyrail-cargo-insurance/6-tests.md)

## Problem 02 — The Undersea City's Water Conservation Bill

- [Question](problem-02-undersea-city-water-bill/1-question.md)
- [Standalone Java solution](problem-02-undersea-city-water-bill/Main.java)
- [Solution notes](problem-02-undersea-city-water-bill/2-solution.md)
- [Detailed explanation](problem-02-undersea-city-water-bill/3-explanation.md)
- [Dry run](problem-02-undersea-city-water-bill/4-dry-run.md)
- [Related practice](problem-02-undersea-city-water-bill/5-related-questions.md)
- [Tests and edge cases](problem-02-undersea-city-water-bill/6-tests.md)

## Concepts covered

- Piecewise functions and ordered `if-else if-else` chains
- Flat category selection vs. progressive slab calculation
- Base-plus-excess formulas for cumulative bands
- Overflow-safe `long` multiplication
- Threshold boundary testing

## Practice objective

Identify whether a piecewise rule picks a single flat value or accumulates across bands, then implement the ordered branches cleanly in Java.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
