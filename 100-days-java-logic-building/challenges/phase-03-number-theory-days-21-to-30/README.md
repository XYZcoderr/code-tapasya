# Phase 3 Capstone — Loops and Pattern Intelligence (Days 21–30)

**Three implemented Java projects | GitHub-ready learning repository**

Phase 3 teaches learners to understand repetition rather than memorize loop syntax. These projects connect iteration, nested loops, row-column relationships, pattern construction, digit processing, repeated transformations, counting, aggregation, and loop invariants to small but coherent systems.

## Projects

| Project | Real-world setting | Main concepts |
|---|---|---|
| NovaCity GridCraft — Urban Operations Console | City block and visual layout generation | Nested loops, row-column rules, boundaries, alternating patterns, numerical patterns, symmetry |
| DeepSpace Numeric Forensics — Signal Integrity Toolkit | Numeric signal inspection | Digit extraction, count, sum, reverse, palindrome, repeated transformations |
| Harborlight Fleet Operations — Daily Movement Analyzer | Fleet activity reporting | Counting loops, accumulation, running totals, conditional counting, minimum/maximum, loop invariants |

## Repository map

```text
phase-03-number-theory-days-21-to-30/
├── README.md
├── LEARNING_PATH.md
├── PHASE_2_CONCEPT_MAP.md
├── TEST_REPORT.md
├── 01-novacity-gridcraft-operations-console/
├── 02-deepspace-numeric-forensics-toolkit/
└── 03-harborlight-fleet-operations-analytics/
```

Each project contains:
- `README.md` — project overview, requirements, business rules, architecture, diagrams, execution, examples, learning notes.
- `docs/PROBLEM_STATEMENT.md` — story, problem, actors, scope, functional and non-functional requirements.
- `docs/BUSINESS_RULES.md` — explicit rules and edge cases.
- `docs/ALGORITHM_WALKTHROUGH.md` — first-principles algorithm and dry runs.
- `docs/TEST_CASES.md` — input/output scenarios and coverage.
- `docs/LEARNING_GUIDE.md` — concepts, prerequisites, misconceptions, extensions.
- `src/Main.java` — commented implementation.
- `docs/diagrams/*.mmd` — Mermaid flowchart and concept diagrams.

## How to run

Install Java Development Kit 8 or newer. Open a terminal in a project folder and run:

```bash
javac src/Main.java
java -cp src Main
```

Each project is standalone. No external libraries are required.

## Learning order

1. **Harborlight Fleet Operations** — begin with single-loop traversal, counters, accumulators, and loop invariants.
2. **DeepSpace Numeric Forensics** — learn how repeated remainder and division extract digits, and how nested repetition reduces a value.
3. **NovaCity GridCraft** — move to nested loops, row-column relationships, boundaries, alternating cells, and symmetry.

## Phase 3 learning contract

The projects intentionally avoid arrays, collections, recursion, object-oriented design patterns, and advanced data structures. Those topics belong to later learning phases. The focus is to make loop state, repetition, and the relationship between iteration variables explicit.

## Validation

The accompanying `TEST_REPORT.md` records the compilation and executable test checks run for all three projects. All examples are deterministic and can be reproduced using the commands in each project README.
