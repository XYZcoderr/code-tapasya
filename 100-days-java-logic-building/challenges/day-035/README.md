# Day 35 — Digit-Equation Constrained Search

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Define a complete finite candidate range (`10..99` or `10^(L-1)..10^L - 1`).
- Extract digits using `/ 10` and `% 10` to compute their product.
- Express a mathematical relationship (`number == multiplier * digitProduct`) as an exact Java predicate.
- Generalize a fixed two-digit search to an arbitrary length `L` and multiplier `K`.
- Print every qualifying candidate in increasing order (or `-1` if none exists).

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Cycling Velodrome: The Digit-Product Lock](problem-01-cycling-velodrome-the-digit-product-lock/1-question.md) | Beginner | Two-digit constrained search (`N = 2 × digitProduct`) | Published |
| 02 | [The Volcanic Sensor Array: The Product Signature Hunt](problem-02-volcanic-sensor-array-the-product-signature-hunt/1-question.md) | Beginner | `L`-digit generalized digit-product search | Published |

## Problem 01 — The Cycling Velodrome: The Digit-Product Lock

- [Question](problem-01-cycling-velodrome-the-digit-product-lock/1-question.md)
- [Standalone Java solution](problem-01-cycling-velodrome-the-digit-product-lock/Main.java)
- [Solution notes](problem-01-cycling-velodrome-the-digit-product-lock/2-solution.md)
- [Detailed explanation](problem-01-cycling-velodrome-the-digit-product-lock/3-explanation.md)
- [Dry run](problem-01-cycling-velodrome-the-digit-product-lock/4-dry-run.md)
- [Related practice](problem-01-cycling-velodrome-the-digit-product-lock/5-related-questions.md)
- [Tests and edge cases](problem-01-cycling-velodrome-the-digit-product-lock/6-tests.md)

## Problem 02 — The Volcanic Sensor Array: The Product Signature Hunt

- [Question](problem-02-volcanic-sensor-array-the-product-signature-hunt/1-question.md)
- [Standalone Java solution](problem-02-volcanic-sensor-array-the-product-signature-hunt/Main.java)
- [Solution notes](problem-02-volcanic-sensor-array-the-product-signature-hunt/2-solution.md)
- [Detailed explanation](problem-02-volcanic-sensor-array-the-product-signature-hunt/3-explanation.md)
- [Dry run](problem-02-volcanic-sensor-array-the-product-signature-hunt/4-dry-run.md)
- [Related practice](problem-02-volcanic-sensor-array-the-product-signature-hunt/5-related-questions.md)
- [Tests and edge cases](problem-02-volcanic-sensor-array-the-product-signature-hunt/6-tests.md)

## Concepts covered

- Constrained search over fixed-length decimal ranges
- Digit extraction and digit-product computation
- Mathematical predicates in Java
- Zero-digit property (`digitProduct == 0`)
- `-1` fallback when no candidate matches

## Practice objective

Translate a digit-equation rule into an exact predicate and scan the complete `L`-digit candidate space without missing or duplicating solutions.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
