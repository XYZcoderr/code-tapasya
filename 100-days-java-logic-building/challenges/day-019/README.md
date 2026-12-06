# Day 19 — Repeated Transformations

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Extract the last decimal digit with `% 10` and remove it with `/ 10`.
- Construct a reversed integer using `reversed = reversed * 10 + digit`.
- Detect `int` overflow *before* multiplying by `10` or adding the next digit.
- Preserve the original input value when a later comparison needs it.
- Handle zero, negative values, and trailing zeroes cleanly.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Odometer Rewind](problem-01-odometer-rewind/1-question.md) | Beginner | Signed integer reversal with overflow detection | Published |
| 02 | [The Palindrome Checkpoint](problem-02-palindrome-checkpoint/1-question.md) | Beginner | Arithmetic-only decimal palindrome check | Published |

## Problem 01 — The Odometer Rewind

- [Question](problem-01-odometer-rewind/1-question.md)
- [Standalone Java solution](problem-01-odometer-rewind/Main.java)
- [Solution notes](problem-01-odometer-rewind/2-solution.md)
- [Detailed explanation](problem-01-odometer-rewind/3-explanation.md)
- [Dry run](problem-01-odometer-rewind/4-dry-run.md)
- [Related practice](problem-01-odometer-rewind/5-related-questions.md)
- [Tests and edge cases](problem-01-odometer-rewind/6-tests.md)

## Problem 02 — The Palindrome Checkpoint

- [Question](problem-02-palindrome-checkpoint/1-question.md)
- [Standalone Java solution](problem-02-palindrome-checkpoint/Main.java)
- [Solution notes](problem-02-palindrome-checkpoint/2-solution.md)
- [Detailed explanation](problem-02-palindrome-checkpoint/3-explanation.md)
- [Dry run](problem-02-palindrome-checkpoint/4-dry-run.md)
- [Related practice](problem-02-palindrome-checkpoint/5-related-questions.md)
- [Tests and edge cases](problem-02-palindrome-checkpoint/6-tests.md)

## Concepts covered

- Digit extraction (`% 10`) and removal (`/ 10`)
- Number reconstruction (`* 10 + digit`)
- Pre-operation `Integer.MAX_VALUE` / `Integer.MIN_VALUE` overflow checks
- Preserving original state (`original` vs. `remaining`)
- Arithmetic-only palindrome verification

## Practice objective

Use the digit-removal loop from Day 18 to build transformed numbers, guard against `int` overflow, and compare transformed results against the original input.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
