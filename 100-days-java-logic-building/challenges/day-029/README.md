# Day 29 — Coprime Numbers

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Define coprime (relatively prime) integers as pairs with `gcd(a, b) == 1`.
- Check coprimality of 64-bit `long` integers in `O(log(min(a, b)))` time using the Euclidean algorithm.
- Count how many integers in an inclusive range `[left, right]` are coprime with a reference number.
- Test edge cases including `1`, prime pairs, equal inputs, and single-element ranges.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Navigation Beacon Coprimality Check](01-the-navigation-beacon-coprimality-check/1-question.md) | Beginner | Coprimality check via `gcd(a, b) == 1` | Published |
| 02 | [The Forest Canopy Coprime Population](02-the-forest-canopy-coprime-population/1-question.md) | Beginner | Counting coprime integers in `[left, right]` | Published |

## Problem 01 — The Navigation Beacon Coprimality Check

- [Question](01-the-navigation-beacon-coprimality-check/1-question.md)
- [Standalone Java solution](01-the-navigation-beacon-coprimality-check/Main.java)
- [Solution notes](01-the-navigation-beacon-coprimality-check/2-solution.md)
- [Detailed explanation](01-the-navigation-beacon-coprimality-check/3-explanation.md)
- [Dry run](01-the-navigation-beacon-coprimality-check/4-dry-run.md)
- [Related practice](01-the-navigation-beacon-coprimality-check/5-related-questions.md)
- [Tests and edge cases](01-the-navigation-beacon-coprimality-check/6-tests.md)

## Problem 02 — The Forest Canopy Coprime Population

- [Question](02-the-forest-canopy-coprime-population/1-question.md)
- [Standalone Java solution](02-the-forest-canopy-coprime-population/Main.java)
- [Solution notes](02-the-forest-canopy-coprime-population/2-solution.md)
- [Detailed explanation](02-the-forest-canopy-coprime-population/3-explanation.md)
- [Dry run](02-the-forest-canopy-coprime-population/4-dry-run.md)
- [Related practice](02-the-forest-canopy-coprime-population/5-related-questions.md)
- [Tests and edge cases](02-the-forest-canopy-coprime-population/6-tests.md)

## Concepts covered

- Coprime (relatively prime) integers (`gcd(a, b) == 1`)
- Euclidean algorithm with 64-bit `long`
- Reusable `gcd` helper method
- Range counting over `[left, right]`
- Edge-case testing (`1`, equal inputs, single-element ranges)

## Practice objective

Use `gcd(a, b) == 1` to test coprimality directly and count coprime candidates across an inclusive range.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
