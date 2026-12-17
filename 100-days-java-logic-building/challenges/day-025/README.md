# Day 25 — Prime Factorization

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Decompose an integer `N >= 2` into its prime factors using trial division.
- Divide out each discovered factor completely using an inner `while` loop.
- Handle the remaining value `> 1` after the `√N` loop finishes.
- Find the largest prime factor of `N` in `O(√N)` time and `O(1)` space.
- Test edge cases including prime inputs, prime powers, and `Integer.MAX_VALUE`.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Volcanic Sample Prime Signature](01-volcanic-sample-prime-signature/1-question.md) | Beginner | Prime factorization with multiplicity in `O(√N)` | Published |
| 02 | [The Deep-Sea Reactor's Largest Prime Core](02-deep-sea-reactor-largest-prime-core/1-question.md) | Beginner | Largest prime factor via trial division | Published |

## Problem 01 — The Volcanic Sample Prime Signature

- [Question](01-volcanic-sample-prime-signature/1-question.md)
- [Standalone Java solution](01-volcanic-sample-prime-signature/Main.java)
- [Solution notes](01-volcanic-sample-prime-signature/2-solution.md)
- [Detailed explanation](01-volcanic-sample-prime-signature/3-explanation.md)
- [Dry run](01-volcanic-sample-prime-signature/4-dry-run.md)
- [Related practice](01-volcanic-sample-prime-signature/5-related-questions.md)
- [Tests and edge cases](01-volcanic-sample-prime-signature/6-tests.md)

## Problem 02 — The Deep-Sea Reactor's Largest Prime Core

- [Question](02-deep-sea-reactor-largest-prime-core/1-question.md)
- [Standalone Java solution](02-deep-sea-reactor-largest-prime-core/Main.java)
- [Solution notes](02-deep-sea-reactor-largest-prime-core/2-solution.md)
- [Detailed explanation](02-deep-sea-reactor-largest-prime-core/3-explanation.md)
- [Dry run](02-deep-sea-reactor-largest-prime-core/4-dry-run.md)
- [Related practice](02-deep-sea-reactor-largest-prime-core/5-related-questions.md)
- [Tests and edge cases](02-deep-sea-reactor-largest-prime-core/6-tests.md)

## Concepts covered

- Fundamental Theorem of Arithmetic (unique prime factorization)
- Trial division up to `√N`
- Repeated division (`while (remaining % candidate == 0)`)
- Trailing prime factor check (`if (remaining > 1)`)
- `O(√N)` time complexity and `O(1)` space complexity

## Practice objective

Implement `O(√N)` trial division cleanly in Java, ensuring repeated prime factors and any trailing prime factor `> 1` are handled accurately.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
