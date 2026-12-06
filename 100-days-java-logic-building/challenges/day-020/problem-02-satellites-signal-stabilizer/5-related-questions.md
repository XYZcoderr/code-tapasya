# Related Questions and Follow-up Practice

## Level 1 — Understand repeated transformations

1. **Repeated Digit Product:** Replace a number with the product of its digits until one digit remains.
2. **Repeated Digit Count:** Count how many digit-sum passes are required to reach one digit.
3. **Transformation Trace:** Print every intermediate value, including the original input and final single digit.
4. **Stop at a Threshold:** Repeatedly calculate digit sums until the result is less than a given threshold.
5. **Sum Until Stable:** Calculate the total of all intermediate digit sums, including the final one, and define precisely whether the original number is included.

## Level 2 — Strengthen loop reasoning

6. **Count Inner Iterations:** Determine how many total digit extractions happen across all passes.
7. **Prove Termination:** Explain why every pass on a multi-digit positive integer produces a smaller integer.
8. **State the Invariants:** Write separate invariants for the inner digit-processing loop and the outer transformation loop.
9. **Compare Loop Structures:** Implement one version with nested `while` loops and another with a helper method that calculates one digit sum.
10. **Handle Input Boundaries:** Explain why zero and single-digit inputs must not enter the outer loop.

## Level 3 — Mathematical extension

11. **Digital Root Formula:** Derive `1 + ((N - 1) % 9)` for positive `N`.
12. **Divisibility by Nine:** Prove that a number and its digit sum have the same remainder when divided by nine.
13. **Base-B Digital Root:** Investigate whether the same reasoning works in another numeral base.
14. **Repeated Transformation Comparison:** Compare the iterative algorithm with the formula in terms of clarity, operations, and learning value.
15. **Modular Arithmetic:** Learn congruence and use it to prove properties of digit sums.

## Interview follow-up questions

### Why are two loops used?

The inner loop calculates one digit sum. The outer loop repeats that complete operation until the current value is a single digit.

### Why must the accumulator be reset?

Each pass calculates a new sum from a new current number. Carrying an old sum into the next pass would mix two different transformations.

### What does the inner-loop invariant prove?

It proves that every digit is accounted for exactly once: either it has already contributed to `sum`, or it remains inside `remaining`.

### What does the outer-loop invariant prove?

It proves that the current number is always the correct result of the repeated process completed so far.

### Can the answer be computed without loops?

Yes, using the digital-root formula. However, this exercise explicitly requires the iterative approach so that nested loops, invariants, and termination can be practised.

### What is the complexity?

For a `d`-digit input, the total number of digit operations is `O(d)`. Auxiliary space is `O(1)`.
