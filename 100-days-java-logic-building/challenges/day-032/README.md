# Day 32 — Nested Pair Enumeration

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Enumerate all unordered index pairs `(i, j)` with `i < j` using nested loops.
- Distinguish object identity (array position) from object value when duplicates exist.
- Sort an array and skip adjacent duplicates (`i > 0` and `j > i + 1`) to emit unique value pairs.
- Use `long` arithmetic when summing two `int` values to prevent integer overflow.
- Break early from an inner loop when sorted values exceed the target sum.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Orbit Rescue Pair Coordinates](problem-01-orbit-rescue-pair-coordinates/1-question.md) | Beginner | Nested index-pair enumeration (`i < j`) | Published |
| 02 | [The Aurora Array Calibration Pairs](problem-02-aurora-array-calibration-pairs/1-question.md) | Beginner | Sorted unique value-pair enumeration | Published |

## Problem 01 — The Orbit Rescue Pair Coordinates

- [Question](problem-01-orbit-rescue-pair-coordinates/1-question.md)
- [Standalone Java solution](problem-01-orbit-rescue-pair-coordinates/Main.java)
- [Solution notes](problem-01-orbit-rescue-pair-coordinates/2-solution.md)
- [Detailed explanation](problem-01-orbit-rescue-pair-coordinates/3-explanation.md)
- [Dry run](problem-01-orbit-rescue-pair-coordinates/4-dry-run.md)
- [Related practice](problem-01-orbit-rescue-pair-coordinates/5-related-questions.md)
- [Tests and edge cases](problem-01-orbit-rescue-pair-coordinates/6-tests.md)

## Problem 02 — The Aurora Array Calibration Pairs

- [Question](problem-02-aurora-array-calibration-pairs/1-question.md)
- [Standalone Java solution](problem-02-aurora-array-calibration-pairs/Main.java)
- [Solution notes](problem-02-aurora-array-calibration-pairs/2-solution.md)
- [Detailed explanation](problem-02-aurora-array-calibration-pairs/3-explanation.md)
- [Dry run](problem-02-aurora-array-calibration-pairs/4-dry-run.md)
- [Related practice](problem-02-aurora-array-calibration-pairs/5-related-questions.md)
- [Tests and edge cases](problem-02-aurora-array-calibration-pairs/6-tests.md)

## Concepts covered

- Nested pair enumeration (`i < j`)
- Position pairs vs. unique value pairs
- Duplicate suppression via sorting (`Arrays.sort`)
- Overflow-safe `long` addition
- Early inner-loop termination on sorted arrays

## Practice objective

Master both index-pair enumeration and sorted unique value-pair enumeration using nested loops without extra hash-set storage.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
