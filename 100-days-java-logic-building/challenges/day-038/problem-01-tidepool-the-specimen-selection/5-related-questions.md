# Related Questions and Guided Extensions

## 1. Select exactly K values with a target sum

**Question:** Generate every combination of exactly `K` values whose sum equals a given target.

**Learning objective:** Add a numerical constraint to combination generation.

## 2. Count combinations instead of printing them

**Question:** Given `N` and `K`, print only the number of combinations.

**Learning objective:** Connect enumeration with the binomial coefficient.

## 3. Generate combinations in descending order

**Question:** Print combinations in reverse lexicographic order.

**Learning objective:** Understand how traversal order controls output order.

## 4. Select at most K elements

**Question:** Generate all subsets whose size is at most `K`.

**Learning objective:** Generalize fixed-size combinations to bounded subsets.

## 5. Allow repeated values in the input

**Question:** Given a list that may contain duplicate values, print each distinct value-combination once.

**Learning objective:** Sort, skip duplicate choices at the same recursion depth, and distinguish equal values from distinct input positions.

## 6. Select elements with a minimum gap

**Question:** Select `K` indices such that the difference between every two consecutive selected indices is at least `D`.

**Learning objective:** Add positional spacing constraints.

## 7. Include-or-exclude formulation

**Question:** For every input value, decide whether to include it in the selection or exclude it.

**Learning objective:** Compare increasing-index recursion with binary decision recursion.

## Reflection prompts

1. Why do combinations use increasing indices?
2. Why does a combination not need every possible ordering?
3. Why is the number of combinations divided by `K!` when derived from permutations?
4. What is the meaning of the empty combination?
5. When is enumeration preferable to calculating only the count?
