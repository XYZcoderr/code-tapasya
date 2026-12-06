# Related Questions and Follow-ups

These questions extend the idea of deriving a shortcut from the structure of a sequence.

## Level 1 — Apply the same formula

### 1. Sum all integers from L through R

**Task:** Given `L` and `R`, calculate the inclusive sum.

**Hint:** The sum from `1` through `R` minus the sum from `1` through `L - 1` gives the desired range:

$
sum(L,R) = \frac{R(R+1)}{2} - \frac{(L-1)L}{2}
$

**Concept tested:** Prefix sums and inclusive range reasoning.

### 2. Sum the first N even positive integers

**Task:** Calculate:

$
2 + 4 + 6 + \cdots + 2N
$

**Hint:** Factor out two:

$
2(1 + 2 + \cdots + N)
$

**Concept tested:** Transforming a sequence to reuse a known result.

### 3. Sum the first N odd positive integers

**Task:** Calculate:

$
1 + 3 + 5 + \cdots + (2N-1)
$

**Hint:** Pairing or algebra leads to a particularly simple expression.

**Concept tested:** Pattern discovery and mathematical derivation.

## Level 2 — Generalize the sequence

### 4. Sum an arithmetic progression

**Task:** Given first term `a`, common difference `d`, and number of terms `N`, calculate the sum.

**Hint:**

$
S = \frac{N}{2}(2a + (N-1)d)
$

**Concept tested:** Generalizing the pairing argument.

### 5. Compare loop and formula for the sum of squares

**Task:** Calculate:

$
1^2 + 2^2 + \cdots + N^2
$

using both a loop and the known formula:

$
\frac{N(N+1)(2N+1)}{6}
$

**Concept tested:** Independent implementations, formula use, and intermediate overflow analysis.

### 6. Calculate factorial using iteration and discuss its growth

**Task:** Calculate `N!` for a safely bounded `N`.

**Concept tested:** Multiplicative accumulator and numeric limits.

**Caution:** Factorials grow much faster than sums. A fixed-width integer type supports only a small range of inputs.

## Level 3 — Algorithm design and verification

### 7. Find a formula for the sum from 1 through N without memorizing it

**Task:** Explain the pairing derivation in words and algebra.

**Concept tested:** Mathematical proof and communication.

### 8. Verify a formula with randomly generated small inputs

**Task:** For many small values of `N`, compare a loop-based result with the formula-based result.

**Concept tested:** Differential testing and property-based testing.

### 9. Design a safe formula for a larger input range

**Task:** Determine the maximum intermediate product before selecting a numeric type or rearranging arithmetic.

**Concept tested:** Overflow analysis and arithmetic order.

## Interview-style follow-up questions

1. Derive $1$ from first principles.
2. Why does the formula method take `O(1)` time in this problem's numeric model?
3. Why does the complete required program take `O(N)`?
4. What is the maximum sum when `N` is one billion?
5. Why can assigning an overflowed `int` expression to a `long` still be wrong?
6. Why is one of `N` and `N + 1` always divisible by two?
7. How would you calculate the sum from `L` through `R`?
8. How would you test the formula independently?
9. What does it mean for two implementations to be independent?
10. When might the iterative method be preferable even if a formula exists?

## Answers to conceptual follow-ups

- Pair the sequence written forward and backward. Each aligned pair sums to `N + 1`; there are `N` pairs, and the doubled total is divided by two.
- The formula uses a fixed number of arithmetic operations on bounded-width values.
- The required loop visits all `N` values, dominating the total work.
- `500000000500000000`.
- Java evaluates the expression using the operand types before assignment. Widening afterward cannot recover lost bits.
- Consecutive integers alternate parity, so one must be even.
- Subtract the prefix sum through `L - 1` from the prefix sum through `R`.
- Compare with a separately written loop for many small values and test boundaries.
- They should not share the same core calculation in a way that causes one defect to affect both.
- Iteration may be needed when each value must be inspected, transformed, logged, or used to update other state.
