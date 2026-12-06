# Day 16 — Symmetry

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Derive leading-space counts (`N - row`) from the current row number.
- Recognize the odd-number sequence (`2 * row - 1`) in centered patterns.
- Build a symmetric diamond from an expanding phase (`1` to `N`) and a contracting phase (`N - 1` down to `1`).
- Avoid printing the middle row twice.
- Compare time (`O(N^2)`) and auxiliary space (`O(1)`) complexity for pattern generation.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Aurora Light Pyramid](problem-01-aurora-light-pyramid/1-question.md) | Beginner | Centered pyramid with leading spaces | Published |
| 02 | [The Snowflake's Diamond Trail](problem-02-snowflakes-diamond-trail/1-question.md) | Beginner | Symmetric diamond (expanding + contracting phases) | Published |

## Problem 01 — The Aurora Light Pyramid

- [Question](problem-01-aurora-light-pyramid/1-question.md)
- [Standalone Java solution](problem-01-aurora-light-pyramid/Main.java)
- [Solution notes](problem-01-aurora-light-pyramid/2-solution.md)
- [Detailed explanation](problem-01-aurora-light-pyramid/3-explanation.md)
- [Dry run](problem-01-aurora-light-pyramid/4-dry-run.md)
- [Related practice](problem-01-aurora-light-pyramid/5-related-questions.md)
- [Tests and edge cases](problem-01-aurora-light-pyramid/6-tests.md)

## Problem 02 — The Snowflake's Diamond Trail

- [Question](problem-02-snowflakes-diamond-trail/1-question.md)
- [Standalone Java solution](problem-02-snowflakes-diamond-trail/Main.java)
- [Solution notes](problem-02-snowflakes-diamond-trail/2-solution.md)
- [Detailed explanation](problem-02-snowflakes-diamond-trail/3-explanation.md)
- [Dry run](problem-02-snowflakes-diamond-trail/4-dry-run.md)
- [Related practice](problem-02-snowflakes-diamond-trail/5-related-questions.md)
- [Tests and edge cases](problem-02-snowflakes-diamond-trail/6-tests.md)

## Concepts covered

- Leading-space alignment (`N - row`)
- Odd-number symbol counts (`2 * row - 1`)
- Two-phase symmetric loops (ascending then descending)
- Single middle-row guarantee
- `O(N^2)` time and `O(1)` auxiliary space

## Practice objective

Learn to decompose centered and symmetric patterns into independent formulas for leading spaces and symbols, then reuse those formulas across mirrored phases.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
