# Day 34 — Digit Enumeration & Divisibility Filtering

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Generate all `L`-digit numbers formed exclusively from a permitted set of digits.
- Handle the `L = 1` vs. `L > 1` leading-zero rule (`0` is valid only when `L == 1`).
- Inspect each candidate's digits using `% 10` and `/ 10` inside a `do-while` loop.
- Combine digit-level membership checks with whole-number divisibility (`candidate % divisor == 0`).
- Preserve increasing numeric order regardless of the order in which permitted digits are supplied.For Day 32 create the same type of readme for day 32 as like day 1 rand all readme and audit the day 32 questions also and update the topics folder if it has to be updated , make sure you do all the stuffs in a professional way if any gap is there fill that gap and should not look like ai has written it, and make sure that the question quality is good and answers quality is good and well written all the files
For Day 32 create the same type of readme for day 32 as like day 1 rand all readme and audit the day 32 questions also and update the topics folder if it has to be updated , make sure you do all the stuffs in a professional way if any gap is there fill that gap and should not look like ai has written it, and make sure that the question quality is good and answers quality is good and well written all the files

Do the proper audit for these and if gaps fill it :
1-question.md
2-solution.md
3-explanation.md
4-dry-run.md
5-related-questions.md
6-tests.md
Main.java

and update where ever necessary like topics and all the stuffs

make sure the question is good enough so get ranked in google and to real well do all te audit keeping all these things in mind

Do not reveal these , it should be clicked then it should open:

Important Notes
What This Problem Is Testing

And make sure the Starter Code also should be there 

at last create the commit message also
Do the proper audit for these and if gaps fill it :
1-question.md
2-solution.md
3-explanation.md
4-dry-run.md
5-related-questions.md
6-tests.md
Main.java

and update where ever necessary like topics and all the stuffs

make sure the question is good enough so get ranked in google and to real well do all te audit keeping all these things in mind

Do not reveal these , it should be clicked then it should open:

Important Notes
What This Problem Is Testing

And make sure the Starter Code also should be there 

at last create the commit message also

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Metro Code Foundry: The Midnight Number Run](problem-01-metro-code-foundry-the-midnight-number-run/1-question.md) | Beginner | `L`-digit enumeration from a permitted digit set | Published |
| 02 | [The Deep-Sea Beacon: The Divisibility Audit](problem-02-deep-sea-beacon-the-divisibility-audit/1-question.md) | Beginner | Digit-set enumeration with divisibility counting | Published |

## Problem 01 — The Metro Code Foundry: The Midnight Number Run

- [Question](problem-01-metro-code-foundry-the-midnight-number-run/1-question.md)
- [Standalone Java solution](problem-01-metro-code-foundry-the-midnight-number-run/Main.java)
- [Solution notes](problem-01-metro-code-foundry-the-midnight-number-run/2-solution.md)
- [Detailed explanation](problem-01-metro-code-foundry-the-midnight-number-run/3-explanation.md)
- [Dry run](problem-01-metro-code-foundry-the-midnight-number-run/4-dry-run.md)
- [Related practice](problem-01-metro-code-foundry-the-midnight-number-run/5-related-questions.md)
- [Tests and edge cases](problem-01-metro-code-foundry-the-midnight-number-run/6-tests.md)

## Problem 02 — The Deep-Sea Beacon: The Divisibility Audit

- [Question](problem-02-deep-sea-beacon-the-divisibility-audit/1-question.md)
- [Standalone Java solution](problem-02-deep-sea-beacon-the-divisibility-audit/Main.java)
- [Solution notes](problem-02-deep-sea-beacon-the-divisibility-audit/2-solution.md)
- [Detailed explanation](problem-02-deep-sea-beacon-the-divisibility-audit/3-explanation.md)
- [Dry run](problem-02-deep-sea-beacon-the-divisibility-audit/4-dry-run.md)
- [Related practice](problem-02-deep-sea-beacon-the-divisibility-audit/5-related-questions.md)
- [Tests and edge cases](problem-02-deep-sea-beacon-the-divisibility-audit/6-tests.md)

## Concepts covered

- Digit-set lookup using `boolean[10]`
- `L`-digit range bounds (`0..9` for `L = 1`, `10^(L-1)..10^L - 1` for `L > 1`)
- `do-while` digit extraction so `0` is checked
- Combining digit membership with divisibility (`% divisor == 0`)
- `-1` / `0` fallback when no candidate qualifies

## Practice objective

Enumerate `L`-digit candidates cleanly, validate every digit against a permitted set, and combine digit constraints with divisibility checks.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
