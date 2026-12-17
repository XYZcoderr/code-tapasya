# DeepSpace Numeric Forensics — Signal Integrity Toolkit

A Java program that analyzes an integer through arithmetic digit extraction.

## Run

```bash
javac src/Main.java
java -cp src Main
```

Example input:
```text
5832
```

Expected output:
```text
=== DEEPSPACE NUMERIC FORENSICS ===
INPUT: 5832
DIGITS: 4
DIGIT SUM: 18
REVERSED MAGNITUDE: 2385
PALINDROME: NO
REPEATED DIGIT SUM: 9
```

## What it teaches

- Extracting digits with remainder.
- Removing digits with integer division.
- Counting and summing digits.
- Reversing a number arithmetically.
- Palindrome detection.
- Repeated transformations with a clear stopping condition.
- Safe handling of the minimum signed 32-bit integer.

## Architecture

```mermaid
flowchart TD
    A[Input] --> B[Range validation]
    B --> C[Magnitude]
    C --> D[Digit count]
    C --> E[Digit sum]
    C --> F[Reverse]
    F --> G[Palindrome]
    E --> H[Repeated digit sum]
    D --> I[Report]
    G --> I
    H --> I
```

## Detailed documentation

- [Problem statement](docs/PROBLEM_STATEMENT.md)
- [Business rules](docs/BUSINESS_RULES.md)
- [Algorithm walkthrough](docs/ALGORITHM_WALKTHROUGH.md)
- [Learning guide](docs/LEARNING_GUIDE.md)
- [Test cases](docs/TEST_CASES.md)

## Complexity

For D digits, each pass is O(D), and auxiliary space is O(1).
