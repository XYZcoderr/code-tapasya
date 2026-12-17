# Day 27 — Armstrong Numbers

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Count decimal digits of a non-negative integer, including the `0` edge case.
- Extract digits with `% 10` and `/ 10` without mutating the original value needed for comparison.
- Compute exact integer powers without floating-point `Math.pow` rounding issues.
- Scan an inclusive range `[left, right]` and format matching Armstrong numbers cleanly.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Museum of Self-Describing Numbers](01-the-museum-of-self-describing-numbers/1-question.md) | Beginner | Armstrong number check with integer powers | Published |
| 02 | [The Planetarium Armstrong Discovery Range](02-the-planetarium-armstrong-discovery-range/1-question.md) | Beginner | Range scan for Armstrong numbers | Published |

## Problem 01 — The Museum of Self-Describing Numbers

- [Question](01-the-museum-of-self-describing-numbers/1-question.md)
- [Standalone Java solution](01-the-museum-of-self-describing-numbers/Main.java)
- [Solution notes](01-the-museum-of-self-describing-numbers/2-solution.md)
- [Detailed explanation](01-the-museum-of-self-describing-numbers/3-explanation.md)
- [Dry run](01-the-museum-of-self-describing-numbers/4-dry-run.md)
- [Related practice](01-the-museum-of-self-describing-numbers/5-related-questions.md)
- [Tests and edge cases](01-the-museum-of-self-describing-numbers/6-tests.md)

## Problem 02 — The Planetarium Armstrong Discovery Range

- [Question](02-the-planetarium-armstrong-discovery-range/1-question.md)
- [Standalone Java solution](02-the-planetarium-armstrong-discovery-range/Main.java)
- [Solution notes](02-the-planetarium-armstrong-discovery-range/2-solution.md)
- [Detailed explanation](02-the-planetarium-armstrong-discovery-range/3-explanation.md)
- [Dry run](02-the-planetarium-armstrong-discovery-range/4-dry-run.md)
- [Related practice](02-the-planetarium-armstrong-discovery-range/5-related-questions.md)
- [Tests and edge cases](02-the-planetarium-armstrong-discovery-range/6-tests.md)

## Concepts covered

- Narcissistic / Armstrong numbers
- Digit counting and digit extraction (`% 10`, `/ 10`)
- Exact integer exponentiation (`long`)
- Helper-method decomposition (`countDigits`, `integerPower`, `isArmstrong`)
- Range filtering and `NONE` fallback

## Practice objective

Verify Armstrong numbers using exact integer arithmetic, then reuse the check cleanly across an inclusive range.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
