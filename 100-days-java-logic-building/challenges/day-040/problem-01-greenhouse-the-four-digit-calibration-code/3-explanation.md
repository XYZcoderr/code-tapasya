# Deep Explanation — Greenhouse Grid: The Four-Digit Calibration Code

## 1. Topic placement

This problem belongs to **Phase 4: Enumeration**, specifically **enumeration versus optimization**.

It asks learners to compare two correct ways of exploring the same finite search space:

- Exhaustive enumeration: try every four-digit number.
- Mathematically reduced enumeration: choose three digits and derive the fourth from a constraint.

The goal is not to make code shorter. The goal is to reduce the number of candidates while preserving every valid answer.

### Prerequisites

- Loops and nested loops.
- Integer division and remainder.
- Digit extraction.
- Boolean conditions.
- Divisibility rules.
- Search-space counting.
- The previous days on combinations and pruning.

## 2. First principles: what is a candidate?

A candidate is one possible answer that has not yet been accepted or rejected.

For this problem, a candidate is a four-digit number.

A valid answer must satisfy four conditions:

1. It is a four-digit number.
2. Its digits are distinct.
3. Its digit sum is `S`.
4. It is divisible by four.

A straightforward solution generates a candidate and checks all conditions.

An optimized solution asks whether some conditions can be used to avoid generating candidates that are guaranteed to fail.

## 3. Real-world analogy: inspecting every product versus using a specification

Imagine a factory must identify products matching a specification.

One approach is to inspect every product and test every requirement.

Another approach is to use a manufacturing rule that determines one component from the other components. The factory no longer needs to try every possible value for that component.

The second approach does not weaken the specification. It uses the specification earlier.

That is mathematical reduction.

## 4. Exhaustive enumeration baseline

There are 9,000 four-digit integers:

\[
9999-1000+1=9000
\]

The baseline examines every one.

For a number such as `1024`, the digits are extracted using division and remainder:

```java
int a = number / 1000;
int b = (number / 100) % 10;
int c = (number / 10) % 10;
int d = number % 10;
```

The program then checks distinctness, digit sum, and divisibility.

This approach is easy to trust because the candidate range is explicit and complete.

A simple exhaustive solution is often an excellent correctness reference.

## 5. The mathematical observation

The digit-sum rule is:

\[
a+b+c+d=S
\]

Rearrange it:

\[
d=S-a-b-c
\]

Once `a`, `b`, and `c` are known, there is no freedom left for `d`.

Trying all ten possible values for `d` would be unnecessary.

This is the key optimization: replace a loop with a direct calculation.

## 6. Why the derived digit must be checked

The equation may produce a value outside the decimal digit range.

For example:

```text
S = 7
a = 2
b = 3
c = 4
```

Then:

```text
d = 7 - 2 - 3 - 4 = -2
```

A negative value cannot be a decimal digit. Reject the candidate.

The derived digit must satisfy:

\[
0 \le d \le 9
\]

It must also differ from the other three digits.

## 7. Divisibility by four

A decimal number is divisible by four exactly when its final two digits form a number divisible by four.

For:

\[
W=1000a+100b+10c+d
\]

both `1000a` and `100b` are divisible by four.

Therefore:

\[
W\bmod 4=(10c+d)\bmod 4
\]

The algorithm only needs to check:

```java
(10 * c + d) % 4 == 0
```

This illustrates another useful optimization: simplify a condition algebraically before implementing it.

## 8. Compare the search spaces

The exhaustive baseline considers:

\[
9 \times 10 \times 10 \times 10=9000
\]

four-digit candidates.

The reduced approach considers at most:

\[
9 \times 10 \times 10=900
\]

first-three-digit combinations.

The fourth digit is derived rather than searched.

This is a tenfold reduction in the number of primary candidates for the fixed four-digit domain.

The optimized approach still checks constraints. It simply checks them after generating fewer candidates.

## 9. Why the optimized approach is still exhaustive

Optimization does not mean guessing or skipping valid answers.

Every valid four-digit number has a unique first-three-digit tuple `(a,b,c)`.

The digit-sum equation uniquely determines `d`.

The loops examine every possible first-three-digit tuple. Therefore, every valid number is still considered.

This is the crucial distinction between:

- Unsafe skipping: potentially loses valid answers.
- Mathematical reduction: removes choices that are not independent.

## 10. Why the output is sorted

The loops visit `a`, then `b`, then `c` in ascending order.

For a fixed prefix `(a,b,c)`, the final digit is uniquely determined.

Numeric order for four-digit values is determined lexicographically by their digits. Therefore, the output is already in ascending numeric order.

No extra sorting step is required.

## 11. Complexity and the fixed-domain nuance

For this exact four-digit problem, both approaches have constant upper bounds because the number of digits is fixed.

It is more informative to compare the actual candidate counts:

- Baseline: 9,000 complete numbers.
- Reduced: at most 900 first-three-digit tuples.

If the problem were generalized to `D` digits, exhaustive enumeration would grow exponentially with `D`. A derived digit could remove one full factor of ten from the candidate space.

Always distinguish asymptotic complexity from practical search-space size when the input domain is fixed.

## 12. Common mistakes

### Mistake 1: Call fewer lines of code an optimization

The important metric is how many candidates or states are explored.

### Mistake 2: Derive a digit but forget its range

The equation may produce a negative value or a value greater than nine.

### Mistake 3: Forget distinctness for the derived digit

The final digit must be checked against all earlier digits.

### Mistake 4: Check only the final digit for divisibility by four

Divisibility by four depends on the final two digits.

### Mistake 5: Claim the reduced search is correct without proving completeness

Every valid number must correspond to one explored prefix.

### Mistake 6: Ignore output ordering

The algorithm must either generate sorted output naturally or sort it explicitly.

## 13. Transferable lessons

When facing an exhaustive search:

1. Write the validity conditions precisely.
2. Count the candidate space.
3. Look for equations that determine variables.
4. Look for constraints that can be checked from a smaller part of the candidate.
5. Replace independent loops with derived values where mathematically justified.
6. Prove that every valid answer remains reachable.
7. Compare actual candidate counts and total work.

This lens applies to:

- Scheduling.
- Numeric puzzles.
- Configuration generation.
- Constraint solvers.
- Test-data generation.
- Search algorithms.
- Optimization problems.

## 14. What to learn next

- Constraint propagation.
- Branch and bound.
- Search-space symmetry.
- Meet-in-the-middle.
- Dynamic programming.
- Algorithmic complexity for variable-size inputs.
