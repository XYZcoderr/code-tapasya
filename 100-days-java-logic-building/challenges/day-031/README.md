# Day 31 — Enumeration & Candidate Space Reduction

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Enumerate every candidate in an inclusive range `[L, R]` when a direct scan is the clearest, most reliable approach.
- Combine primality testing and digit reversal to identify Emirp numbers (non-palindromic primes whose reversal is also prime).
- Transform a brute-force range scan into a root-based enumeration (`ceil(√L)` to `floor(√R)`).
- Use divisibility invariants (`3 | n² ⇔ 3 | n`) to step through qualifying roots in `O((√R - √L) / 3)` time.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Lighthouse Cipher Emirp Signals](problem-01-lighthouse-cipher-emirp-signals/1-question.md) | Beginner | Emirp number enumeration (`isPrime`, `reverseNumber`) | Published |
| 02 | [The Arctic Specimen Square Triage](problem-02-arctic-specimen-square-triage/1-question.md) | Beginner | Root-based square enumeration with mod-3 stepping | Published |

## Problem 01 — The Lighthouse Cipher Emirp Signals

- [Question](problem-01-lighthouse-cipher-emirp-signals/1-question.md)
- [Standalone Java solution](problem-01-lighthouse-cipher-emirp-signals/Main.java)
- [Solution notes](problem-01-lighthouse-cipher-emirp-signals/2-solution.md)
- [Detailed explanation](problem-01-lighthouse-cipher-emirp-signals/3-explanation.md)
- [Dry run](problem-01-lighthouse-cipher-emirp-signals/4-dry-run.md)
- [Related practice](problem-01-lighthouse-cipher-emirp-signals/5-related-questions.md)
- [Tests and edge cases](problem-01-lighthouse-cipher-emirp-signals/6-tests.md)

## Problem 02 — The Arctic Specimen Square Triage

- [Question](problem-02-arctic-specimen-square-triage/1-question.md)
- [Standalone Java solution](problem-02-arctic-specimen-square-triage/Main.java)
- [Solution notes](problem-02-arctic-specimen-square-triage/2-solution.md)
- [Detailed explanation](problem-02-arctic-specimen-square-triage/3-explanation.md)
- [Dry run](problem-02-arctic-specimen-square-triage/4-dry-run.md)
- [Related practice](problem-02-arctic-specimen-square-triage/5-related-questions.md)
- [Tests and edge cases](problem-02-arctic-specimen-square-triage/6-tests.md)

## Concepts covered

- Emirp numbers vs. palindromic primes
- Helper-method composition (`isPrime`, `reverseNumber`, `isEmirp`)
- Exact integer `floorSquareRoot` and `ceilSquareRoot` without floating-point drift
- Candidate-space reduction via `3 | n² ⇔ 3 | n`
- `-1` fallback when no candidate qualifies

## Practice objective

Compare direct range enumeration with mathematical candidate-space reduction, and implement both cleanly using exact integer arithmetic.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
