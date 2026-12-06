# Day 14 — Row-Column Relationships

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Interpret nested loops as row-and-column coordinate traversal.
- Separate grid traversal from the decision made at each `(row, column)` cell.
- Translate visual boundaries (top, bottom, left, right) into a compound Boolean `OR` condition.
- Preserve pattern width by printing spaces for interior cells.
- Handle small boundary cases such as `N = 1` and `N = 2`.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Museum's Pixel Display](problem-01-museum-pixel-display/1-question.md) | Beginner | Solid `N x N` grid traversal | Published |
| 02 | [The Greenhouse Window Frame](problem-02-greenhouse-window-frame/1-question.md) | Beginner | Hollow `N x N` boundary conditions | Published |

## Problem 01 — The Museum's Pixel Display

- [Question](problem-01-museum-pixel-display/1-question.md)
- [Standalone Java solution](problem-01-museum-pixel-display/Main.java)
- [Solution notes](problem-01-museum-pixel-display/2-solution.md)
- [Detailed explanation](problem-01-museum-pixel-display/3-explanation.md)
- [Dry run](problem-01-museum-pixel-display/4-dry-run.md)
- [Related practice](problem-01-museum-pixel-display/5-related-questions.md)
- [Tests and edge cases](problem-01-museum-pixel-display/6-tests.md)

## Problem 02 — The Greenhouse Window Frame

- [Question](problem-02-greenhouse-window-frame/1-question.md)
- [Standalone Java solution](problem-02-greenhouse-window-frame/Main.java)
- [Solution notes](problem-02-greenhouse-window-frame/2-solution.md)
- [Detailed explanation](problem-02-greenhouse-window-frame/3-explanation.md)
- [Dry run](problem-02-greenhouse-window-frame/4-dry-run.md)
- [Related practice](problem-02-greenhouse-window-frame/5-related-questions.md)
- [Tests and edge cases](problem-02-greenhouse-window-frame/6-tests.md)

## Concepts covered

- Row-and-column coordinate modeling (`1`-based indexing)
- Fixed inner-loop bounds for square grids
- Boundary membership (`row == 1 || row == N || column == 1 || column == N`)
- Interior spaces vs. omitted characters
- `print` vs. `println` for row construction

## Practice objective

Learn to think of 2D patterns as coordinate grids where every cell is visited and a clean Boolean rule decides what to print.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
