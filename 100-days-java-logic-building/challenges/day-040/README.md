# Day 40 — Variable Derivation & Search-Space Reduction

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Eliminate an entire nested loop by deriving one variable from a sum equation (`d = targetSum - a - b - c`, `z = p - x - y`).
- Validate that the derived variable lies within its legal domain (`0 <= d <= 9`, `y < z <= n`).
- Combine derived-variable bounds with secondary constraints (`(10 * c + d) % 4 == 0`, `x² + y² + z² == q`).
- Compare naive exhaustive search against reduced search in terms of candidate checks.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Greenhouse: The Four-Digit Calibration Code](problem-01-greenhouse-the-four-digit-calibration-code/1-question.md) | Beginner | Derived 4th digit with distinctness and mod-4 check | Published |
| 02 | [The Desert Sky: The Three Orbit Resonators](problem-02-desert-sky-the-three-orbit-resonators/1-question.md) | Beginner | Derived 3rd variable in `O(n²)` instead of `O(n³)` | Published |

## Problem 01 — The Greenhouse: The Four-Digit Calibration Code

- [Question](problem-01-greenhouse-the-four-digit-calibration-code/1-question.md)
- [Standalone Java solution](problem-01-greenhouse-the-four-digit-calibration-code/Main.java)
- [Solution notes](problem-01-greenhouse-the-four-digit-calibration-code/2-solution.md)
- [Detailed explanation](problem-01-greenhouse-the-four-digit-calibration-code/3-explanation.md)
- [Dry run](problem-01-greenhouse-the-four-digit-calibration-code/4-dry-run.md)
- [Related practice](problem-01-greenhouse-the-four-digit-calibration-code/5-related-questions.md)
- [Tests and edge cases](problem-01-greenhouse-the-four-digit-calibration-code/6-tests.md)

## Problem 02 — The Desert Sky: The Three Orbit Resonators

- [Question](problem-02-desert-sky-the-three-orbit-resonators/1-question.md)
- [Standalone Java solution](problem-02-desert-sky-the-three-orbit-resonators/Main.java)
- [Solution notes](problem-02-desert-sky-the-three-orbit-resonators/2-solution.md)
- [Detailed explanation](problem-02-desert-sky-the-three-orbit-resonators/3-explanation.md)
- [Dry run](problem-02-desert-sky-the-three-orbit-resonators/4-dry-run.md)
- [Related practice](problem-02-desert-sky-the-three-orbit-resonators/5-related-questions.md)
- [Tests and edge cases](problem-02-desert-sky-the-three-orbit-resonators/6-tests.md)

## Concepts covered

- Algebraic variable derivation (`d = S - a - b - c`, `z = P - x - y`)
- Domain-bound validation for derived variables
- Reducing `O(n³)` triple search to `O(n²)`
- Divisibility-by-4 last-two-digits rule
- `No solution` fallback handling

## Practice objective

Use algebraic constraints to derive one variable directly instead of looping over it, cutting asymptotic work while preserving exactness.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
