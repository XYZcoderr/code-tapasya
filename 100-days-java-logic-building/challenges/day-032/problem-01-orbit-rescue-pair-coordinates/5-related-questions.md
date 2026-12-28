# Related Questions and Guided Extensions

These extensions use the same pair-search foundation while changing one requirement at a time.

## 1. Count matching index pairs

**Question:** Given the same input, print only the number of index pairs whose values sum to the target.

**Change:** Replace output collection with a counter.

**Learning objective:** Separate candidate discovery from result representation.

## 2. Find the first matching pair

**Question:** Print the first matching pair in the required loop order, or `-1`.

**Change:** Stop after the first match.

**Learning objective:** Understand when early termination is valid.

## 3. Find pairs whose difference equals a target

**Question:** Print every pair `i < j` for which `mass[j] - mass[i] = T`.

**Learning objective:** Reuse the pair search space while changing the predicate.

## 4. Find pairs with a product equal to a target

**Question:** Print every distinct index pair whose product equals a given target.

**Learning objective:** Explore zero, negative values, and multiplication overflow.

## 5. Find triples whose sum equals a target

**Question:** Print every triple of indices `i < j < k` whose values sum to the target.

**Learning objective:** Add a third nested loop and derive the cubic candidate count:

\[
\binom{N}{3}
\]

## 6. Find the closest pair sum

**Question:** Find the pair whose sum has the smallest absolute difference from the target.

**Learning objective:** Maintain a best-so-far result while enumerating candidates.

## 7. Compare all-pairs enumeration with a hash-based approach

**Question:** If only one pair is required, how can a hash set reduce expected search time?

**Learning objective:** Match the algorithm to the output contract. A method suitable for finding one pair may not directly enumerate all pairs.

## Reflection prompts

1. Why is `i < j` sufficient to represent every unordered pair?
2. Why are equal values at different positions still different choices?
3. How many pairs exist for an array of `N` elements?
4. Why is sorting inappropriate when original indices are required?
5. What changes when the task asks for one pair instead of every pair?
