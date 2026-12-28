# Deep Explanation — Canyon Cartographers: The Right-Angle Expedition

## 1. Topic placement

This problem belongs to **Phase 4: Enumeration**, specifically **Pythagorean relationships**.

It combines the search-space reasoning from range, pair, and triple enumeration with a mathematical relationship between three integers.

Prerequisites:

- Nested loops.
- Conditions and comparison operators.
- Integer ranges and loop boundaries.
- Squares and the Pythagorean theorem.
- Triple enumeration from Day 33.
- Complexity reasoning for nested loops.

## 2. First principles: what makes a right triangle?

A right triangle has one angle equal to 90 degrees.

The Pythagorean theorem states that for the two shorter sides `a` and `b`, and the longest side `c`:

\[
a^2+b^2=c^2
\]

The longest side `c` is called the hypotenuse.

For example:

\[
3^2+4^2=9+16=25=5^2
\]

So `(3, 4, 5)` is an integer right-triangle triple.

The programming task is not to construct a triangle using geometry. It is to search for integer triples that satisfy this equation.

## 3. Real-world analogy: a survey triangle made from cable lengths

Imagine a mapping crew carrying cables of integer lengths. They want to connect three points so that two cables meet at a right angle.

If the two shorter cable lengths are `a` and `b`, and the direct diagonal is `c`, the lengths must satisfy the Pythagorean relationship.

The crew does not want only one possible design. It wants every integer-sized design below a maximum diagonal length.

This is a finite search problem.

## 4. Define the search space

The problem requires:

\[
1\leq a\leq b<c\leq H
\]

Each inequality has a purpose:

- `a >= 1`: side lengths are positive.
- `a <= b`: the two shorter sides have one canonical order.
- `b < c`: `c` is the longest side.
- `c <= H`: the hypotenuse obeys the supplied limit.

The search space is not every possible permutation of three integers. It is only the ordered region described by these inequalities.

This is why loop boundaries are part of the algorithm's correctness, not merely implementation details.

## 5. Why `c` is the outer loop

The required output is sorted first by hypotenuse.

By making `c` the outer loop, the program naturally emits all triples for `c = 1`, then `c = 2`, and so on.

For a fixed `c`, the program increases `a`, and then increases `b`.

This is a general technique:

> If the required output order can be represented by loop nesting, generate results in that order instead of collecting and sorting them afterward.

## 6. Why start `b` at `a`?

Suppose the candidate sides are `3` and `4`.

If the program searches all positive values for both positions, it may examine both:

- `(3, 4, 5)`
- `(4, 3, 5)`

Those are not different triangles. They are the same side lengths with the shorter sides swapped.

Starting `b` at `a` enforces:

\[
a\leq b
\]

This is called canonical ordering: choose one representation for an object that could otherwise be described in several equivalent ways.

The same idea is useful in pair enumeration, combinations, and duplicate-free search.

## 7. Why include non-primitive triples?

A primitive Pythagorean triple has no common divisor greater than one across all three side lengths.

For example, `(3, 4, 5)` is primitive.

But `(6, 8, 10)` is also a valid integer right triangle:

\[
6^2+8^2=36+64=100=10^2
\]

It is a scaled version of `(3, 4, 5)`.

The problem asks for every integer triple, not only primitive triples. Therefore, rejecting triples with a common factor would be incorrect.

Always distinguish a mathematical property from an additional restriction that the problem did not request.

## 8. Evaluate the equation safely

The condition is:

```java
aSquared + (long) b * b == cSquared
```

The values are squared. Using `long` for the arithmetic avoids relying on a narrow integer type.

The current constraint is small enough that `int` squares would fit, but using `long` makes the arithmetic intent explicit and makes future constraint changes safer.

## 9. Detailed example: H = 10

The outer loop checks each possible hypotenuse.

For `c = 5`, the program tests ordered pairs with `1 <= a <= b < 5`.

When it reaches `a = 3` and `b = 4`:

\[
3^2+4^2=9+16=25
\]

\[
c^2=5^2=25
\]

The equality holds, so it prints:

```text
3 4 5
```

Later, for `c = 10`, it reaches `a = 6` and `b = 8`:

\[
6^2+8^2=36+64=100
\]

\[
c^2=10^2=100
\]

It prints:

```text
6 8 10
```

The final output is:

```text
3 4 5
6 8 10
```

## 10. Complexity: why cubic?

For each value of `c`, the algorithm examines at most `c²` pairs `(a, b)`.

Across all values of `c` up to `H`, the total work is bounded by:

\[
1^2+2^2+\cdots+H^2
\]

This sum grows proportionally to `H³`, so the time complexity is:

\[
O(H^3)
\]

The algorithm uses only a fixed number of variables, so auxiliary space is `O(1)`.

The important lesson is to estimate the search space before choosing exhaustive enumeration.

## 11. Common mistakes

### Mistake 1: Allow `a > b`

That creates duplicate representations of the same side lengths.

### Mistake 2: Allow `b >= c`

The problem defines `c` as the longest side.

### Mistake 3: Check only primitive triples

The statement explicitly includes non-primitive triples.

### Mistake 4: Stop after the first solution

The task asks for every valid triple.

### Mistake 5: Use the perimeter as the bound

The supplied bound applies to the hypotenuse `c`, not to `a + b + c`.

### Mistake 6: Use incorrect loop endpoints

The hypotenuse limit is inclusive, so `c <= H` is required.

### Mistake 7: Use an arbitrary list of known triples

The program must discover every triple in the range, not rely on memorized examples.

## 12. Transferable lessons

This search pattern appears in:

- Geometric configurations with integer dimensions.
- Finding combinations satisfying equations.
- Testing mathematical properties over bounded ranges.
- Generating valid resource dimensions.
- Exhaustive verification of optimization algorithms.
- Building a simple reference solution before introducing a faster method.

The reusable method is:

1. Define the mathematical object.
2. Choose a canonical representation.
3. Encode the constraints in loop boundaries.
4. Evaluate the mathematical predicate.
5. Prove completeness and uniqueness.
6. Estimate the search cost.

## 13. What to learn next

- Euclid's formula for generating primitive Pythagorean triples.
- Greatest common divisor and coprimality.
- Search-space reduction using mathematical properties.
- Two-pointer and bounded search techniques.
- Generating triples without examining every possible combination.
