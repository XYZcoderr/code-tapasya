# Related Questions and Guided Extensions

## 1. Unique pair count

**Question:** Count the number of distinct value pairs rather than printing them.

**Learning objective:** Separate pair generation from output formatting.

## 2. Pair indices after duplicate suppression

**Question:** Print one representative pair of original indices for every distinct value pair.

**Learning objective:** Preserve original positions while sorting, for example by sorting value-index records.

## 3. Two-pointer pair sum

**Question:** After sorting, solve the unique pair-sum problem with one pointer at the beginning and one at the end.

**Learning objective:** Use the direction of the sum to move one pointer and reduce the search to linear time after sorting.

**Important distinction:** A two-pointer solution is especially natural when the output asks for distinct value pairs. Its duplicate handling and proof should be understood rather than memorized.

## 4. Three distinct values with a target sum

**Question:** Print all unique value triples whose sum equals a target.

**Learning objective:** Extend duplicate suppression to three positions and understand the cubic search space.

## 5. Pair sum with a minimum gap

**Question:** Print distinct value pairs whose sum equals the target and whose absolute difference is at least a given minimum.

**Learning objective:** Combine multiple predicates in a nested search.

## 6. Closest unique pair

**Question:** Find the unique value pair whose sum is closest to the target.

**Learning objective:** Maintain the best candidate and reason about ties.

## 7. Pair enumeration with frequency counts

**Question:** Build a frequency table and determine which value pairs can exist without repeatedly inspecting every physical occurrence.

**Learning objective:** Understand the trade-off between sorting, hashing, frequency compression, and pair enumeration.

## Reflection prompts

1. Why does sorting make duplicate detection simpler?
2. Why must `(a, b)` and `(b, a)` be treated as the same pair?
3. Why is `(a, a)` invalid when only one occurrence of `a` exists?
4. Why can the inner loop break when the sum becomes greater than the target?
5. Why does the worst-case complexity remain quadratic?
6. How would the answer change if the problem asked for index pairs instead of value pairs?
