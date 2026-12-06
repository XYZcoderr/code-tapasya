# Day 15 — Numerical Patterns

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Derive row length from the current row number.
- Distinguish the row variable from the inner-loop repetition counter.
- Decide whether the printed value comes from the row number or from a running state variable.
- Preserve a running counter across row boundaries without resetting it.
- Format values with single-space separators and no trailing spaces.
- Explain why both triangular patterns take `O(N^2)` time.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Observatory's Number Ladder](problem-01-observatory-number-ladder/1-question.md) | Beginner | Row-derived numerical triangle | Published |
| 02 | [The Signal Tower's Counting Cascade](problem-02-signal-tower-counting-cascade/1-question.md) | Beginner | Running counter across rows (Floyd's triangle) | Published |

## Problem 01 — The Observatory's Number Ladder

- [Question](problem-01-observatory-number-ladder/1-question.md)
- [Standalone Java solution](problem-01-observatory-number-ladder/Main.java)
- [Solution notes](problem-01-observatory-number-ladder/2-solution.md)
- [Detailed explanation](problem-01-observatory-number-ladder/3-explanation.md)
- [Dry run](problem-01-observatory-number-ladder/4-dry-run.md)
- [Related practice](problem-01-observatory-number-ladder/5-related-questions.md)
- [Tests and edge cases](problem-01-observatory-number-ladder/6-tests.md)

## Problem 02 — The Signal Tower's Counting Cascade

- [Question](problem-02-signal-tower-counting-cascade/1-question.md)
- [Standalone Java solution](problem-02-signal-tower-counting-cascade/Main.java)
- [Solution notes](problem-02-signal-tower-counting-cascade/2-solution.md)
- [Detailed explanation](problem-02-signal-tower-counting-cascade/3-explanation.md)
- [Dry run](problem-02-signal-tower-counting-cascade/4-dry-run.md)
- [Related practice](problem-02-signal-tower-counting-cascade/5-related-questions.md)
- [Tests and edge cases](problem-02-signal-tower-counting-cascade/6-tests.md)

## Concepts covered

- Row-dependent inner-loop bounds (`count <= row`)
- Row-based values vs. persistent running counters
- State preservation across outer-loop iterations
- Separator formatting (`if (count > 1)`)
- Triangular number of printed entries (`N * (N + 1) / 2`)

## Practice objective

Learn to separate *how many* items a row prints from *what* value each position prints, and know when state must persist outside the inner loop.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
