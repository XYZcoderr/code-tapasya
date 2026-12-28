# Day 36 — Pythagorean Triple Enumeration

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Enumerate all integer right-triangle triples `(a, b, c)` with `a <= b < c <= H`.
- Use canonical ordering (`a <= b`) to avoid duplicate permutations of the same triangle.
- Use `long` squaring (`(long) a * a`) to prevent integer overflow.
- Combine the Pythagorean condition `a² + b² = c²` with an exact perimeter constraint `a + b + c == P`.
- Print every matching triple (primitive and non-primitive) or `-1` when none exists.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Canyon Cartographers: The Right-Angle Expedition](problem-01-canyon-cartographers-the-right-angle-expedition/1-question.md) | Beginner | Pythagorean triples with hypotenuse `<= H` | Published |
| 02 | [The Glasshouse Architects: The Solar Frame Audit](problem-02-glasshouse-architects-the-solar-frame-audit/1-question.md) | Beginner | Pythagorean triples with exact perimeter `P` | Published |

## Problem 01 — The Canyon Cartographers: The Right-Angle Expedition

- [Question](problem-01-canyon-cartographers-the-right-angle-expedition/1-question.md)
- [Standalone Java solution](problem-01-canyon-cartographers-the-right-angle-expedition/Main.java)
- [Solution notes](problem-01-canyon-cartographers-the-right-angle-expedition/2-solution.md)
- [Detailed explanation](problem-01-canyon-cartographers-the-right-angle-expedition/3-explanation.md)
- [Dry run](problem-01-canyon-cartographers-the-right-angle-expedition/4-dry-run.md)
- [Related practice](problem-01-canyon-cartographers-the-right-angle-expedition/5-related-questions.md)
- [Tests and edge cases](problem-01-canyon-cartographers-the-right-angle-expedition/6-tests.md)

## Problem 02 — The Glasshouse Architects: The Solar Frame Audit

- [Question](problem-02-glasshouse-architects-the-solar-frame-audit/1-question.md)
- [Standalone Java solution](problem-02-glasshouse-architects-the-solar-frame-audit/Main.java)
- [Solution notes](problem-02-glasshouse-architects-the-solar-frame-audit/2-solution.md)
- [Detailed explanation](problem-02-glasshouse-architects-the-solar-frame-audit/3-explanation.md)
- [Dry run](problem-02-glasshouse-architects-the-solar-frame-audit/4-dry-run.md)
- [Related practice](problem-02-glasshouse-architects-the-solar-frame-audit/5-related-questions.md)
- [Tests and edge cases](problem-02-glasshouse-architects-the-solar-frame-audit/6-tests.md)

## Concepts covered

- Pythagorean triples (`a² + b² = c²`)
- Canonical side ordering (`a <= b < c`)
- Primitive vs. non-primitive triples
- Overflow-safe `long` squaring
- Multi-constraint filtering (`a² + b² == c²` and `a + b + c == P`)

## Practice objective

Enumerate all valid Pythagorean triples up to a hypotenuse bound `H`, avoiding duplicate permutations and integer overflow.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
