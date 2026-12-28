# Related Questions and Guided Extensions

These extensions develop the same mathematical search-reduction skill.

## 1. Perfect squares in a range

**Question:** Print every perfect square in `[L, R]`.

**Approach:** Enumerate every integer root from `ceil(sqrt(L))` through `floor(sqrt(R))`, then print its square.

**Learning objective:** Transform a value interval into a root interval.

## 2. Perfect squares divisible by five

**Question:** Print all perfect squares in `[L, R]` that are divisible by five.

**Investigation:** What must be true about the root if `5` divides its square?

**Learning objective:** Derive a necessary condition using prime divisibility.

## 3. Perfect squares with an even digit sum

**Question:** Print all perfect squares whose digit sum is even.

**Investigation:** Is digit-sum parity equivalent to ordinary parity? What does the last digit tell us?

**Learning objective:** Discover when a property of a number can be inferred from a simpler property of its representation.

## 4. Count qualifying squares without storing them

**Question:** Count the values rather than printing them.

**Learning objective:** Replace an output collection with an aggregate while preserving the candidate-generation logic.

## 5. Find the largest qualifying square

**Question:** Print only the largest qualifying value in the interval.

**Learning objective:** Understand when descending enumeration or a running best answer is useful.

## 6. Generalize to divisibility by a prime `p`

**Question:** Find all perfect squares in `[L, R]` whose values are divisible by a given prime `p`.

**Investigation:** If `p` divides `k²`, what must be true about `k`?

**Learning objective:** Generalize the proof from three to any prime divisor.

## 7. Compare two implementations

**Question:** Implement both:
- Directly scan every integer in `[L, R]`.
- Enumerate eligible roots only.

Compare the number of candidate checks for the same input.

**Learning objective:** Measure search-space reduction rather than relying only on intuition.

## 8. Avoid floating-point boundary errors

**Question:** Implement floor and ceiling square root using integer binary search.

**Learning objective:** Understand exact integer arithmetic and overflow-safe comparisons.

## Reflection prompts

1. Why is it safe to skip roots that are not divisible by three?
2. Why does the fact that three is prime matter in the proof?
3. Why do we calculate a ceiling at the lower boundary and a floor at the upper boundary?
4. What would go wrong if the loop advanced by one instead of three?
5. How can you prove that a reduced search does not miss a valid answer?
