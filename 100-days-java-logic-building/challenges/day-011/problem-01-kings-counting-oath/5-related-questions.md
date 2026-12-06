# Related Questions and Follow-ups

These questions extend the reasoning used in **The King's Counting Oath**. Solve them in order; each adds one small change to the original loop.

## Level 1 — Strengthen the basic loop

### 1. Print natural numbers from 1 to N in descending order

**Task:** Given `N`, print `N, N - 1, ..., 1`.

**What changes?**
- Initialize the loop variable to `N`.
- Continue while the variable is at least `1`.
- Decrease the variable after each iteration.

**Concept tested:** Direction of iteration and loop termination.

### 2. Calculate the sum of even numbers from 1 through N

**Task:** Add only values divisible by two.

**What changes?** Keep the same range traversal, but add a conditional check before updating the accumulator.

**Concept tested:** Combining iteration with selection.

### 3. Calculate the sum of odd numbers from 1 through N

**Task:** Add only values that leave a remainder of one when divided by two.

**Concept tested:** Modulo operation and conditional accumulation.

## Level 2 — Maintain more state

### 4. Count the numbers divisible by 3 in the range 1 through N

**Task:** Print how many values satisfy the divisibility condition.

**Hint:** Use a counter. A counter is an accumulator whose update is usually an increment by one.

**Concept tested:** Counting versus summing.

### 5. Calculate both the sum and the product from 1 through N

**Task:** Maintain two independent accumulators.

**Hint:** The sum begins at zero; the product begins at one. These are the identity values for addition and multiplication.

**Concept tested:** Multiple pieces of state and choosing correct initial values.

**Caution:** The product grows very quickly. Define a safe constraint or use a sufficiently large numeric type before implementing it.

### 6. Find the largest number in a supplied sequence

**Task:** Read `N` values and report the maximum.

**Hint:** Initialize the maximum using the first actual input value, then compare the remaining values. Do not automatically initialize it to zero if negative values are allowed.

**Concept tested:** Running best value and safe initialization.

## Level 3 — Reason about efficiency

### 7. Compare a loop-based sum with the arithmetic-series formula

**Task:** Compute the sum using a loop and using:

$
S = \frac{N(N+1)}{2}
$

Compare the results.

**Concept tested:** Algorithm equivalence, mathematical derivation, and complexity.

### 8. Sum all integers from L through R

**Task:** Given `L` and `R`, calculate the inclusive range sum.

**Hint:** The loop starts at `L` and continues while the current value is at most `R`.

**Concept tested:** Generalizing a fixed range.

## Interview-style follow-up questions

1. Why is the loop condition `number <= n` rather than `number < n`?
2. How many times does the loop body execute?
3. What is an accumulator? How is it different from a counter?
4. Why does the sum start at zero?
5. Can the sequence be printed without storing all values in an array?
6. What is the time complexity, and why?
7. What is the auxiliary space complexity?
8. What is a loop invariant for this algorithm?
9. What changes if the range starts at zero?
10. When would a formula be preferable to a loop?

## Answers to the conceptual follow-ups

- The inclusive condition processes `N` itself.
- The body executes exactly `N` times.
- An accumulator combines values; a counter tracks how many events or items meet a condition.
- Zero is the additive identity, so it does not change the first value added.
- Yes. Print each current value during the traversal.
- The time complexity is `O(N)`, because there are `N` iterations.
- Auxiliary space is `O(1)`, because only a fixed number of variables are maintained.
- Before processing `k`, the sum contains the total of values `1` through `k - 1`.
- Starting at zero requires changing the initialization and carefully defining whether zero belongs in the requested sequence.
- A formula is preferable when only the sum is needed and the formula is safe for the input range. A loop is useful when each individual value must be processed.
