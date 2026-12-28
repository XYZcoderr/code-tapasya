# Related Questions and Guided Extensions

## 1. Unique value triples

**Question:** Print each distinct value triple once, rather than every original index triple.

**Learning objective:** Add duplicate suppression to the sorted three-sum pattern.

## 2. Count valid triples

**Question:** Count the number of valid index triples without storing all of them.

**Learning objective:** Understand how output requirements affect memory and runtime.

## 3. Find only one valid triple

**Question:** Stop as soon as any valid triple is found.

**Learning objective:** Explore early termination and how it changes the required proof.

## 4. Find the closest triple sum

**Question:** Find the triple whose sum has the smallest absolute difference from the target.

**Learning objective:** Maintain a best candidate while using sorted pointer movement.

## 5. Four-sum

**Question:** Find every four-element combination that sums to a target.

**Learning objective:** Fix two values and use two pointers for the remaining pair.

## 6. Search with a range constraint

**Question:** Find triples whose sum is in `[A, B]` rather than equal to one target.

**Learning objective:** Adapt lower and upper bounds to an interval of acceptable sums.

## 7. Prove a pruning rule

**Question:** Given a proposed pruning condition, prove whether it can safely remove a fixed index or pointer range.

**Learning objective:** Treat pruning as a correctness claim, not a coding shortcut.

## Reflection prompts

1. Why must each value retain its original index when sorting?
2. Why does a too-small sum move the left pointer?
3. Why does a too-large sum move the right pointer?
4. Why does a lower bound above the target justify breaking the outer loop?
5. Why does an upper bound below the target justify skipping only the current fixed value?
6. Why can output sorting dominate the search cost when many triples match?
