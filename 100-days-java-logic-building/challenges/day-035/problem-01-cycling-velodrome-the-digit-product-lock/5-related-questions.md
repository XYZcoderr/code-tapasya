# Related Questions and Guided Extensions

## 1. Change the multiplier

**Question:** Find every two-digit number satisfying:

\[
N=K\times a\times b
\]

where `K` is a supplied positive integer.

**Learning objective:** Separate the search procedure from the particular constraint.

## 2. Use the sum of digits

**Question:** Find every two-digit number satisfying:

\[
N=K\times(a+b)
\]

**Learning objective:** Replace a product-based predicate with a sum-based predicate.

## 3. Require distinct digits

**Question:** Find qualifying numbers whose tens and units digits are different.

**Learning objective:** Add a second independent constraint.

## 4. Count instead of print

**Question:** Print only the number of candidates satisfying the equation.

**Learning objective:** Change the aggregation while keeping the candidate search unchanged.

## 5. Find the closest candidate

**Question:** Given a target value, find the qualifying number closest to that target. If two candidates are equally close, choose the smaller one.

**Learning objective:** Maintain the best candidate while enumerating.

## 6. Explain the search completeness

**Question:** Prove that checking every integer from 10 through 99 cannot miss a two-digit solution.

**Learning objective:** Develop correctness arguments for exhaustive search.

## Reflection prompts

1. What is the search space?
2. What is the validity predicate?
3. Why must the loop continue after printing `36`?
4. What does the `found` flag represent?
5. Which parts of the solution would remain unchanged if the equation changed?
