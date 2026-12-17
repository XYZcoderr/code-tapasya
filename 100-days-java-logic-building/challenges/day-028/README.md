# Day 28 — Modular Exponentiation & Binary Exponentiation

**100 Days of Java Logic Building Challenge**  
By Amit Kumar Ghosh Sir

## Today's learning objectives

- Compute `(A^B) mod M` without overflowing 64-bit integers by taking remainders at every step.
- Handle edge cases cleanly: `B = 0`, `A = 0`, `M = 1` (`1 % M`), and `0^0 = 1`.
- Scale from `O(B)` iterative modular multiplication to `O(log B)` binary exponentiation.
- Square the base modulo `M` and halve the exponent until `exponent == 0`.

## Problems

| # | Problem | Difficulty | Primary topic | Status |
|---|---|---|---|---|
| 01 | [The Quantum Vault Power Signature Decoder](01-the-quantum-vault-power-signature-decoder/1-question.md) | Beginner | Iterative modular exponentiation (`O(B)`) | Published |
| 02 | [The Deep Space Relay Binary Power Engine](02-the-deep-space-relay-binary-power-engine/1-question.md) | Beginner | Binary exponentiation (`O(log B)`) | Published |

## Problem 01 — The Quantum Vault Power Signature Decoder

- [Question](01-the-quantum-vault-power-signature-decoder/1-question.md)
- [Standalone Java solution](01-the-quantum-vault-power-signature-decoder/Main.java)
- [Solution notes](01-the-quantum-vault-power-signature-decoder/2-solution.md)
- [Detailed explanation](01-the-quantum-vault-power-signature-decoder/3-explanation.md)
- [Dry run](01-the-quantum-vault-power-signature-decoder/4-dry-run.md)
- [Related practice](01-the-quantum-vault-power-signature-decoder/5-related-questions.md)
- [Tests and edge cases](01-the-quantum-vault-power-signature-decoder/6-tests.md)

## Problem 02 — The Deep Space Relay Binary Power Engine

- [Question](02-the-deep-space-relay-binary-power-engine/1-question.md)
- [Standalone Java solution](02-the-deep-space-relay-binary-power-engine/Main.java)
- [Solution notes](02-the-deep-space-relay-binary-power-engine/2-solution.md)
- [Detailed explanation](02-the-deep-space-relay-binary-power-engine/3-explanation.md)
- [Dry run](02-the-deep-space-relay-binary-power-engine/4-dry-run.md)
- [Related practice](02-the-deep-space-relay-binary-power-engine/5-related-questions.md)
- [Tests and edge cases](02-the-deep-space-relay-binary-power-engine/6-tests.md)

## Concepts covered

- Modular multiplication `(a * b) % m`
- Identity element under modulus (`1 % m` for `m = 1`)
- Binary exponentiation (exponentiation by squaring)
- `O(log B)` time complexity and `O(1)` space complexity
- Edge-case testing (`B = 0`, `A = 0`, `M = 1`, `B = 10^18`)

## Practice objective

Compute `(A^B) mod M` safely in `O(log B)` time using binary exponentiation, without overflowing `long`.

## Completion checklist

- [ ] Read both problem statements.
- [ ] Attempt each problem before opening its solution.
- [ ] Trace each solution with the supplied dry runs.
- [ ] Compile and run the Java programs against the test cases.
- [ ] Try the optional related practice questions.

---

Learn. Think. Code. Verify. Repeat.
