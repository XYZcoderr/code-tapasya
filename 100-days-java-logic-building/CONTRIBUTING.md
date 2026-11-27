# Contributing

Thank you for helping improve the 100 Days of Java Logic Building Challenge.

## Before adding a problem

1. Check whether the same problem or core idea already exists in the repository.
2. Assign a permanent problem ID: `JAVA100-DXXX-PXX`.
3. Identify one primary topic and any relevant subtopics.
4. State all assumptions, input/output formats, and constraints.
5. Ensure examples are consistent with the rules.
6. Compile and test the Java solution.
7. Complete the explanation, dry run, edge cases, and related-practice notes.
8. Update the relevant topic indexes and `PROGRESS.md`.

## Required files for a published problem

- `metadata.yaml`
- `question.md`
- `solution.md`
- `explanation.md`
- `dry-run.md`
- `related-questions.md`
- `Main.java`
- `tests.md`

## Naming conventions

- Day folders: `day-001`, `day-002`, ..., `day-100`
- Problem folders: `problem-01-short-kebab-case-title`
- Problem IDs: `JAVA100-D001-P01`
- Java entry point: `public class Main`

## Java conventions

- Use standard Java unless a problem explicitly requires otherwise.
- Use `Main` for standalone submissions.
- Read input according to the stated input format.
- Avoid unexplained cleverness.
- Analyze integer ranges and possible overflow.
- Do not assume sample cases are sufficient tests.

## Problem quality

Use [the problem quality checklist](docs/PROBLEM-QUALITY-CHECKLIST.md) before marking a problem published.

## Status discipline

Use these statuses consistently:

- `Not started`
- `In progress`
- `Published`
- `Reviewed`

A day is not complete merely because its folder exists. Publication status must reflect the actual contents.
