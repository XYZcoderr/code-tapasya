# Day 22 — Divisor Enumeration

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Enumerate all positive divisors of `N` in ascending order in `O(√N)` time and `O(1)` auxiliary space.
- Use factor pairs `(d, N / d)` to avoid scanning beyond `√N`.
- Handle perfect squares so the square root is printed or counted only once.
- Count divisors directly without storing them in an array or list.
- Test edge cases including `1`, prime numbers, composite numbers, and perfect squares.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Tidal Observatory Array Layouts](01-tidal-observatory-array-layouts/1-question.md) | Beginner | Sorted divisor enumeration in `O(√N)` time, `O(1)` space | Published |
| 02 | [The Archive Vault Block Count](02-archive-vault-block-count/1-question.md) | Beginner | Divisor counting via factor pairs | Published |

## Problem 01 — The Tidal Observatory Array Layouts

- [Question](01-tidal-observatory-array-layouts/1-question.md)
- [Standalone Java solution](01-tidal-observatory-array-layouts/Main.java)
- [Solution notes](01-tidal-observatory-array-layouts/2-solution.md)
- [Detailed explanation](01-tidal-observatory-array-layouts/3-explanation.md)
- [Dry run](01-tidal-observatory-array-layouts/4-dry-run.md)
- [Related practice](01-tidal-observatory-array-layouts/5-related-questions.md)
- [Tests and edge cases](01-tidal-observatory-array-layouts/6-tests.md)

## Problem 02 — The Archive Vault Block Count

- [Question](02-archive-vault-block-count/1-question.md)
- [Standalone Java solution](02-archive-vault-block-count/Main.java)
- [Solution notes](02-archive-vault-block-count/2-solution.md)
- [Detailed explanation](02-archive-vault-block-count/3-explanation.md)
- [Dry run](02-archive-vault-block-count/4-dry-run.md)
- [Related practice](02-archive-vault-block-count/5-related-questions.md)
- [Tests and edge cases](02-archive-vault-block-count/6-tests.md)

## Concepts covered

- Factor-pair symmetry around `√N`
- Two-pass divisor printing for ascending order without extra memory
- Perfect-square deduplication (`d == N / d`)
- Divisor counting in `O(√N)` time
- Boundary testing (`N = 1`, primes, perfect squares)

## Practice objective

Use factor-pair symmetry to list and count all positive divisors in `O(√N)` time without extra storage, handling perfect squares cleanly.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
