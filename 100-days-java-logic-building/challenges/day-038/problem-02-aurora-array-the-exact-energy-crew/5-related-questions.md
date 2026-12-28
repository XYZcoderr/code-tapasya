# Related Questions and Guided Extensions

## 1. Count selections whose sum is at most T

**Question:** Count combinations of exactly `K` values whose sum does not exceed `T`.

**Learning objective:** Change an exact-match condition into a bounded-sum condition.

## 2. Count selections whose sum lies in a range

**Question:** Count combinations whose total lies between `L` and `R`, inclusive.

**Learning objective:** Use lower and upper target boundaries.

## 3. Print the actual matching combinations

**Question:** Print every size-`K` combination whose sum equals `T`.

**Learning objective:** Change count aggregation into answer enumeration.

## 4. Allow negative values

**Question:** Modify the problem so values may be negative.

**Learning objective:** Identify which pruning rules depended on positivity and redesign the bounds.

## 5. Count subsets of any size

**Question:** Remove the exact `K` requirement and count all subsets whose sum equals `T`.

**Learning objective:** Move from fixed-size combinations to subset enumeration.

## 6. Compare branch and bound with brute force

**Question:** Implement a version that checks every size-`K` combination, then compare the number of visited recursive states with the pruned version.

**Learning objective:** Measure the practical effect of pruning.

## 7. Dynamic programming approach

**Question:** Count selections with a target sum using a dynamic programming table.

**Learning objective:** Recognize when overlapping subproblems can replace explicit enumeration.

## Reflection prompts

1. Why is the minimum possible completion a lower bound?
2. Why is the maximum possible completion an upper bound?
3. Why does positivity make the `break` statement safe?
4. Which optimizations would fail if negative values were allowed?
5. Why can pruning improve practical performance without changing worst-case complexity?
