# Day 21 — Prime Numbers

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- State the exact mathematical definition of a prime number.
- Distinguish prime, composite, and values that are neither (`<= 1`).
- Build a divisor-search algorithm in Java using `while` and `%`.
- Prove why checking candidate divisors up to `√N` is sufficient.
- Translate `divisor <= √N` into overflow-safe `divisor <= number / divisor`.
- Explain `O(√N)` time and `O(1)` auxiliary-space complexity and test key edge cases.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Observatory Signal Purity Test](01-observatory-signal-purity-test/1-question.md) | Beginner | Primality testing and `O(√N)` divisor search | Published |
| 02 | [The Underground Tunnel Factor Hunt](02-underground-tunnel-factor-hunt/1-question.md) | Beginner | Prime/composite classification and factor-pair extraction | Published |

## Problem 01 — The Observatory Signal Purity Test

- [Question](01-observatory-signal-purity-test/1-question.md)
- [Standalone Java solution](01-observatory-signal-purity-test/Main.java)
- [Solution notes](01-observatory-signal-purity-test/2-solution.md)
- [Detailed explanation](01-observatory-signal-purity-test/3-explanation.md)
- [Dry run](01-observatory-signal-purity-test/4-dry-run.md)
- [Related practice](01-observatory-signal-purity-test/5-related-questions.md)
- [Tests and edge cases](01-observatory-signal-purity-test/6-tests.md)

## Problem 02 — The Underground Tunnel Factor Hunt

- [Question](02-underground-tunnel-factor-hunt/1-question.md)
- [Standalone Java solution](02-underground-tunnel-factor-hunt/Main.java)
- [Solution notes](02-underground-tunnel-factor-hunt/2-solution.md)
- [Detailed explanation](02-underground-tunnel-factor-hunt/3-explanation.md)
- [Dry run](02-underground-tunnel-factor-hunt/4-dry-run.md)
- [Related practice](02-underground-tunnel-factor-hunt/5-related-questions.md)
- [Tests and edge cases](02-underground-tunnel-factor-hunt/6-tests.md)

## Concepts covered

- Prime, composite, and neither (`<= 1`) classification
- Non-trivial factor pairs `(d, N / d)`
- Square-root optimization (`d <= N / d` to prevent `int` overflow)
- `O(√N)` time complexity and `O(1)` space complexity
- Edge-case testing (`<= 1`, `2`, perfect squares like `49`)

## Practice objective

Prove why searching divisors through `√N` is complete, then implement overflow-safe primality and factor-pair checks in Java.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
