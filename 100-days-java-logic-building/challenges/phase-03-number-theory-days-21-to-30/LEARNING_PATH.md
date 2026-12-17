# Phase 2 Learning Path — From Repetition to Reliable Loops

## What learners should already know

- Variables and primitive types
- Input and output with `Scanner`
- Arithmetic operators and remainder
- Conditions and Boolean expressions
- Basic method calls and return values
- Reading a loop trace

## Project 1 — Harborlight Fleet Operations

**Why first:** It makes the loop's changing state visible.

Learn:
1. A `for` loop visits a known number of readings.
2. An accumulator stores a running total.
3. Counters track how many readings satisfy a rule.
4. Minimum and maximum are updated as each reading arrives.
5. The loop invariant describes what the state means after every iteration.

Key question: after processing the first `i` readings, what exactly does `total` represent?

## Project 2 — DeepSpace Numeric Forensics

**Why second:** It turns a number into a sequence of digits without strings or arrays.

Learn:
1. `number % 10` extracts the last digit.
2. `number / 10` removes the last digit for positive integers.
3. Repeated extraction builds count and sum.
4. Reversal uses `reversed = reversed * 10 + digit`.
5. Nested loops repeat digit summation until one digit remains.
6. Palindrome detection compares the original magnitude with its reverse.

Key question: what part of the original number remains after each division by ten?

## Project 3 — NovaCity GridCraft

**Why third:** It introduces two-dimensional repetition.

Learn:
1. The outer loop chooses a row.
2. The inner loop visits columns inside that row.
3. A cell's output is derived from row and column.
4. Boundary conditions distinguish frame cells from interior cells.
5. Symmetric patterns are built by relating row numbers to spaces and printed symbols.
6. An inverted half must avoid printing the middle row twice.

Key question: for a given row and column, can you write a rule that decides exactly what appears?

## Phase 2 concept progression

```mermaid
flowchart TD
    A[Single loop] --> B[Counting and accumulation]
    B --> C[Loop invariant]
    C --> D[Digit extraction]
    D --> E[Repeated transformation]
    E --> F[Nested loops]
    F --> G[Row-column relationships]
    G --> H[Boundary and alternating rules]
    H --> I[Symmetry and pattern synthesis]
```

## What is intentionally not introduced?

Arrays, lists, maps, recursion, sorting, object-oriented architecture, file handling, and external services are intentionally excluded. The goal is to master repetition with simple state before adding more powerful abstractions.
