# Deep Explanation — The Satellite's Signal Stabilizer

## 1. Understand the transformation before writing code

This problem is not asking for one digit sum. It asks for a process that repeatedly applies the same operation.

Define a transformation:

`digitSum(x) = sum of the decimal digits of x`

The process is:

`N -> digitSum(N) -> digitSum(digitSum(N)) -> ...`

It stops when the current value is a single digit.

For `9875`:

```text
9875
  |
  | 9 + 8 + 7 + 5
  v
  29
  |
  | 2 + 9
  v
  11
  |
  | 1 + 1
  v
   2
```

The answer is `2`.

The important observation is that there are two different kinds of repetition:

- Repetition inside one digit-sum calculation: visit every digit.
- Repetition of the complete digit-sum calculation: continue until the result is one digit.

That naturally suggests an outer loop and an inner loop.

## 2. Real-world analogy: a repeated compression stage

Imagine a monitoring system that converts a detailed reading into a smaller summary.

- The first stage summarizes all components of the original reading.
- If the summary is still too large, the system summarizes that summary.
- It repeats until the summary fits a one-digit display.

The inner loop performs one summarization. The outer loop decides whether another summarization is needed.

This is a general algorithmic structure: repeat a transformation until a stopping condition is satisfied.

Examples of the broader pattern include:
- Repeatedly reducing a value according to a rule.
- Simplifying a structure until it reaches a target form.
- Applying normalization steps until no further change is required.
- Iteratively refining an approximation until a stopping condition is met.

## 3. Why do we need two loops?

Consider the input `9875`.

The first transformation requires four digit operations:

```text
9, 8, 7, 5
```

It produces `29`.

But `29` is not a single digit. We need another transformation:

```text
2, 9
```

It produces `11`.

That is still not a single digit, so we need one more transformation:

```text
1, 1
```

It produces `2`.

A single loop can process the digits of one number, but it does not by itself express the repeated application of the complete digit-sum operation as clearly.

The two loops divide responsibilities:

```text
Outer loop: Is the current value still at least two digits?
    Reset sum.
    Copy current value into remaining.

    Inner loop: Are there digits left to process?
        Extract last digit.
        Add digit to sum.
        Remove last digit.

    Replace current value with sum.

Print the final current value.
```

## 4. Understand each variable's responsibility

| Variable | Responsibility |
|---|---|
| `number` | Current value being stabilized |
| `sum` | Digit sum for the current transformation only |
| `remaining` | Unprocessed portion of the current value |
| `digit` | Last digit extracted during one inner-loop iteration |

Why keep both `number` and `remaining`?

The inner loop destroys its working copy by repeatedly dividing it by 10. But the outer algorithm needs a clear current value to replace with the completed sum. Keeping the roles separate makes the state easier to reason about.

## 5. The inner-loop invariant

At the beginning of each inner-loop iteration:

**Inner invariant:** `sum + digitSum(remaining) = digitSum(numberAtStartOfThisPass)`.

In words:

> The digits already accumulated plus the digits still waiting to be processed equal the digit sum of the value at the beginning of this pass.

### Initialization

At the start of a pass:
- `sum = 0`.
- `remaining = number`.

So the invariant is true.

### Maintenance

The algorithm extracts one digit from `remaining`, adds it to `sum`, and removes that digit from `remaining`.

The digit moves from the unprocessed part to the processed part. The total is unchanged, so the invariant remains true.

### Termination

The inner loop ends when `remaining` becomes zero.

The invariant then says:

`sum + 0 = digitSum(numberAtStartOfThisPass)`

Therefore, `sum` is exactly the digit sum required for this pass.

## 6. The outer-loop invariant

Let `N` be the original input.

At the beginning of every outer-loop iteration:

**Outer invariant:** `number` is the value obtained after applying the digit-sum transformation to the original input as many times as the algorithm has completed so far.

In other words, `number` always represents the current stage of the prescribed process. It is never an unrelated accumulated value.

### Initialization

Before the first outer iteration, `number = N`.

Zero transformations have been completed, so the invariant is true.

### Maintenance

The inner loop computes the digit sum of the current `number`. Then:

```java
number = sum;
```

This performs exactly one more transformation. Therefore, the outer invariant remains true.

### Termination

The outer loop stops when `number < 10`.

Because the input is non-negative, this means `number` is in the range zero through nine. It is a single digit, and the required process is complete.

## 7. Why does the outer loop terminate?

For every positive integer with at least two digits, the sum of its decimal digits is smaller than the original number.

For example:

```text
9875 -> 29
```

A positive number with `d` digits has a digit sum at most `9d`. For all `d >= 2`, that value is smaller than the original number.

Therefore, each outer iteration strictly reduces a multi-digit positive value. The process cannot continue forever.

For a Java `int`, the input has at most 10 digits. Its first digit sum is at most 90, and the next is at most 9. So at most two transformations are needed for the given input range.

