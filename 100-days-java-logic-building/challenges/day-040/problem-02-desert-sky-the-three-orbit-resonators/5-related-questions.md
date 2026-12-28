# Related Questions and Guided Extensions

## 1. Add a product constraint

**Question:** Require `x * y * z = R` in addition to the sum and square-sum constraints.

**Learning objective:** Understand how multiple equations can filter a reduced candidate space.

## 2. Find only the number of triples

**Question:** Print the number of valid triples instead of printing each triple.

**Learning objective:** Replace output generation with counting.

## 3. Find the lexicographically smallest triple

**Question:** Return only the first valid triple in lexicographic order.

**Learning objective:** Use search ordering and early termination.

## 4. Remove the strict ordering requirement

**Question:** Allow repeated values and explain how duplicate solutions should be represented.

**Learning objective:** Distinguish ordered triples, multisets, and combinations.

## 5. Derive a different variable

**Question:** Instead of deriving `z`, derive `x` or `y`. Compare the resulting loop bounds and search size.

**Learning objective:** Choose the most useful variable to eliminate.

## 6. Generalize to four variables

**Question:** Find `a < b < c < d` satisfying a fixed sum and a fixed sum of squares. Derive `d` and compare a four-loop baseline with a three-loop reduced search.

**Learning objective:** Apply variable elimination to larger search spaces.

## 7. Prove a stronger bound

**Question:** Use the fact that `x < y < z` to derive minimum and maximum possible sums before entering the inner loop.

**Learning objective:** Combine mathematical reduction with pruning.

## Reflection prompts

1. Which equation makes the third variable dependent?
2. Why must the derived variable still be checked against the domain?
3. Why does one fewer independent loop reduce cubic search to quadratic search?
4. How can we prove that no valid triple is missed?
5. Which variable would you derive if the constraints were different?
