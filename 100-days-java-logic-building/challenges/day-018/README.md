# Day 18 — Digit Processing

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Understand why integer division by `10` removes the final decimal digit.
- Use a `while` loop when the number of repetitions is not known in advance.
- Handle `0` as a one-digit edge case.
- Count digits in negative integers without counting the minus sign.
- Understand why negating `Integer.MIN_VALUE` (`-2,147,483,648`) is unsafe and avoid it by dividing signed values directly.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Museum's Number Scanner](problem-01-museums-number-scanner/1-question.md) | Beginner | Counting decimal digits with `while` loops | Published |
| 02 | [The Deep-Space Telemetry Decoder](problem-02-deep-space-telemetry-decoder/1-question.md) | Beginner | Arithmetic-only digit counting (no string conversion) | Published |

## Problem 01 — The Museum's Number Scanner

- [Question](problem-01-museums-number-scanner/1-question.md)
- [Standalone Java solution](problem-01-museums-number-scanner/Main.java)
- [Solution notes](problem-01-museums-number-scanner/2-solution.md)
- [Detailed explanation](problem-01-museums-number-scanner/3-explanation.md)
- [Dry run](problem-01-museums-number-scanner/4-dry-run.md)
- [Related practice](problem-01-museums-number-scanner/5-related-questions.md)
- [Tests and edge cases](problem-01-museums-number-scanner/6-tests.md)

## Problem 02 — The Deep-Space Telemetry Decoder

- [Question](problem-02-deep-space-telemetry-decoder/1-question.md)
- [Standalone Java solution](problem-02-deep-space-telemetry-decoder/Main.java)
- [Solution notes](problem-02-deep-space-telemetry-decoder/2-solution.md)
- [Detailed explanation](problem-02-deep-space-telemetry-decoder/3-explanation.md)
- [Dry run](problem-02-deep-space-telemetry-decoder/4-dry-run.md)
- [Related practice](problem-02-deep-space-telemetry-decoder/5-related-questions.md)
- [Tests and edge cases](problem-02-deep-space-telemetry-decoder/6-tests.md)

## Concepts covered

- `while` loop termination (`number != 0`)
- Base-10 digit removal via `number = number / 10`
- Zero edge case (`0` has `1` digit)
- Safe signed-integer division across the full `int` range (`-2,147,483,648` to `2,147,483,647`)
- Arithmetic-only processing without `String` conversion

## Practice objective

Build fluency with `while` loops and base-10 arithmetic so you can process digits safely across positive, zero, and extreme negative inputs.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
