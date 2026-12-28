# Deep Explanation — Cycling Velodrome: The Digit-Product Lock

## 1. Topic placement

This problem belongs to **Phase 4: Enumeration**, under **constrained search**.

Earlier enumeration problems asked us to inspect ranges, pairs, and triples. Here, each candidate has internal structure: its digits determine whether it satisfies a mathematical rule.

Prerequisites:

- Integer ranges and loops.
- Conditions and boolean expressions.
- Integer division and remainder.
- Digit extraction from Day 18.
- Digit enumeration from Day 34.
- Translating a word rule into an equation.

## 2. Start with the story, not the loop

The lock accepts a two-digit number only when the number equals twice the product of its digits.

The first task is to turn that sentence into mathematics.

Let:

- `a` be the tens digit.
- `b` be the units digit.
- `N` be the complete two-digit number.

The place-value representation of a two-digit number is:

\[
N=10a+b
\]

The lock rule says:

\[
N=2ab
\]

Combining them gives:

\[
10a+b=2ab
\]

This equation is the exact acceptance rule. The Java condition is simply another representation of it.

## 3. Real-world analogy: a mechanical access lock

Imagine a lock that does not store a list of accepted codes. Instead, it applies a rule to the code entered.

The lock reads the two digits, computes their product, doubles it, and compares the result with the entered number.

That is what the program simulates.

The important design idea is that a candidate is not accepted because it looks interesting. It is accepted only when it satisfies a precisely defined predicate.

## 4. Define the search space

A two-digit positive integer must lie between 10 and 99, inclusive.

This gives a finite search space of 90 candidates.

The loop:

```java
for (int number = 10; number <= 99; number++)
```

is exhaustive because it visits every integer in that interval exactly once.

A search is complete only when its candidate-generation step covers the entire valid search space.

## 5. Extract the digits

For any two-digit number:

```java
int tensDigit = number / 10;
int unitsDigit = number % 10;
```

Why?

Integer division removes the final digit:

\[
36/10=3
\]

Remainder keeps the final digit:

\[
36\bmod 10=6
\]

The pair `(3, 6)` is the structural representation of `36`.

## 6. Evaluate the constraint

The rule is:

```java
number == 2 * tensDigit * unitsDigit
```

For `36`:

- Tens digit = 3.
- Units digit = 6.
- Twice their product = `2 × 3 × 6 = 36`.
- The original number is also 36.

The condition is true, so the candidate is accepted.

For `24`:

- Tens digit = 2.
- Units digit = 4.
- Twice their product = `2 × 2 × 4 = 16`.
- The original number is 24.

The condition is false, so the candidate is rejected.

## 7. Why the `found` flag exists

The output contract says to print `-1` if no solution exists.

The program cannot know whether any solution exists until it has completed the search.

The boolean variable `found` records whether at least one candidate passed:

- Initially, it is `false`.
- When a valid number is printed, it becomes `true`.
- After the loop, `-1` is printed only if it is still `false`.

This is a common pattern in exhaustive search.

## 8. Why not hardcode 36?

Hardcoding the answer would produce the expected output for this exact rule, but it would not demonstrate a search algorithm.

The learning objective is to build a general method:

1. Generate candidates.
2. Derive candidate properties.
3. Evaluate a constraint.
4. Keep all matches.

This method remains useful when the equation changes or the search space becomes larger.

## 9. Common mistakes

### Mistake 1: Confusing the number with the product of its digits

The complete number `36` is not the same thing as the product `3 × 6`.

The equation explicitly compares the number with twice the product.

### Mistake 2: Extracting digits in the wrong order

`number / 10` gives the tens digit for a two-digit number. `number % 10` gives the units digit.

### Mistake 3: Starting at zero

The problem asks for two-digit integers. Starting at zero introduces candidates that do not belong to the search space.

### Mistake 4: Stopping after the first match

The problem asks for every valid number. The search must continue after finding a solution.

### Mistake 5: Forgetting the no-solution case

A correct exhaustive search must also handle a search space with no matches.

### Mistake 6: Writing an equation that differs from the story

A useful discipline is to write the mathematical rule before writing the Java condition, then compare the two carefully.

## 10. Transferable lessons

The same pattern appears in:

- Generating valid product codes.
- Searching for numbers with special digit relationships.
- Checking constrained identifiers.
- Testing a mathematical conjecture over a finite range.
- Validating candidate configurations.
- Brute-force verification of a more optimized solution.

The key transferable skill is converting a natural-language rule into a predicate that can be evaluated for every candidate.

## 11. What to learn next

- Search over three-digit and larger numbers.
- Digit sums, products, and frequency constraints.
- Search-space reduction using mathematical bounds.
- Constructing only candidates that can possibly be valid.
- Backtracking and pruning.
