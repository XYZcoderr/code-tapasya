# Day 37 — Permutations & Backtracking

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Generate all `N!` permutations of `N` distinct digits in lexicographical order.
- Track used elements with a `boolean[] used` array and backtrack (`used[i] = false`) after each recursive call.
- Prune invalid partial permutations early when adjacent digits violate `|current - previous| != 1`.
- Distinguish printing all arrangements from counting valid arrangements.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Aurora Radio: The Six-Tone Sequence](problem-01-aurora-radio-the-six-tone-sequence/1-question.md) | Beginner | Lexicographical permutation generation | Published |
| 02 | [The Museum Vault: The Non-Neighboring Code](problem-02-museum-vault-the-non-neighboring-code/1-question.md) | Beginner | Constrained permutation counting with pruning | Published |

## Problem 01 — The Aurora Radio: The Six-Tone Sequence

- [Question](problem-01-aurora-radio-the-six-tone-sequence/1-question.md)
- [Standalone Java solution](problem-01-aurora-radio-the-six-tone-sequence/Main.java)
- [Solution notes](problem-01-aurora-radio-the-six-tone-sequence/2-solution.md)
- [Detailed explanation](problem-01-aurora-radio-the-six-tone-sequence/3-explanation.md)
- [Dry run](problem-01-aurora-radio-the-six-tone-sequence/4-dry-run.md)
- [Related practice](problem-01-aurora-radio-the-six-tone-sequence/5-related-questions.md)
- [Tests and edge cases](problem-01-aurora-radio-the-six-tone-sequence/6-tests.md)

## Problem 02 — The Museum Vault: The Non-Neighboring Code

- [Question](problem-02-museum-vault-the-non-neighboring-code/1-question.md)
- [Standalone Java solution](problem-02-museum-vault-the-non-neighboring-code/Main.java)
- [Solution notes](problem-02-museum-vault-the-non-neighboring-code/2-solution.md)
- [Detailed explanation](problem-02-museum-vault-the-non-neighboring-code/3-explanation.md)
- [Dry run](problem-02-museum-vault-the-non-neighboring-code/4-dry-run.md)
- [Related practice](problem-02-museum-vault-the-non-neighboring-code/5-related-questions.md)
- [Tests and edge cases](problem-02-museum-vault-the-non-neighboring-code/6-tests.md)

## Concepts covered

- Recursive backtracking (`choose -> explore -> unchoose`)
- `boolean[] used` state tracking
- Lexicographical ordering via `Arrays.sort`
- Early pruning on adjacent-element constraints
- `N!` permutation space

## Practice objective

Build permutations one position at a time using backtracking, and apply early pruning whenever a partial sequence violates a positional constraint.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