## 8. Dry run with all state visible

Input:

```text
9875
```

### Outer iteration 1

At the start:

```text
number = 9875
sum = 0
remaining = 9875
```

| Inner iteration | `remaining` | Extracted digit | `sum` after addition | `remaining` after division |
|---:|---:|---:|---:|---:|
| 1 | 9875 | 5 | 5 | 987 |
| 2 | 987 | 7 | 12 | 98 |
| 3 | 98 | 8 | 20 | 9 |
| 4 | 9 | 9 | 29 | 0 |

The inner loop ends. Apply the transformation:

```text
number = 29
```

### Outer iteration 2

`29 >= 10`, so another pass is required.

| Inner iteration | `remaining` | Extracted digit | `sum` after addition | `remaining` after division |
|---:|---:|---:|---:|---:|
| 1 | 29 | 9 | 9 | 2 |
| 2 | 2 | 2 | 11 | 0 |

Apply the transformation:

```text
number = 11
```

### Outer iteration 3

`11 >= 10`, so another pass is required.

| Inner iteration | `remaining` | Extracted digit | `sum` after addition | `remaining` after division |
|---:|---:|---:|---:|---:|
| 1 | 11 | 1 | 1 | 1 |
| 2 | 1 | 1 | 2 | 0 |

Apply the transformation:

```text
number = 2
```

Now `number >= 10` is false.

Output:

```text
2
```

## 9. Edge cases and why they matter

| Input | Output | Reason |
|---:|---:|---|
| 0 | 0 | Already a single digit |
| 5 | 5 | Already a single digit |
| 9 | 9 | Largest single digit |
| 10 | 1 | `1 + 0 = 1` |
| 99 | 9 | `9 + 9 = 18`, then `1 + 8 = 9` |
| 100 | 1 | `1 + 0 + 0 = 1` |
| 456 | 6 | `15 -> 6` |
| 9875 | 2 | `29 -> 11 -> 2` |
| 2147483647 | 1 | First sum is 46, then 10, then 1 |

For the maximum Java `int`:

```text
2147483647 -> 46 -> 10 -> 1
```

## 10. Common mistakes

### Mistake 1: Using only one loop for both levels

The digit-sum operation and the repeated transformation are separate responsibilities. Make both levels explicit.

### Mistake 2: Not resetting `sum`

Incorrect structure:

```java
int sum = 0;

while (number >= 10) {
    // calculate another digit sum without resetting sum
}
```

This carries the previous pass's total into the next pass.

Correct: initialize `sum = 0` inside the outer loop.

### Mistake 3: Destroying the current number

If the inner loop directly divides `number` until zero, the outer loop loses the value whose digit sum it is supposed to replace. Use a working copy such as `remaining`.

### Mistake 4: Stopping when the digit sum is calculated once

The first digit sum may still have multiple digits. For example, `9875` becomes `29`, not a final single digit.

### Mistake 5: Using `number > 10` as the outer condition

The value `10` has two digits and must be processed. The correct condition is `number >= 10`.

### Mistake 6: Replacing the required loops with a formula

There is a mathematical shortcut called the digital-root formula. It is useful to learn later, but it bypasses the repeated transformation this exercise is designed to teach.

## 11. The mathematical connection: digital root

For a positive integer `N`, the final repeated digit sum is called its digital root.

A mathematical shortcut is:

- If `N = 0`, the digital root is `0`.
- Otherwise, the digital root is `1 + ((N - 1) % 9)`.

For example:

`9875 -> 2`

And:

`1 + ((9875 - 1) % 9) = 1 + (9874 % 9) = 1 + 1 = 2`

Why does this connection exist? In base 10, a number and the sum of its digits have the same remainder when divided by 9, because every power of 10 is congruent to 1 modulo 9.

This is an excellent extension, but the required implementation must still use loops. The purpose here is to understand repeated transformations and invariants, not to skip them.

## 12. What to learn before and after this problem

### Prerequisites
1. `while` loops.
2. Nested loops.
3. Remainder and integer division.
4. Accumulator variables.
5. Loop invariants.
6. Understanding of a stopping condition.

### Next steps for mastery
1. Prove termination for nested loops.
2. Calculate the number of iterations of nested loops.
3. Compare iterative and formula-based solutions.
4. Study digital roots and modular arithmetic.
5. Explore repeated transformations such as the Euclidean algorithm.
6. Learn how invariants help prove correctness in searching and sorting algorithms.

## 13. Transferable lesson

When a problem says "repeat this operation until a condition becomes true", ask:

1. What is one complete transformation?
2. What state does that transformation consume?
3. What state does it produce?
4. What loop performs the transformation internally?
5. What outer condition decides whether to repeat?
6. What invariant describes the current state?
7. What strictly changes to guarantee termination?

This is the foundation of reasoning about iterative algorithms, not just digit problems.
