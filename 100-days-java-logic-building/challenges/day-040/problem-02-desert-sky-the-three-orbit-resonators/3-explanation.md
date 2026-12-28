# Deep Explanation — Desert Sky Observatory: The Three-Orbit Resonators

## 1. Topic placement

This problem belongs to **Phase 4: Enumeration**, specifically **enumeration versus mathematical optimization**.

It demonstrates how an equation can eliminate an entire search dimension.

The original problem appears to require three nested loops. But one of the equations determines the third variable uniquely.

### Prerequisites

- Nested loops.
- Integer arithmetic.
- Strictly increasing sequences.
- Equations and rearrangement.
- Complexity analysis.
- Search-space counting.
- The earlier triple-enumeration and pruning lessons.

## 2. First principles: what are we searching for?

We need three integers:

\[
x<y<z
\]

They must satisfy two equations:

\[
x+y+z=P
\]

\[
x^2+y^2+z^2=Q
\]

The direct method chooses all three values and checks both equations.

But the first equation contains a useful relationship: if `x` and `y` are known, `z` is no longer unknown.

## 3. Real-world analogy: tuning three resonators

Imagine three resonators whose calibration values must add up to a fixed total.

If the first two resonators are assigned values, the third must receive exactly the remaining amount.

The second measurement then checks whether that remaining amount is compatible with the required square total.

There is no reason to try every possible third value.

## 4. Exhaustive triple enumeration

The baseline explores:

```text
x = 1 ... N
    y = x + 1 ... N
        z = y + 1 ... N
```

The increasing order avoids permutation duplicates.

For each triple, it checks both equations.

The search space is:

\[
\binom{N}{3}
\]

This is approximately proportional to `N³` for large `N`.

## 5. Derive the third variable

Start with:

\[
x+y+z=P
\]

Subtract `x` and `y` from both sides:

\[
z=P-x-y
\]

This equation means that for every chosen pair `(x,y)`, there is at most one possible `z`.

The third loop is unnecessary.

## 6. Why bounds must still be checked

A mathematically derived value is not automatically a valid answer.

The problem requires:

\[
x<y<z\le N
\]

Therefore, after deriving `z`, check:

```java
if (z <= y || z > n) {
    continue;
}
```

If `z <= y`, the triple is not strictly increasing.

If `z > N`, it exceeds the permitted range.

The derived value must satisfy both the equation and the domain constraints.

## 7. The second equation becomes a filter

After deriving `z`, calculate:

\[
x^2+y^2+z^2
\]

If it equals `Q`, the triple is valid.

The first equation constructs a candidate. The second equation validates it.

This is a common pattern in constrained search:

- Use one constraint to reduce candidate generation.
- Use the remaining constraints to filter the reduced candidates.

## 8. Why the search becomes quadratic

The exhaustive method chooses three independent values.

The reduced method chooses only two independent values.

For each pair, it performs constant-time arithmetic and checks.

The candidate-space growth changes from:

\[
O(N^3)
\]

to:

\[
O(N^2)
\]

For example, when `N = 500`, the number of strictly increasing triples is:

\[
\binom{500}{3}=20,708,500
\]

The reduced approach examines at most:

\[
\sum_{x=1}^{N-2}(N-x-1)
=\binom{N-1}{2}
=124,251
\]

pairs.

The exact number of loop iterations is bounded by that pair count.

This is a substantial reduction.

## 9. Why the output remains ordered

The first loop increases `x`.

For each fixed `x`, the second loop increases `y`.

The value `z` is uniquely derived.

Therefore, the triples are generated in lexicographic order without an additional sorting operation.

## 10. Why this is not an approximation

The optimized algorithm does not estimate `z`.

The equation determines it exactly.

For every valid triple, the first two values appear in the loops, and the derived third value must equal the original third value.

Therefore, the optimized search is complete.

This is the core idea behind mathematical reduction: remove unnecessary choices without removing possible answers.

## 11. Common mistakes

### Mistake 1: Keep the third loop

That ignores the information already provided by the sum equation.

### Mistake 2: Forget `z > y`

The derived value may violate the strict ordering requirement.

### Mistake 3: Forget the upper bound

A derived value may exceed `N`.

### Mistake 4: Check only the sum equation

The square-sum equation is also mandatory.

### Mistake 5: Use non-strict ordering

The problem requires three distinct values, so `x < y < z`, not `x <= y <= z`.

### Mistake 6: Claim every pair gives a solution

A pair gives at most one candidate. The candidate still has to satisfy the bounds and square equation.

## 12. Transferable lessons

When a problem has several variables and several equations:

1. Identify which variables are truly independent.
2. Rearrange equations to derive dependent variables.
3. Check the derived values against domain constraints.
4. Use remaining equations as filters.
5. Count the dimensions of the reduced search space.
6. Prove that every valid solution remains reachable.

This approach is useful in:

- Geometry.
- Scheduling.
- Resource allocation.
- Numeric constraint puzzles.
- Parameter search.
- Scientific calibration.
- Algorithm design.

## 13. What to learn next

- Algebraic constraint propagation.
- Meet-in-the-middle.
- Branch and bound.
- Dynamic programming.
- Search-space symmetry.
- Constraint satisfaction.
- Optimization under multiple constraints.
