# Deep Explanation — Glasshouse Architects: The Solar Frame Audit

## 1. Topic placement

This problem belongs to **Phase 4: Enumeration**, under **Pythagorean relationships with multiple constraints**.

It extends the first Day 36 problem by adding an exact perimeter requirement.

Prerequisites:

- Pythagorean theorem.
- Triple enumeration.
- Nested loops and loop boundaries.
- Mathematical predicates.
- Combining conditions with logical AND.
- Complexity analysis.

## 2. First principles: two rules must hold together

A right triangle with integer side lengths must satisfy:

\[
a^2+b^2=c^2
\]

The frame must also have the exact requested perimeter:

\[
a+b+c=P
\]

And the hypotenuse must remain within the workshop limit:

\[
c\leq H
\]

The complete validity condition is:

\[
valid(a,b,c)=
(a^2+b^2=c^2)
\land(a+b+c=P)
\land(c\leq H)
\]

The loop boundaries already enforce positive sides and `a <= b < c`. The two equations then decide whether the candidate is a match.

This is the central idea of constrained search: a candidate must satisfy every required predicate.

## 3. Real-world analogy: a construction workshop

Imagine the workshop has a stock limit for the longest beam and a fixed total amount of material for each approved frame.

A triangle might be geometrically valid but still be unusable because its perimeter is wrong.

Another candidate might have the correct perimeter but fail to form a right angle.

Only a candidate passing both inspections can be built.

## 4. Define the candidate space

As in the first problem:

\[
1\leq a\leq b<c\leq H
\]

The nested loops enumerate all candidates in this ordered region.

The perimeter condition does not change the basic candidate generation. It adds another filter.

Keeping candidate generation separate from candidate validation makes the algorithm easier to reason about.

## 5. Why exact equality matters

The problem says the total beam length must equal `P`.

This means:

```java
perimeter == targetPerimeter
```

It does not mean:

```java
perimeter <= targetPerimeter
```

A frame that uses less material than the target does not satisfy the stated requirement.

Always translate words such as *exactly*, *at most*, *at least*, and *no more than* into the correct comparison operator.

## 6. Why the Pythagorean condition is checked first

A candidate must satisfy both the geometric and perimeter rules.

The implementation first checks:

```java
if (sumOfSquares == cSquared)
```

Only a right-triangle candidate reaches the perimeter calculation.

This is a small but useful form of early filtering. It avoids calculating the second condition for candidates already known to be invalid.

## 7. Detailed example: H = 20, P = 12

The program enumerates candidates with `c <= 20`.

For `(3, 4, 5)`:

Pythagorean condition:

\[
3^2+4^2=9+16=25=5^2
\]

Perimeter:

\[
3+4+5=12
\]

Hypotenuse bound:

\[
5\leq20
\]

All conditions pass, so the program prints:

```text
3 4 5
```

Consider `(6, 8, 10)`:

\[
6^2+8^2=10^2
\]

It is a right triangle, but its perimeter is:

\[
6+8+10=24
\]

Since `24` is not equal to `12`, it is rejected.

This illustrates why checking only the Pythagorean equation is insufficient.

## 8. Why continue after a match?

The problem asks for every frame design satisfying the constraints.

Finding one solution does not prove uniqueness.

The program must continue through the entire candidate space. The `found` flag is used only to decide whether `-1` should be printed after the search.

## 9. Complexity analysis

The loop structure is the same as the first problem.

For each hypotenuse `c`, at most `O(c²)` pairs are considered. Summed over all `c <= H`, the total work is `O(H³)`.

The program uses a constant number of variables, so auxiliary space is `O(1)`.

## 10. Common mistakes

### Mistake 1: Check perimeter but not the Pythagorean equation

A perimeter alone does not make a right triangle.

### Mistake 2: Check the Pythagorean equation but ignore perimeter

That solves the first Day 36 problem, not this challenge.

### Mistake 3: Use `<= P` instead of `== P`

The required perimeter is exact.

### Mistake 4: Print only the first match

All matching triples must be printed.

### Mistake 5: Reject non-primitive triples

The problem permits both primitive and non-primitive triples.

### Mistake 6: Allow swapped shorter sides

Use `a <= b` to avoid duplicate representations.

### Mistake 7: Assume one perimeter can correspond to only one triple

Do not assume uniqueness unless it is proved. The algorithm searches the full candidate space.

## 11. Transferable lessons

Multiple-constraint enumeration appears in:

- Engineering design validation.
- Scheduling under time and resource limits.
- Packing and capacity problems.
- Financial combinations subject to budget and risk rules.
- Test-case generation with multiple predicates.
- Configuration search.

The reusable reasoning pattern is:

1. Define the candidate space.
2. Write each constraint separately.
3. Decide a clear validation order.
4. Accept only when all required conditions pass.
5. Continue until the search space is exhausted.
6. Prove completeness and uniqueness.

## 12. What to learn next

- Perimeter-based mathematical pruning.
- Euclid's formula for Pythagorean triples.
- Greatest common divisor and primitive triples.
- Search-space reduction.
- Backtracking and branch pruning.
- Optimization versus exhaustive enumeration.
