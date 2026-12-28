# Related Questions and Guided Extensions

## 1. Generate permutations in descending order

**Question:** Print all permutations in reverse lexicographic order.

**Learning objective:** Understand how choice ordering controls output ordering.

## 2. Generate permutations of a subset

**Question:** Given `N` distinct digits and a length `R`, generate every sequence of length `R` without reusing a digit.

**Learning objective:** Generalize full permutations to partial permutations.

## 3. Permutations with repeated values

**Question:** Allow duplicate input digits, but print each distinct resulting sequence exactly once.

**Learning objective:** Prevent duplicate branches when values repeat.

## 4. Count permutations

**Question:** Print only the number of permutations rather than the sequences.

**Learning objective:** Connect enumeration with factorial counting.

## 5. Generate only sequences ending in an even digit

**Question:** Print only permutations whose final digit is even.

**Learning objective:** Add a positional condition to permutation generation.

## 6. Generate only sequences with a fixed first digit

**Question:** Given a required first digit, generate all permutations that begin with it.

**Learning objective:** Restrict the first decision in the search tree.

## 7. Compare recursion with iterative generation

**Question:** Generate permutations using an iterative next-permutation technique.

**Learning objective:** Compare recursive backtracking with a different generation strategy.

## Reflection prompts

1. Why is a `used` array needed?
2. Why must the state be restored after a recursive call?
3. Why does the number of permutations equal `N!`?
4. Why does sorting the input produce lexicographic output?
5. What changes when duplicate input digits are allowed?
