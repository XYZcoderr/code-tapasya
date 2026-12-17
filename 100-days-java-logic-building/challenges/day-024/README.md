# Day 24 — LCM and Overflow Prevention

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Compute the Least Common Multiple (LCM) using `lcm(a, b) = (a / gcd(a, b)) * b`.
- Divide by `gcd(a, b)` before multiplying to prevent unnecessary intermediate overflow.
- Detect 64-bit `long` overflow before multiplication using `reducedA > Long.MAX_VALUE / b`.
- Explain why `O(log(min(a, b)))` time and `O(1)` space hold for LCM via Euclidean GCD.
- Test edge cases including coprime numbers, large `long` values, and overflow boundaries.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Orbital Window Coincidence](01-orbital-window-coincidence/1-question.md) | Beginner | LCM via GCD with divide-before-multiply | Published |
| 02 | [The Global Data Pulse Overflow Guard](02-global-data-pulse-overflow-guard/1-question.md) | Beginner | 64-bit `long` LCM with pre-multiplication overflow check | Published |

## Problem 01 — The Orbital Window Coincidence

- [Question](01-orbital-window-coincidence/1-question.md)
- [Standalone Java solution](01-orbital-window-coincidence/Main.java)
- [Solution notes](01-orbital-window-coincidence/2-solution.md)
- [Detailed explanation](01-orbital-window-coincidence/3-explanation.md)
- [Dry run](01-orbital-window-coincidence/4-dry-run.md)
- [Related practice](01-orbital-window-coincidence/5-related-questions.md)
- [Tests and edge cases](01-orbital-window-coincidence/6-tests.md)

## Problem 02 — The Global Data Pulse Overflow Guard

- [Question](02-global-data-pulse-overflow-guard/1-question.md)
- [Standalone Java solution](02-global-data-pulse-overflow-guard/Main.java)
- [Solution notes](02-global-data-pulse-overflow-guard/2-solution.md)
- [Detailed explanation](02-global-data-pulse-overflow-guard/3-explanation.md)
- [Dry run](02-global-data-pulse-overflow-guard/4-dry-run.md)
- [Related practice](02-global-data-pulse-overflow-guard/5-related-questions.md)
- [Tests and edge cases](02-global-data-pulse-overflow-guard/6-tests.md)

## Concepts covered

- Least Common Multiple (LCM) and its relation to GCD
- Divide-before-multiply ordering (`(a / gcd) * b`)
- 64-bit `long` overflow detection (`reducedA > Long.MAX_VALUE / b`)
- `O(log(min(a, b)))` time complexity and `O(1)` space complexity
- Boundary testing around `Integer.MAX_VALUE` and `Long.MAX_VALUE`

## Practice objective

Compute LCM safely by dividing out the GCD first, and guard against 64-bit integer overflow before performing multiplication.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
