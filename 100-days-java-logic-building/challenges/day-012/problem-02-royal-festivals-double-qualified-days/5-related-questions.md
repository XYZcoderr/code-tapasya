# Related Questions and Follow-ups

These questions build from two-condition counting toward general boolean reasoning.

## Level 1 — Change the logical operator

### 1. Count numbers divisible by A or B

**Task:** Count values in `[L, R]` divisible by at least one of `A` or `B`.

**Condition:** `number % a == 0 || number % b == 0`.

**Important:** Use one `if` statement with OR so a value divisible by both is counted once.

**Concept tested:** Logical OR and avoiding duplicate counting.

### 2. Count numbers divisible by exactly one of A and B

**Task:** Count values for which one divisibility condition is true and the other is false.

**Hint:** The two truth combinations are true/false and false/true.

**Concept tested:** Exclusive OR reasoning.

### 3. Count numbers divisible by neither A nor B

**Task:** Count values that fail both divisibility checks.

**Hint:** Both individual checks must be false.

**Concept tested:** Negation and compound conditions.

## Level 2 — Add more conditions

### 4. Count numbers divisible by A, B, and C

**Task:** A value qualifies only if all three divisibility checks pass.

**Concept tested:** Chaining logical AND.

### 5. Count numbers divisible by A and inside a digit-based restriction

**Task:** Count values divisible by `A` whose last digit is also a specified digit.

**Hint:** The last digit of a positive integer is `number % 10`.

**Concept tested:** Combining arithmetic predicates.

### 6. Count values satisfying at least two of three conditions

**Task:** Given three divisibility conditions, count values that satisfy at least two.

**Concept tested:** Boolean combinations and careful truth-table design.

## Level 3 — Derive a mathematical shortcut

### 7. Count values divisible by both A and B without scanning the range

**Task:** Derive the least common multiple of `A` and `B`, then count its multiples in `[L, R]`.

**Hint:**

$
\operatorname{lcm}(A,B) = \frac{A}{\gcd(A,B)} \times B
$

The number of multiples of a positive integer `M` in `[L, R]` is:

$
\left\lfloor \frac{R}{M} \right\rfloor -
\left\lfloor \frac{L-1}{M} \right\rfloor
$

**Caution:** Consider overflow when calculating the least common multiple.

**Concept tested:** Greatest common divisor, least common multiple, and optimization.

### 8. Answer many eligibility queries over a fixed array

**Task:** Precompute whether each record satisfies a compound predicate and use prefix counts to answer range queries.

**Concept tested:** Preprocessing and constant-time range counting.

## Interview-style follow-ups

1. What is the difference between AND and OR?
2. What does “both conditions” mean in boolean logic?
3. Why is one increment enough for a value satisfying two rules?
4. How would you count values satisfying exactly one condition?
5. What happens if `A` and `B` are equal?
6. What happens if one divisor is a multiple of the other?
7. What is the direct algorithm's time complexity?
8. How can the count be calculated using least common multiple?
9. Why can least-common-multiple multiplication overflow?
10. How would you test all four truth-table combinations?

## Answers to conceptual follow-ups

- AND requires both conditions to be true; OR requires at least one.
- The combined predicate is `conditionA && conditionB`.
- A qualifying number is one item, regardless of how many checks it passes.
- Count when the first condition differs from the second.
- The same condition is checked twice; correctness is preserved.
- The stricter divisibility requirement determines the qualifying multiples.
- The direct scan is $1$.
- Count multiples of `lcm(A, B)` in the range using a difference of integer quotients.
- The product can exceed the numeric type even when the final count is small.
- Include false/false, false/true, true/false, and true/true examples.
