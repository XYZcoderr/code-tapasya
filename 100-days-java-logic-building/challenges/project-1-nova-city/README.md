# NovaCity Smart Operations Control Center
## Phase 1 Capstone — 100 Days of Java: Logic Building Challenge

**Learn Java. Build Logic. Solve Problems.**

NovaCity combines all ten Phase 1 Logic Foundations topics in one console-based Java project. It simulates Emergency Response, Smart Traffic Management, Electricity Billing, and Facility Access Control.

## Learning outcomes
- Conditions, multiple conditions, comparisons, Boolean reasoning
- Divisibility with `%`
- Boundary conditions and classification
- Piecewise logic
- Decision trees, precedence, and combined reasoning

## Project files
- `01-problem-statement.md` — story, goal, scope
- `02-requirements.md` — functional and non-functional requirements
- `03-business-rules.md` — exact rules and precedence
- `04-input-output-contract.md` — input and output formats
- `05-logic-design-and-diagrams.md` — Mermaid flowcharts and concept map
- `06-worked-examples-and-dry-runs.md` — step-by-step reasoning
- `07-test-cases.md` — boundary, invalid, and precedence tests
- `08-implementation-guide.md` — implementation strategy
- `09-challenge-extensions.md` — optional Phase 1-only extensions
- `10-learning-review.md` — mistakes, transfer, and reflection
- `Main.java` — fully commented reference implementation
- `verification-report.md` — build and test results

## Run
Requires Java 8 or later.

```bash
javac Main.java
java Main
```

The program runs exactly one selected module and then terminates. A repeating menu is intentionally excluded because it requires loops, which are taught in a later phase.

## Recommended learning sequence
1. Read the problem statement and requirements.
2. Study the business rules and input/output contract.
3. Draw the decision trees before looking at the supplied diagrams.
4. Dry-run the worked examples.
5. Attempt the test cases.
6. Implement independently.
7. Compare with `Main.java`, then study the comments.
8. Attempt the extensions.

**Understand → Model → Reason → Code → Verify → Generalize**

## Phase 1 restriction
The implementation uses variables, integer input with `Scanner`, arithmetic, comparisons, logical operators, and `if / else if / else`. It does not use loops, arrays, collections, switch statements, ternary operators, recursion, exception handling, or additional user-defined methods.

This is an educational simulation, not a production city-control system. It does not connect to real emergency services, traffic signals, utility meters, identity systems, or municipal infrastructure.
