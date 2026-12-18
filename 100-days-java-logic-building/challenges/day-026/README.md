# Day 26 — Perfect Numbers & Divisor-Sum Sieve

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Define a perfect number using the sum of its positive proper divisors.
- Compute the proper-divisor sum of `N` in `O(√N)` time while excluding `N` itself.
- Precompute proper-divisor sums across a range `[left, right]` using a divisor-sum sieve in `O(R log R)` time.
- Handle edge cases such as `N = 1`, single-element ranges, and ranges with no perfect numbers (`NONE`).

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Lighthouse Ledger Perfect Number Audit](01-the-lighthouse-ledger-perfect-number-audit/1-question.md) | Beginner | Proper-divisor sum and perfect number check (`O(√N)`) | Published |
| 02 | [The Archive of Balanced Numbers Range Sieve](02-archive-of-balanced-numbers-range-sieve/1-question.md) | Beginner | Range divisor-sum sieve (`O(R log R)`) | Published |

## Problem 01 — The Lighthouse Ledger Perfect Number Audit

- [Question](01-the-lighthouse-ledger-perfect-number-audit/1-question.md)
- [Standalone Java solution](01-the-lighthouse-ledger-perfect-number-audit/Main.java)
- [Solution notes](01-the-lighthouse-ledger-perfect-number-audit/2-solution.md)
- [Detailed explanation](01-the-lighthouse-ledger-perfect-number-audit/3-explanation.md)
- [Dry run](01-the-lighthouse-ledger-perfect-number-audit/4-dry-run.md)
- [Related practice](01-the-lighthouse-ledger-perfect-number-audit/5-related-questions.md)
- [Tests and edge cases](01-the-lighthouse-ledger-perfect-number-audit/6-tests.md)

## Problem 02 — The Archive of Balanced Numbers Range Sieve

- [Question](02-archive-of-balanced-numbers-range-sieve/1-question.md)
- [Standalone Java solution](02-archive-of-balanced-numbers-range-sieve/Main.java)
- [Solution notes](02-archive-of-balanced-numbers-range-sieve/2-solution.md)
- [Detailed explanation](02-archive-of-balanced-numbers-range-sieve/3-explanation.md)
- [Dry run](02-archive-of-balanced-numbers-range-sieve/4-dry-run.md)
- [Related practice](02-archive-of-balanced-numbers-range-sieve/5-related-questions.md)
- [Tests and edge cases](02-archive-of-balanced-numbers-range-sieve/6-tests.md)

## Concepts covered

- Positive proper divisors (`< N`)
- Perfect numbers (`6`, `28`, `496`, ...)
- `O(√N)` proper-divisor sum with square-root deduplication
- Divisor-sum sieve (`O(R log R)`) for range queries
- Empty-result handling (`NONE`)

## Practice objective

Compute proper-divisor sums accurately for both single-number checks and multi-number ranges, keeping `N` itself excluded from its own sum.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
