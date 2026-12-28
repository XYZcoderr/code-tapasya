# Related Questions and Guided Extensions

## 1. Count matching triples

**Question:** Print the number of index triples whose values sum to the target.

**Change:** Replace the output buffer with a counter.

**Learning objective:** Distinguish enumeration of answers from aggregation over the candidate space.

## 2. Find the first matching triple

**Question:** Print only the first triple in nested-loop order.

**Change:** Stop as soon as a match is found.

**Learning objective:** Understand when early termination is valid.

## 3. Find triples with a product equal to a target

**Question:** Enumerate every `i < j < k` whose values multiply to a target.

**Learning objective:** Reuse the candidate space while changing the validity predicate. Consider overflow carefully.

## 4. Find triples with a specified maximum and minimum

**Question:** Print every triple whose largest value minus its smallest value is exactly `D`.

**Learning objective:** Apply a condition that depends on relationships among all three selected values.

## 5. Find four positions whose values sum to a target

**Question:** Extend the candidate to `(i, j, k, l)` with strictly increasing indices.

**Learning objective:** Understand how another nested choice changes the search-space size to `O(N^4)`.

## 6. Unique value triples

**Question:** Report each distinct sorted value triple once, even if many index triples produce it.

**Learning objective:** Combine sorting, canonical representation, and duplicate suppression.

## 7. Improve three-sum with sorting and two pointers

**Question:** Sort values and, for each fixed first position, use two pointers to find pairs that complete the target.

**Learning objective:** Replace the inner two-loop scan with a structured linear scan after sorting. Preserve original indices only if the output contract requires them.

## Reflection prompts

1. Why must the indices satisfy `i < j < k`?
2. Why does a triple problem need three choice loops in the direct solution?
3. How many triples exist for `N` positions?
4. Why are repeated values still allowed in this index-based problem?
5. What changes when the task asks for unique value triples instead?
