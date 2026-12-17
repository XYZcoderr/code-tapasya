# Related Questions and Interview Follow-ups

## 1. What does A mod M mean?

The unique remainder r satisfying A = qM + r and 0 ≤ r < M.

## 2. Why reduce the base first?

A and A mod M are congruent; congruent values remain congruent under non-negative integer powers.

## 3. Why reduce after each multiplication?

Replacing a value by its remainder preserves its modular value and prevents huge intermediates.

## 4. Why initialize result to one?

One is the multiplicative identity and represents the empty product for exponent zero.

## 5. Why use long?

Two values below one billion can multiply to nearly 10^18, beyond int.

## 6. Must M be prime?

No. Modular multiplication works for every positive modulus.

## 7. What is the complexity?

O(B) time and O(1) auxiliary space.

## 8. How can this be improved?

Binary exponentiation squares the base and halves the exponent, taking O(log B).

