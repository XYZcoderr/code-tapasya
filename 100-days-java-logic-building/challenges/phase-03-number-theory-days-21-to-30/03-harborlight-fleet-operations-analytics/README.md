# Harborlight Fleet Operations — Daily Movement Analyzer

A one-pass Java reporting tool that turns daily counts into running and final metrics.

## Run

```bash
javac src/Main.java
java -cp src Main
```

Input:
```text
5 100
80 120 0 150 100
```

Expected output:
```text
=== HARBORLIGHT DAILY FLEET REPORT ===
DAY 1 | VEHICLES 80 | RUNNING TOTAL 80
DAY 2 | VEHICLES 120 | RUNNING TOTAL 200
DAY 3 | VEHICLES 0 | RUNNING TOTAL 200
DAY 4 | VEHICLES 150 | RUNNING TOTAL 350
DAY 5 | VEHICLES 100 | RUNNING TOTAL 450
TOTAL VEHICLES: 450
AVERAGE PER DAY (INTEGER): 90
DAYS ABOVE THRESHOLD: 2
ZERO-ACTIVITY DAYS: 1
MAXIMUM DAILY COUNT: 150
MINIMUM DAILY COUNT: 0
```

## What it teaches

- Fixed-count iteration.
- Running totals and accumulators.
- Conditional counters.
- Minimum and maximum tracking.
- One-pass processing without arrays.
- Loop invariants and correctness reasoning.

## Architecture

```mermaid
flowchart TD
    A[Daily readings] --> B[One-pass loop]
    B --> C[Running total]
    B --> D[Conditional counters]
    B --> E[Minimum and maximum]
    C --> F[Summary report]
    D --> F
    E --> F
```

## Detailed documentation

- [Problem statement](docs/PROBLEM_STATEMENT.md)
- [Business rules](docs/BUSINESS_RULES.md)
- [Algorithm walkthrough](docs/ALGORITHM_WALKTHROUGH.md)
- [Learning guide](docs/LEARNING_GUIDE.md)
- [Test cases](docs/TEST_CASES.md)

## Complexity

For D daily readings, time is O(D) and auxiliary space is O(1).
