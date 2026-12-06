# Day 13 — Nested Loops

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Use an outer loop for rows and an inner loop for columns.
- Trace how the inner loop reinitializes and completes all its iterations for each outer-loop step.
- Distinguish fixed inner-loop bounds (rectangular grids) from row-dependent bounds (triangular patterns).
- Format each row with single spaces between stars and no trailing spaces.
- Calculate total inner-loop executions for both rectangular (`R * C`) and triangular (`N * (N + 1) / 2`) patterns.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Greenhouse Light Grid](problem-01-greenhouse-light-grid/1-question.md) | Beginner | Rectangular nested loops (rows and columns) | Published |
| 02 | [The Metro Station Staircase Display](problem-02-metro-station-staircase-display/1-question.md) | Beginner | Row-dependent nested loops (right-angled triangle) | Published |

## Problem 01 — The Greenhouse Light Grid

- [Question](problem-01-greenhouse-light-grid/1-question.md)
- [Standalone Java solution](problem-01-greenhouse-light-grid/Main.java)
- [Solution notes](problem-01-greenhouse-light-grid/2-solution.md)
- [Detailed explanation](problem-01-greenhouse-light-grid/3-explanation.md)
- [Dry run](problem-01-greenhouse-light-grid/4-dry-run.md)
- [Related practice](problem-01-greenhouse-light-grid/5-related-questions.md)
- [Tests and edge cases](problem-01-greenhouse-light-grid/6-tests.md)

## Problem 02 — The Metro Station Staircase Display

- [Question](problem-02-metro-station-staircase-display/1-question.md)
- [Standalone Java solution](problem-02-metro-station-staircase-display/Main.java)
- [Solution notes](problem-02-metro-station-staircase-display/2-solution.md)
- [Detailed explanation](problem-02-metro-station-staircase-display/3-explanation.md)
- [Dry run](problem-02-metro-station-staircase-display/4-dry-run.md)
- [Related practice](problem-02-metro-station-staircase-display/5-related-questions.md)
- [Tests and edge cases](problem-02-metro-station-staircase-display/6-tests.md)

## Concepts covered

- Nested `for` loops (outer row loop, inner column loop)
- Inner-loop reinitialization on every row
- Fixed vs. row-dependent inner-loop bounds
- Row-by-row output and newline placement
- Time complexity of rectangular (`O(R * C)`) and triangular (`O(N^2)`) loops

## Practice objective

Master two-dimensional iteration so you can model row-column relationships cleanly and predict exact loop counts before coding.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
