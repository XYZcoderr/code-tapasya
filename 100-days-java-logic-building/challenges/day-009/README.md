# Day 09 — Decision Trees

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Convert an ordered policy into a clear decision tree.
- Preserve rule priority so higher-priority checks override lower-priority ones.
- Place branch-specific checks at the exact level where they apply.
- Compare strings safely in Java using `.equals(...)`.
- Guarantee that every valid input reaches exactly one outcome.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Moonbase Rover's Mission Decision Tree](problem-01-moonbase-rover/1-question.md) | Beginner | Priority-ordered nested decision tree | Published |
| 02 | [The Skyport's Autonomous Baggage Routing System](problem-02-skyport-baggage-routing/1-question.md) | Beginner | Multi-level routing and branch-scoped checks | Published |

## Problem 01 — The Moonbase Rover's Mission Decision Tree

- [Question](problem-01-moonbase-rover/1-question.md)
- [Standalone Java solution](problem-01-moonbase-rover/Main.java)
- [Solution notes](problem-01-moonbase-rover/2-solution.md)
- [Detailed explanation](problem-01-moonbase-rover/3-explanation.md)
- [Dry run](problem-01-moonbase-rover/4-dry-run.md)
- [Related practice](problem-01-moonbase-rover/5-related-questions.md)
- [Tests and edge cases](problem-01-moonbase-rover/6-tests.md)

## Problem 02 — The Skyport's Autonomous Baggage Routing System

- [Question](problem-02-skyport-baggage-routing/1-question.md)
- [Standalone Java solution](problem-02-skyport-baggage-routing/Main.java)
- [Solution notes](problem-02-skyport-baggage-routing/2-solution.md)
- [Detailed explanation](problem-02-skyport-baggage-routing/3-explanation.md)
- [Dry run](problem-02-skyport-baggage-routing/4-dry-run.md)
- [Related practice](problem-02-skyport-baggage-routing/5-related-questions.md)
- [Tests and edge cases](problem-02-skyport-baggage-routing/6-tests.md)

## Concepts covered

- Decision trees and rule priority
- Nested `if-else` blocks and branch scoping
- String comparison with `.equals(...)`
- Resolving priority conflicts cleanly
- Leaf-by-leaf branch coverage testing

## Practice objective

Model a multi-rule policy as a priority-ordered decision tree before writing code, then verify every leaf path and priority conflict.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
