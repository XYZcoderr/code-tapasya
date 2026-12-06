# Day 20 — Loop Invariants

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Extract and remove decimal digits using `% 10` and `/ 10`.
- Use accumulators correctly and reset them between transformation passes.
- Distinguish a single transformation from repeated transformations.
- State and prove loop invariants (initialization, maintenance, termination).
- Connect repeated digit sums to the digital root without replacing the required loop-based solution.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Meteorologist's Digital Tally](problem-01-meteorologists-digital-tally/1-question.md) | Beginner | Digit accumulation and single-loop invariant | Published |
| 02 | [The Satellite's Signal Stabilizer](problem-02-satellites-signal-stabilizer/1-question.md) | Beginner to Intermediate | Repeated digit-sum transformation (nested `while` loops) | Published |

## Problem 01 — The Meteorologist's Digital Tally

- [Question](problem-01-meteorologists-digital-tally/1-question.md)
- [Standalone Java solution](problem-01-meteorologists-digital-tally/Main.java)
- [Solution notes](problem-01-meteorologists-digital-tally/2-solution.md)
- [Detailed explanation](problem-01-meteorologists-digital-tally/3-explanation.md)
- [Dry run](problem-01-meteorologists-digital-tally/4-dry-run.md)
- [Related practice](problem-01-meteorologists-digital-tally/5-related-questions.md)
- [Tests and edge cases](problem-01-meteorologists-digital-tally/6-tests.md)

## Problem 02 — The Satellite's Signal Stabilizer

- [Question](problem-02-satellites-signal-stabilizer/1-question.md)
- [Standalone Java solution](problem-02-satellites-signal-stabilizer/Main.java)
- [Solution notes](problem-02-satellites-signal-stabilizer/2-solution.md)
- [Detailed explanation](problem-02-satellites-signal-stabilizer/3-explanation.md)
- [Dry run](problem-02-satellites-signal-stabilizer/4-dry-run.md)
- [Related practice](problem-02-satellites-signal-stabilizer/5-related-questions.md)
- [Tests and edge cases](problem-02-satellites-signal-stabilizer/6-tests.md)

## Concepts covered

- Digit extraction (`% 10`) and removal (`/ 10`)
- Single-loop vs. nested-loop invariants
- Accumulator reset on each outer-loop pass
- Termination proofs (strictly decreasing values)
- Arithmetic-only processing without `String` conversion

## Practice objective

Reason formally about what stays true across every iteration of a loop, and apply that discipline to both single-pass and repeated digit transformations.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
