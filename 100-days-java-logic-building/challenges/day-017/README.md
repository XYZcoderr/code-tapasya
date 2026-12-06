# Day 17 — Alternating Patterns

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Use row and column coordinates to determine a cell's output.
- Recognize even and odd coordinate sums (`(row + column) % 2`).
- Use the remainder operator to implement two-state alternation.
- Explain why horizontal and vertical moves flip parity while diagonal moves preserve it.
- Generalize a square checkerboard (`N x N`) to a rectangular grid (`R x C`).

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Lighthouse Checkerboard](problem-01-lighthouse-checkerboard/1-question.md) | Beginner | Square checkerboard via coordinate parity | Published |
| 02 | [The Orbit Grid Switchboard](problem-02-orbit-grid-switchboard/1-question.md) | Beginner | Rectangular alternating grid (`R x C`) | Published |

## Problem 01 — The Lighthouse Checkerboard

- [Question](problem-01-lighthouse-checkerboard/1-question.md)
- [Standalone Java solution](problem-01-lighthouse-checkerboard/Main.java)
- [Solution notes](problem-01-lighthouse-checkerboard/2-solution.md)
- [Detailed explanation](problem-01-lighthouse-checkerboard/3-explanation.md)
- [Dry run](problem-01-lighthouse-checkerboard/4-dry-run.md)
- [Related practice](problem-01-lighthouse-checkerboard/5-related-questions.md)
- [Tests and edge cases](problem-01-lighthouse-checkerboard/6-tests.md)

## Problem 02 — The Orbit Grid Switchboard

- [Question](problem-02-orbit-grid-switchboard/1-question.md)
- [Standalone Java solution](problem-02-orbit-grid-switchboard/Main.java)
- [Solution notes](problem-02-orbit-grid-switchboard/2-solution.md)
- [Detailed explanation](problem-02-orbit-grid-switchboard/3-explanation.md)
- [Dry run](problem-02-orbit-grid-switchboard/4-dry-run.md)
- [Related practice](problem-02-orbit-grid-switchboard/5-related-questions.md)
- [Tests and edge cases](problem-02-orbit-grid-switchboard/6-tests.md)

## Concepts covered

- Coordinate parity (`(row + column) % 2 == 0`)
- Two-state alternation without manual toggle flags
- Independent row and column bounds (`R` and `C`)
- Single-row (`1 x C`) and single-column (`R x 1`) edge cases

## Practice objective

Learn to replace manual state-toggling flags with direct coordinate-parity formulas that work identically for square and rectangular grids.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
