# Phase 4 — Enumeration: Learn to Explore Possibilities Systematically

**100 Days of Java — Logic Building Challenge**  
**Learn Java. Build Logic. Solve Problems.**

This repository contains four complete, runnable Java projects built from the Phase 4 learning goals (Days 31–40). They are designed as GitHub-ready learning material: each project includes a product-style problem statement, business rules, requirements, architecture and flow diagrams, algorithm explanations, examples, dry runs, test scenarios, complexity analysis, implementation notes, and commented Java source code.

## What Phase 4 teaches

Enumeration means systematically generating candidate solutions and checking whether each candidate satisfies a set of rules. It is a foundational problem-solving technique—not merely “trying everything”.

By the end of this phase, learners should be able to:

1. Define a candidate space precisely.
2. Generate candidates without missing valid possibilities.
3. Reject invalid candidates using explicit constraints.
4. Avoid duplicate representations when the problem requires unique answers.
5. Understand the cost of nested loops and permutations.
6. Use mathematical bounds and pruning to avoid exploring impossible branches.
7. Compare a simple exhaustive solution with a mathematically reduced solution.
8. Explain correctness, complexity, and trade-offs.

## Project map

| Project | Real-world setting | Main ideas | Days |
|---|---|---|---|
| [1. RangeGuard — Compliance Window Analyzer](project-1-rangeguard/README.md) | Monitoring numeric readings over a permitted range | Range enumeration, predicates, early elimination | 31, 40 |
| [2. Pair & Trio Dispatch Planner](project-2-pair-trio-dispatch/README.md) | Matching shipment units to target capacities | Nested enumeration, pair/triple search, duplicate control, bounds | 32, 33 |
| [3. SignalForge — Numeric Code Laboratory](project-3-signalforge/README.md) | Generating and validating device codes | Digit enumeration, constrained search, permutations, positional rules | 34, 35, 37 |
| [4. ExpeditionKit — Resource Combination Optimizer](project-4-expedition-kit/README.md) | Selecting equipment under a target weight | Combinations, Pythagorean search, recursion, pruning, exhaustive-vs-optimized search | 36, 38, 39, 40 |

## Prerequisites

- Java basics: variables, primitive types, operators, conditions.
- Loops: `for`, nested loops, `while`.
- Methods and arrays.
- Integer arithmetic and remainders.
- Basic understanding of time complexity: count how many candidate checks an algorithm performs.

No database, web framework, external library, or build tool is required. Each project runs with the Java Development Kit.

## Run a project

Open a terminal in a project directory:

```bash
javac Main.java
java Main
```

The projects use console input and output. Each `Main.java` is standalone and uses only standard Java.

## Recommended learning order

1. Read the problem statement before opening the source code.
2. Convert every business rule into a precise Boolean condition.
3. Draw the candidate-generation flow from the Mermaid diagrams.
4. Work through the dry run manually.
5. Predict the output before running the program.
6. Run the examples and test cases.
7. Read the implementation comments and connect each code block to a rule.
8. Explain why the algorithm is complete: why can it not miss a valid answer?
9. Explain why the algorithm is safe: why can it not include an invalid answer?
10. Compare the time and space complexity.

## Repository structure

```text
phase-4-enumeration/
├── README.md
├── LEARNING_PATH.md
├── PHASE_4_CONCEPT_MAP.md
├── VALIDATION_REPORT.md
├── project-1-rangeguard/
├── project-2-pair-trio-dispatch/
├── project-3-signalforge/
└── project-4-expedition-kit/
```

Each project contains:
- `README.md` — project overview and run instructions
- `PROBLEM_STATEMENT.md` — story, problem, input, output, examples
- `BUSINESS_RULES.md` — explicit and testable rules
- `REQUIREMENTS.md` — functional and non-functional scope
- `ARCHITECTURE.md` — components and Mermaid flow diagrams
- `ALGORITHM_WALKTHROUGH.md` — candidate space, predicates, dry runs, correctness
- `COMPLEXITY_AND_TRADEOFFS.md` — time, space, and design choices
- `TEST_CASES.md` — normal, boundary, duplicate, and invalid cases
- `Main.java` — complete, commented implementation

## Important learning principle

Do not optimize before you understand the search space. First establish a correct candidate generator and validator. Then measure how many candidates are explored. Only then introduce bounds, pruning, or mathematical reduction. An optimization is useful only when it preserves the set of valid answers.
