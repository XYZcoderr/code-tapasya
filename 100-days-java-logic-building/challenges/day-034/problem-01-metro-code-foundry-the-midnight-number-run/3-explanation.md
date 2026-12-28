# Deep Explanation — Metro Code Foundry: The Midnight Number Run

## 1. Where this problem fits

This problem belongs to **Phase 4: Enumeration**, specifically **digit enumeration**.

Earlier days taught how to enumerate individual values, pairs, and triples. This problem changes the way a candidate is inspected: a candidate is now a multi-digit number, and its validity depends on the individual digits inside it.

Prerequisites:

- Integer ranges and loops.
- Conditions and boolean flags.
- Arrays and lookup tables.
- Remainder and integer division.
- Digit counting and digit extraction from Day 18.
- Understanding fixed-length numbers and leading zeroes.

## 2. Real-world intuition: a permitted-digit number factory

Imagine a factory that produces numeric labels for metro equipment.

The factory has a tray containing only certain digit stamps. A label is accepted only if every digit on it came from that tray.

For the permitted digits `{1, 4, 7}`, the label `417` is accepted. The label `410` is rejected because zero is not in the tray.

The factory does not need to understand the meaning of the entire number. It inspects each digit and checks whether that digit is permitted.

This is exactly what the program does.

## 3. Define the candidate space before validating it

A number with exactly `L` digits belongs to a known numeric interval.

For `L = 3`:

- Smallest three-digit number: `100`.
- Largest three-digit number: `999`.

For `L = 2`:

- Smallest two-digit number: `10`.
- Largest two-digit number: `99`.

For `L = 1`, the task includes zero, so the interval is `0` through `9`.

The algorithm enumerates this interval and asks whether each candidate satisfies the digit rule.

This separation is important:

- **Candidate generation:** Which numbers are possible by length?
- **Candidate validation:** Does this number use only allowed digits?

A clear problem solution identifies both.

## 4. Represent the permitted digits

A boolean array of length ten is a natural representation:

```java
boolean[] allowed = new boolean[10];
```

The index is the digit itself.

If the input contains `0`, `2`, and `5`, mark:

```java
allowed[0] = true;
allowed[2] = true;
allowed[5] = true;
```

The table is a membership structure. It answers the question:

> Is this digit in the permitted collection?

The lookup is constant time and avoids scanning the input digit list for every extracted digit.

## 5. Why the candidate loop is increasing

The required output is increasing numeric order.

The simplest way to guarantee this is to inspect candidates in increasing order and append a candidate immediately when it passes validation.

There is no need to sort the result afterward.

This is a useful general principle:

> If the generation order already matches the required output order, preserve that order instead of sorting later.

## 6. Inspect one number digit by digit

Consider `candidate = 417`.

The last digit is obtained with:

\[
digit = candidate \bmod 10
\]

The remaining prefix is obtained with integer division:

\[
candidate = \lfloor candidate / 10 \rfloor
\]

Repeatedly applying these operations extracts every digit from right to left.

| Current value | Extracted digit | Remaining value |
|---:|---:|---:|
| 417 | 7 | 41 |
| 41 | 1 | 4 |
| 4 | 4 | 0 |

The algorithm checks `allowed[digit]` after each extraction.

If a digit is forbidden, the candidate can be rejected immediately. There is no reason to inspect the remaining digits once one invalid digit has already been found.

This is an example of early rejection within one candidate.

## 7. Why zero needs special treatment

The number zero has no positive prefix, but it still contains one decimal digit: `0`.

A loop written as:

```java
while (remaining > 0)
```

does not execute for zero.

The `do-while` loop solves this because it extracts at least one digit.

This is not merely a Java syntax detail. It is a correctness requirement for the input case `L = 1` when zero is allowed.

## 8. Leading zero versus the integer zero

These are different concepts.

- `0` is a valid one-digit integer.
- `08` is not an ordinary two-digit integer; its numeric value is `8`.
- `008` is not an ordinary three-digit integer.

Therefore:

- When `L = 1`, candidate zero is included.
- When `L > 1`, the candidate range starts at `10^(L - 1)`, so a leading zero is impossible.

The problem asks for numbers, not fixed-width text identifiers. That distinction determines the leading-zero rule.

## 9. Detailed example

Input:

```text
2 3
0 2 5
```

Allowed digits: `{0, 2, 5}`.

The candidate range is `10` through `99`.

Some candidates:

| Candidate | Extracted digits | Valid? | Reason |
|---:|---|---|---|
| 10 | 0, 1 | No | Digit 1 is forbidden |
| 20 | 0, 2 | Yes | Both digits are allowed |
| 22 | 2, 2 | Yes | Repetition is allowed |
| 25 | 5, 2 | Yes | Both digits are allowed |
| 50 | 0, 5 | Yes | Both digits are allowed |
| 52 | 2, 5 | Yes | Both digits are allowed |
| 55 | 5, 5 | Yes | Repetition is allowed |
| 58 | 8, 5 | No | Digit 8 is forbidden |

The valid output is:

```text
20
22
25
50
52
55
```

## 10. Why repetition is allowed

The problem says every digit must come from the permitted collection. It does not say a digit can be used only once.

Therefore, the same digit may occupy multiple positions.

For `{1, 4, 7}` and length three:

- `111` is valid.
- `444` is valid.
- `717` is valid.

A solution that tracks whether a digit has already been used would solve a different problem.

Always distinguish:

- **Allowed alphabet:** which symbols may appear.
- **Usage restriction:** how many times each symbol may appear.

This problem has an allowed alphabet but no usage restriction.

## 11. Complexity and candidate-space growth

For a fixed length `L`, there are:

- `9 × 10^(L - 1)` ordinary positive `L`-digit numbers.
- For `L = 1`, ten candidates including zero.

Each candidate has at most `L` digits to inspect.

Thus the time complexity is `O(C × L)`, where `C` is the number of candidates.

As the number of digits grows, the candidate space grows by approximately a factor of ten for each additional digit.

This is why the problem places a small upper bound on `L`.

## 12. Common mistakes

### Mistake 1: Treat the input digit list as sorted

The input may be supplied in any order. The boolean lookup table makes order irrelevant.

### Mistake 2: Forget that repetition is allowed

Do not reject a number just because it uses the same allowed digit more than once.

### Mistake 3: Include leading-zero representations

For `L > 1`, start at `10^(L - 1)`, not zero.

### Mistake 4: Reject zero for `L = 1`

The task explicitly allows the one-digit integer zero.

### Mistake 5: Use a loop that never inspects zero

Use a `do-while` or an explicit zero case.

### Mistake 6: Stop checking a number after finding an allowed digit

Every digit must be allowed. One allowed digit does not make the entire number valid.

### Mistake 7: Sort the output unnecessarily

The candidate loop already visits numbers in increasing order.

## 13. Transferable lessons

Digit enumeration appears in:

- Generating device identifiers under a restricted alphabet.
- Enumerating numeric test inputs.
- Checking account-number formats.
- Generating constrained telemetry values.
- Exploring small numeric search spaces.
- Validating values against digit-level business rules.

The reusable reasoning process is:

1. Define the candidate range.
2. Define the rule that makes a candidate valid.
3. Inspect the candidate at the smallest meaningful unit—in this case, each digit.
4. Reject as soon as a violation is certain.
5. Preserve the required output order.
6. Estimate the candidate-space size before choosing exhaustive enumeration.

## 14. What to learn next

- Digit enumeration with no repeated digits.
- Generating numbers by constructing prefixes.
- Counting candidates without printing them.
- Divisibility rules based on digits.
- Search pruning and recursive generation.
