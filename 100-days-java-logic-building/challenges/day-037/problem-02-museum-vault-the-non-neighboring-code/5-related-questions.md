# Related Questions and Guided Extensions

## 1. Difference must be at least three

**Question:** Count permutations in which every adjacent pair differs by at least three.

**Learning objective:** Generalize the adjacency predicate.

## 2. No equal neighboring values

**Question:** Allow repeated input values and count arrangements in which equal values are never adjacent.

**Learning objective:** Handle duplicate values and local restrictions together.

## 3. First and last digits must differ by at least two

**Question:** Add a circular-sequence condition between the first and final positions.

**Learning objective:** Understand constraints that cannot be checked until the sequence is complete.

## 4. Count sequences with exactly one forbidden-looking transition

**Question:** Count permutations containing exactly one adjacent pair whose absolute difference is one.

**Learning objective:** Track a constraint counter during recursion.

## 5. Print the valid permutations

**Question:** Print every valid sequence instead of printing only the count.

**Learning objective:** Compare output generation with count aggregation.

## 6. Add a positional restriction

**Question:** Require the smallest digit to appear at an even index, using zero-based indexing.

**Learning objective:** Combine adjacency rules with position-based conditions.

## 7. Compare pruning with generate-and-filter

**Question:** First generate every permutation and validate it only at the leaf. Then compare this with the current approach, which rejects invalid partial sequences early.

**Learning objective:** Measure how early constraint checks reduce search work.

## Reflection prompts

1. Why is checking only the previous digit sufficient?
2. Why can a forbidden adjacent pair never be repaired by later choices?
3. What is the difference between pruning and rejecting a completed candidate?
4. Why does the count use `long` or `int` safely under `N <= 8`?
5. Which new constraints can be checked before the complete permutation exists?
