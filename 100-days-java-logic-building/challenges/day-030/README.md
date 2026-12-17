# Day 30 — Combined Number-Theory Reasoning

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Combine primality testing, perfect-number checking, and coprimality (`gcd == 1`) into one clean pipeline.
- Decompose multi-condition number-theory rules into small, readable helper methods (`isPrime`, `isPerfect`, `gcd`, `qualifies`).
- Apply safe early elimination (skipping multiples of `2` and `3` other than `2` and `3`) without changing correctness.
- Verify inclusive range boundaries `[left, right]` and edge cases (`2`, `3`, `6`, `28`).

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Volcanic Observatory Number Fingerprint](01-the-volcanic-observatory-number-fingerprint/1-question.md) | Beginner | Combined prime, non-perfect, and coprime filter | Published |
| 02 | [The Asteroid Belt Early Elimination Radar](02-the-asteroid-belt-early-elimination-radar/1-question.md) | Beginner | Early-elimination pre-filtering on combined checks | Published |

## Problem 01 — The Volcanic Observatory Number Fingerprint

- [Question](01-the-volcanic-observatory-number-fingerprint/1-question.md)
- [Standalone Java solution](01-the-volcanic-observatory-number-fingerprint/Main.java)
- [Solution notes](01-the-volcanic-observatory-number-fingerprint/2-solution.md)
- [Detailed explanation](01-the-volcanic-observatory-number-fingerprint/3-explanation.md)
- [Dry run](01-the-volcanic-observatory-number-fingerprint/4-dry-run.md)
- [Related practice](01-the-volcanic-observatory-number-fingerprint/5-related-questions.md)
- [Tests and edge cases](01-the-volcanic-observatory-number-fingerprint/6-tests.md)

## Problem 02 — The Asteroid Belt Early Elimination Radar

- [Question](02-the-asteroid-belt-early-elimination-radar/1-question.md)
- [Standalone Java solution](02-the-asteroid-belt-early-elimination-radar/Main.java)
- [Solution notes](02-the-asteroid-belt-early-elimination-radar/2-solution.md)
- [Detailed explanation](02-the-asteroid-belt-early-elimination-radar/3-explanation.md)
- [Dry run](02-the-asteroid-belt-early-elimination-radar/4-dry-run.md)
- [Related practice](02-the-asteroid-belt-early-elimination-radar/5-related-questions.md)
- [Tests and edge cases](02-the-asteroid-belt-early-elimination-radar/6-tests.md)

## Concepts covered

- Composing `isPrime`, `isPerfect`, and `gcd` helpers
- Short-circuit `&&` evaluation order
- Safe early elimination (`% 2 == 0 || % 3 == 0` excluding `2` and `3`)
- Inclusive range counting `[left, right]`
- Edge-case verification (`2`, `3`, primes, and `reference`)

## Practice objective

Synthesize Phase 3 number-theory helpers into a single, fast range-filtering pipeline with safe early elimination.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
