# Related Questions and Follow-ups

These exercises build on conditional counting. They are arranged so that each new question changes one part of the rule.

## Level 1 — Change the predicate

### 1. Count odd integers in an inclusive range

**Task:** Given `L` and `R`, count values that are not divisible by two.

**Condition:** `number % 2 != 0`.

**Concept tested:** Negating a divisibility condition.

### 2. Count multiples of 7 in a range

**Task:** Count values divisible by seven.

**Condition:** `number % 7 == 0`.

**Concept tested:** Reusing a general loop with a different predicate.

### 3. Count values whose last digit is 5

**Task:** Count integers in a positive range whose final decimal digit is five.

**Hint:** Use `number % 10`.

**Concept tested:** Modulo as digit extraction and classification.

## Level 2 — Combine counting with additional state

### 4. Count qualifying values and calculate their sum

**Task:** For a given range and divisor, print both the number of qualifying values and their sum.

**Hint:** Maintain one counter and one sum accumulator. Update both only when the condition is true.

**Concept tested:** Multiple state variables with different meanings.

### 5. Count values divisible by K whose square is also within a limit

**Task:** Given a range, divisor `K`, and limit `T`, count values divisible by `K` whose square is at most `T`.

**Caution:** Use a sufficiently wide type for multiplication.

**Concept tested:** Compound predicates and overflow awareness.

## Level 3 — Improve the reasoning

### 6. Count multiples without inspecting every number

**Task:** Derive a formula for the number of multiples of `K` in `[L, R]`.

**Hint:** The number of multiples of `K` not exceeding `X` is:

$
\left\lfloor \frac{X}{K} \right\rfloor
$

Use the difference between the counts through `R` and through `L - 1`.

**Concept tested:** Replacing a linear scan with mathematical counting.

### 7. Answer many range-count queries

**Task:** Given an array and many queries asking how many elements in an index range satisfy a condition, preprocess prefix counts.

**Concept tested:** Prefix sums generalized to prefix frequencies.

## Interview-style follow-ups

1. Why is this called conditional counting?
2. Why does the counter start at zero?
3. How many loop iterations occur?
4. What is the difference between a counter and an accumulator?
5. How do you include both range endpoints?
6. What happens if `K` is larger than `R`?
7. How can the answer be calculated in constant time for this divisibility rule?
8. What is the time complexity of the direct loop?
9. How would you count values divisible by either of two numbers?
10. How would you count values divisible by both of two numbers?

## Answers to conceptual follow-ups

- It counts only items for which a condition evaluates to true.
- Initially, no values have qualified.
- Exactly `R - L + 1` iterations occur.
- A counter increases by one per qualifying item; an accumulator combines item values.
- Start at `L` and continue while the current value is at most `R`.
- The answer is zero because all values are smaller than the positive divisor.
- Use `R / K - (L - 1) / K` with integer division.
- The direct scan is $1$.
- Use a logical OR condition, taking care not to count a value twice; one `if` with `||` counts it once.
- Use a logical AND condition, as in Day 12's challenge problem.
