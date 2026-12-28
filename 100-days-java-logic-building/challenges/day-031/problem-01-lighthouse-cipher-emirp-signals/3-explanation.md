# Deep Explanation — The Lighthouse Cipher

## 1. Place the problem in the learning map

This problem belongs to **Phase 4: Enumeration**.

Enumeration means systematically generating or visiting a set of possible candidates. For each candidate, we apply a validity rule and keep the candidate if it passes.

The problem also reuses concepts from earlier phases:

- Conditions and Boolean reasoning: a valid answer must satisfy several conditions together.
- Loops: the interval is traversed one integer at a time.
- Digit processing: digits are reversed using remainder and integer division.
- Number theory: primality is checked using possible divisors.

The new learning is not the prime test or digit reversal in isolation. The new learning is orchestrating known checks over a complete range without missing or duplicating candidates.

## 2. The real-world analogy: inspecting every lighthouse transmission code

Imagine a coastal authority has issued a block of possible signal identifiers, from `L` to `R`.

An inspector has a checklist:

1. Is the identifier prime?
2. If its digits are read backwards, does the resulting identifier also represent a prime?
3. Is the backward identifier actually different?

The inspector cannot stop after finding one good code. The request is to report **all** codes that pass.

This is exactly what a range-enumeration loop does: it gives every candidate one inspection.

## 3. Translate the story into mathematics

Let `reverse(x)` mean the integer obtained by reversing the decimal digits of `x`.

A candidate `x` is valid when:

\[
x \in [L,R]
\]

\[
prime(x) = true
\]

\[
reverse(x) \ne x
\]

\[
prime(reverse(x)) = true
\]

The word **and** is important. All three property checks must succeed. If even one fails, the candidate is rejected.

A common mistake is to read the rule as “the candidate or its reverse is prime.” That is not the requirement. Both must be prime.

## 4. Understand the search space

For input `10 40`, the search space is:

`10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40`

There are:

\[
N = R-L+1 = 40-10+1 = 31
\]

candidates.

The loop is not guessing. It is defining the exact candidate set. Starting at `L`, it increments by one until it has processed `R`.

The inclusive boundary is why the condition is `candidate <= right`, not `candidate < right`.

## 5. Dry run: input 10 40

The following table shows the important candidates. Values omitted from the table are rejected because the original number is not prime.

| Candidate | Original prime? | Reversed | Reversed prime? | Different? | Decision |
|---:|---|---:|---|---|---|
| 11 | Yes | 11 | Yes, same value | No | Reject |
| 13 | Yes | 31 | Yes | Yes | Accept |
| 17 | Yes | 71 | Yes | Yes | Accept |
| 19 | Yes | 91 | No | Yes | Reject |
| 23 | Yes | 32 | No | Yes | Reject |
| 29 | Yes | 92 | No | Yes | Reject |
| 31 | Yes | 13 | Yes | Yes | Accept |
| 37 | Yes | 73 | Yes | Yes | Accept |

The final output is:

```text
13 17 31 37
```

Notice that `19` is prime, but its reverse `91` is composite (`91 = 7 * 13`). Passing the first condition does not imply that the candidate is valid.

## 6. Why the prime test checks only up to the square root

Suppose a positive integer `n` is composite. Then:

\[
n = a \times b
\]

If both `a` and `b` were greater than \(\sqrt n\), their product would be greater than `n`, which is impossible.

Therefore, at least one factor is at most \(\sqrt n\). If no divisor is found up to that boundary, no larger divisor can exist without a corresponding smaller factor.

For example, to test `37`, it is enough to test divisors up to \(\sqrt{37}\), which is a little more than `6`:

- `37 % 2 != 0`
- `37 % 3 != 0`
- `37 % 4 != 0`
- `37 % 5 != 0`
- `37 % 6 != 0`

No divisor is found, so `37` is prime.

The implementation uses integer division in the loop boundary to avoid multiplying the divisor by itself.

## 7. Why the reversal method is correct

The decimal representation is processed from right to left.

For `407`:

1. Extract `7`; reversed becomes `7`.
2. Extract `0`; reversed becomes `70`.
3. Extract `4`; reversed becomes `704`.

The resulting integer is `704`. Leading zeroes in the reversed representation are naturally not retained. For example, reversing `120` produces the integer `21`, not a three-character string `021`.

This is appropriate because the property is about the resulting integer.

## 8. The role of early rejection

The validity rule is a conjunction:

`original is prime AND reverse differs AND reverse is prime`

A conjunction becomes false as soon as one required condition is false.

This gives a natural inspection order:

- Check the original first.
- Only reverse if it passes.
- Reject palindromes before checking the reverse again.
- Test the reversed value only when necessary.

This is a general engineering principle: when evaluating several required conditions, place inexpensive or highly selective checks early when doing so preserves correctness.

Do not confuse early rejection with skipping candidates. Every candidate is still considered; only unnecessary work for an already-invalid candidate is avoided.

## 9. Common incorrect approaches

### Mistake 1: Stop after the first match

The task asks for every valid number. A `return` or `break` after the first match would make the result incomplete.

### Mistake 2: Use `candidate < right`

That omits the right endpoint. The interval is inclusive.

### Mistake 3: Forget to exclude palindromes

If the reversed value equals the original, it must be rejected even when it is prime. That is why `11` is excluded.

### Mistake 4: Check only the original number for primality

A prime such as `19` is not valid because its reverse, `91`, is not prime.

### Mistake 5: Reverse the number as a string without understanding the numeric requirement

String reversal can work, but it introduces conversion and string-handling concepts that are not needed here. Arithmetic reversal directly reinforces digit-processing fundamentals.

### Mistake 6: Check divisors all the way to the number

That is correct but unnecessarily slow. The square-root boundary is sufficient.

### Mistake 7: Print candidates while still unsure whether a later condition passes

A candidate should be printed only after all required conditions have succeeded.

## 10. Why exhaustive enumeration is appropriate here

The maximum interval contains at most one million candidates. That is a manageable search space for a beginner-level solution using square-root primality tests.

Enumeration is a sound choice when:

- The range is explicitly bounded.
- Every qualifying answer is required.
- The candidate set is easy to define.
- A complete scan is affordable.

The goal of this day is to learn to reason about the search space before attempting optimization. A correct exhaustive solution is a valuable baseline against which future optimizations can be compared.

## 11. Transferable lessons

The same structure appears in many systems:

- A monitoring service scans device identifiers and flags those satisfying several health rules.
- A fraud engine enumerates a bounded set of transactions and applies risk predicates.
- A data-quality job scans records and retains those meeting validation rules.
- A test generator enumerates inputs and checks whether each satisfies a property.
- A scheduling system examines candidate time slots and keeps those satisfying all constraints.

The reusable pattern is:

1. Define the candidate space.
2. Visit each candidate exactly once.
3. Apply clear predicates.
4. Reject as soon as a required predicate fails.
5. Preserve every valid candidate.
6. Verify that boundaries and output ordering are correct.

## 12. What to learn next

After this problem, practise:

- Enumerating values in a range with multiple predicates.
- Replacing repeated primality checks with a sieve when ranges become larger.
- Comparing exhaustive enumeration with a mathematically reduced candidate search.
- Analysing how the number of candidates and the cost of validating one candidate combine into total runtime.
