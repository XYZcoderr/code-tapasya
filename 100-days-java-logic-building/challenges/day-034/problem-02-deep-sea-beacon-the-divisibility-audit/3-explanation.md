# Deep Explanation — Deep-Sea Beacon: The Divisibility Audit

## 1. Where this problem fits

This problem belongs to **Phase 4: Enumeration**, specifically digit enumeration with an additional mathematical constraint.

It extends the first Day 34 problem. The first problem asks whether every digit belongs to a permitted set. This challenge adds a second condition on the complete number: divisibility.

Prerequisites:

- Fixed-length number ranges.
- Digit extraction using remainder and integer division.
- Boolean lookup tables.
- Conditions and loops.
- Divisibility and remainder.
- Counting valid candidates.

## 2. Real-world intuition: two inspection stations

Imagine every beacon identifier passes through two inspection stations.

**Station 1: Digit compliance**

Every digit must come from the approved digit tray.

**Station 2: Calibration compliance**

The complete number must be divisible by a calibration divisor.

A number must pass both stations. Passing only one is not enough.

For example, suppose the permitted digits are `{1, 2}` and the divisor is `3`.

- `111` passes digit compliance and divisibility.
- `112` passes digit compliance but fails divisibility.
- `103` fails digit compliance, even if it satisfies some other arithmetic condition.

This is a conjunction of predicates:

\[
valid(x) = allowedDigits(x) \land divisible(x)
\]

The program counts candidates for which the entire expression is true.

## 3. Separate the two conditions

The first condition operates on individual digits.

For a number `x`, every extracted digit `d` must satisfy:

\[
allowed[d] = true
\]

The second condition operates on the complete number:

\[
x \bmod D = 0
\]

These conditions are independent in the sense that neither implies the other.

A number can have only permitted digits and still not be divisible by `D`. A number can be divisible by `D` and still contain a forbidden digit.

The solution must check both.

## 4. Why enumerate the fixed-length range?

For `L = 3`, the candidate range is `100` through `999`.

The algorithm examines every candidate in this range and applies the predicates.

The candidate range is not the set of valid numbers. It is the larger universe from which valid numbers are selected.

This distinction is fundamental to enumeration:

- The search space contains all candidates.
- The validity predicate identifies acceptable candidates.
- The output aggregates the acceptable candidates.

## 5. Why digit validation happens first

Suppose candidate `123` contains digit `3`, but only `{1, 2}` are allowed.

The candidate is already invalid. There is no need to calculate whether `123` is divisible by the divisor.

This is an example of early rejection.

The code checks:

```java
if (validDigits && candidate % divisor == 0) {
    validCount++;
}
```

Java evaluates the right-hand side of `&&` only when the left-hand side is true. Therefore, the divisibility check is skipped when the digit condition fails.

This is both readable and efficient.

## 6. Why use a boolean lookup table?

A decimal digit has only ten possible values.

A boolean array maps each digit to whether it is allowed. The program can validate a digit in constant time.

This is an example of converting a membership question into direct indexing.

The same technique can be applied to:

- Allowed character sets.
- Valid state identifiers.
- Small bounded categories.
- Presence flags.
- Visited markers.

## 7. Divisibility through remainder

A number `x` is divisible by a positive integer `D` when its remainder after division by `D` is zero:

\[
x \bmod D = 0
\]

Examples:

- `120 % 5 = 0`: divisible.
- `121 % 5 = 1`: not divisible.
- `222 % 3 = 0`: divisible.
- `221 % 3 = 2`: not divisible.

The divisor is guaranteed to be positive, so division by zero is impossible.

## 8. Detailed example

Input:

```text
3 2 3
1 2
```

Required length: `3`.

Allowed digits: `{1, 2}`.

Divisor: `3`.

The candidates are:

`100` through `999`.

Only eight candidates use exclusively digits `1` and `2`:

| Candidate | Digit rule | Digit sum | Divisible by 3? |
|---:|---|---:|---|
| 111 | Pass | 3 | Yes |
| 112 | Pass | 4 | No |
| 121 | Pass | 4 | No |
| 122 | Pass | 5 | No |
| 211 | Pass | 4 | No |
| 212 | Pass | 5 | No |
| 221 | Pass | 5 | No |
| 222 | Pass | 6 | Yes |

The count is `2`.

The digit-sum divisibility rule is a mathematical shortcut for divisibility by three, but the implementation does not need that shortcut. It uses the general remainder test, which works for any positive divisor.

## 9. Why count instead of storing valid numbers?

The output asks only for the number of valid candidates.

The algorithm needs one variable:

```java
long validCount = 0;
```

Whenever a candidate passes both conditions, increment the count.

There is no need to keep a list of valid numbers. This keeps auxiliary output storage constant.

This is an important design lesson: store only what the output contract requires.

## 10. Complexity analysis

Let `C` be the number of candidates and `L` the number of digits.

Each candidate is inspected once. At most `L` digit operations are performed.

Therefore:

\[
O(C \times L)
\]

The boolean table always has ten entries, and the answer is one counter:

\[
O(1)
\]

auxiliary space.

## 11. Common mistakes

### Mistake 1: Check divisibility but forget digit validity

Both conditions must hold.

### Mistake 2: Check digit validity but forget divisibility

A permitted-digit number is not automatically divisible by the divisor.

### Mistake 3: Count a candidate more than once

The candidate loop should have one count increment per candidate.

### Mistake 4: Treat zero incorrectly

Zero is divisible by every positive divisor. It is included only for the one-digit case under this problem's number representation.

### Mistake 5: Use a divisor of zero

The constraints explicitly require `D >= 1`.

### Mistake 6: Store all valid numbers unnecessarily

The output is only a count. A counter is enough.

### Mistake 7: Use a special divisibility trick that works only for one divisor

The direct remainder check works for every positive divisor. Specialized digit rules can be introduced as later optimizations.

## 12. Transferable lessons

This pattern appears in:

- Filtering identifiers by format and checksum.
- Validating transaction references.
- Counting test inputs satisfying multiple constraints.
- Searching for numbers with digit restrictions.
- Checking device codes against hardware rules.
- Applying multiple business predicates to a candidate set.

The reusable approach is:

1. Define the candidate universe.
2. Express each validity rule independently.
3. Combine the rules with logical AND.
4. Reject candidates as soon as a required condition fails.
5. Aggregate only what the output needs.

## 13. What to learn next

- Divisibility rules based on digit sums and last digits.
- Counting constrained numbers without enumerating every candidate.
- Digit dynamic programming.
- Prefix construction and remainder tracking.
- Search pruning for large numeric spaces.
