# Related Questions and Guided Extensions

## 1. Replace product with sum

**Question:** Find all `L`-digit numbers satisfying:

\[
N=K\times sumOfDigits(N)
\]

**Learning objective:** Reuse the search structure with a different aggregation operation.

## 2. Require a non-zero digit product

**Question:** Find all candidates whose digit product is non-zero and satisfies the signature equation.

**Learning objective:** Understand how a derived property can be used as an explicit constraint.

## 3. Restrict the number of repeated digits

**Question:** Find candidates in which no digit appears more than twice.

**Learning objective:** Track digit frequencies while extracting digits.

## 4. Find the candidate with the largest digit product

**Question:** Among all `L`-digit numbers, find the number whose digit product is largest. If there is a tie, print the smallest number.

**Learning objective:** Maintain a best-so-far candidate and define tie-breaking rules.

## 5. Add a divisibility condition

**Question:** In addition to the product signature, require the candidate to be divisible by a supplied divisor `D`.

**Learning objective:** Combine multiple independent predicates.

## 6. Count instead of print

**Question:** Count how many candidates satisfy the equation.

**Learning objective:** Change the output aggregation without changing candidate validity.

## 7. Optimize with proven bounds

**Question:** Derive a mathematical condition that allows the search to skip candidates or an entire length.

**Learning objective:** Introduce safe pruning and distinguish it from guessing.

## Reflection prompts

1. Why is the product initialized to one?
2. Why does a zero digit make the candidate invalid?
3. Why is the candidate range sufficient to cover all possible answers?
4. What is the difference between a candidate-generation rule and a candidate-validity rule?
5. Which optimization would be safe, and how would you prove it?
