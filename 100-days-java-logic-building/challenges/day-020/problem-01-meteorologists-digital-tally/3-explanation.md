# Deep Explanation — The Meteorologist's Digital Tally

## 1. The central idea: process a number from the outside inward

A decimal number is made of digits. For example:

```text
58304
```

We can think of it as:

```text
5 thousands? No: place values are 10,000, 1,000, 100, 10, and 1.
```

For digit-sum purposes, we do not need the place values. We only need to visit each digit once and add it to a running total.

A useful mental model is a conveyor belt carrying digits. At every step:

1. Read the digit at the right end.
2. Add it to the tally.
3. Move the remaining number one digit to the right by removing that last digit.

The number becomes smaller in terms of its remaining decimal representation until nothing remains.

## 2. The two arithmetic operations that unlock digit processing

### Operation A: remainder by 10

For a non-negative integer, `number % 10` returns its last decimal digit.

Examples:

| Number | `number % 10` | Last digit |
|---:|---:|---:|
| 58304 | 4 | 4 |
| 5830 | 0 | 0 |
| 583 | 3 | 3 |
| 58 | 8 | 8 |
| 5 | 5 | 5 |

Why? Every integer can be expressed as:

`number = 10 × quotient + remainder`

The remainder after division by 10 is between 0 and 9. It is exactly the final decimal digit.

### Operation B: integer division by 10

For a non-negative integer, `number / 10` removes the last decimal digit.

Examples:

| Before division | After `/ 10` |
|---:|---:|
| 58304 | 5830 |
| 5830 | 583 |
| 583 | 58 |
| 58 | 5 |
| 5 | 0 |

Java integer division discards the fractional part. Therefore, `58304 / 10` becomes `5830`.

These two operations form a reusable digit-processing pair:

```java
int digit = number % 10;
number = number / 10;
```

Always extract the digit before removing it.

## 3. Why do we need a running sum?

The variable `sum` is the accumulated answer.

Initially, no digit has been processed, so:

```java
int sum = 0;
```

Each iteration adds exactly one newly extracted digit:

```java
sum = sum + digit;
```

The sum is not recalculated from scratch. It grows as the loop processes more digits.

This is called an accumulator pattern. An accumulator stores the result built across repeated operations.

You will see this pattern in:
- Summing values in an array.
- Calculating total order value.
- Aggregating sensor readings.
- Counting matching records.
- Processing a stream of events.

## 4. Trace the algorithm by hand

Input:

```text
58304
```

Initial state:

```text
number = 58304
sum = 0
```

| Iteration | Current number | Extracted digit (`number % 10`) | New sum | Remaining number (`number / 10`) |
|---:|---:|---:|---:|---:|
| 1 | 58304 | 4 | 4 | 5830 |
| 2 | 5830 | 0 | 4 | 583 |
| 3 | 583 | 3 | 7 | 58 |
| 4 | 58 | 8 | 15 | 5 |
| 5 | 5 | 5 | 20 | 0 |

The loop stops because `number > 0` is now false.

Output:

```text
20
```

Notice that digits are processed from right to left. That does not change the sum because addition is commutative: changing the order of addition does not change the final total.

## 5. The loop invariant: the most important reasoning tool

A loop invariant is a statement that remains true at a specific point in every iteration.

Let:
- `N` be the original input.
- `number` be the portion not processed yet.
- `sum` be the total of the digits already processed.

At the beginning of every loop iteration:

**Invariant:** `sum + digitSum(number) = digitSum(N)`.

In words:

> The sum already collected plus the sum of all digits still remaining is always equal to the digit sum of the original input.

### Initialization

Before the first iteration:
- `sum = 0`.
- `number = N`.

Therefore:

`sum + digitSum(number) = 0 + digitSum(N) = digitSum(N)`.

The invariant is true before the loop starts.

### Maintenance

Suppose the invariant is true at the beginning of an iteration.

Let the last digit be `digit = number % 10`.

The algorithm:
- Adds `digit` to `sum`.
- Removes that same digit from `number` using `/ 10`.

The digit has moved from the unprocessed portion into the accumulated portion. Nothing has been lost or counted twice. Therefore, the invariant remains true.

### Termination

Each iteration changes a positive `number` to `number / 10`, which is strictly smaller.

Eventually `number` becomes zero. At that point, `digitSum(number)` is zero, so the invariant gives:

`sum + 0 = digitSum(N)`

Therefore:

`sum = digitSum(N)`.

That is exactly the required output.

## 6. Why does the loop terminate?

A loop needs a progress measure: something that moves consistently toward a stopping condition.

Here, the remaining number becomes approximately one-tenth of its previous value on each iteration.

For every positive integer:

`number / 10 < number`

Therefore, the remaining number strictly decreases and cannot stay positive forever.

The number of iterations equals the number of decimal digits in the original input.

## 7. Why not use a string?

Converting the number into a string and reading each character would be another possible approach in a different problem.

However, this problem deliberately asks you to practise arithmetic digit processing. The `% 10` and `/ 10` technique:
- Avoids creating a string representation.
- Uses constant auxiliary space.
- Builds a foundation for reversing numbers, checking palindromes, counting digits, and repeated digit transformations.

Do not treat the restriction as an arbitrary inconvenience. It focuses the exercise on the mathematical structure of decimal representation.

## 8. Edge cases

| Input | Expected output | Reason |
|---:|---:|---|
| 0 | 0 | Zero's digit sum is zero |
| 7 | 7 | A single digit is already the complete sum |
| 10 | 1 | The zero contributes nothing |
| 10000 | 1 | Only the leading non-zero digit contributes |
| 999 | 27 | `9 + 9 + 9` |
| 2147483647 | 46 | Maximum Java `int`; sum is safely within `int` |

## 9. Common mistakes

### Mistake 1: Updating the number before extracting the digit

Incorrect order:

```java
number = number / 10;
int digit = number % 10;
```

This skips the original last digit.

Correct order:

```java
int digit = number % 10;
number = number / 10;
```

### Mistake 2: Forgetting to update the number

If the loop never divides the number by 10, the same digit is processed forever. This creates an infinite loop.

### Mistake 3: Initializing the sum with the input

The accumulator must begin at zero because no digits have been processed yet.

### Mistake 4: Using `number >= 0` as the condition

For zero, `0 % 10` is zero and `0 / 10` is still zero. The loop would never make progress. Use `number > 0` for this non-negative input definition.

### Mistake 5: Confusing digit sum with numeric value

The digit sum of `58304` is `20`, not `58304`. We add digits, not place values.

## 10. Where this pattern appears in real software

- **Data validation:** A digit-based checksum can help detect some typing errors. Real checksum systems use more carefully specified rules.
- **Telemetry processing:** A system may derive compact features from numeric device identifiers or readings.
- **Number theory:** Digit sums are used in divisibility properties and digital-root calculations.
- **Interview problems:** Many integer problems become simpler once you know how to isolate and remove the last digit.

## 11. What to learn before and after this problem

### Prerequisites
1. Variables and assignment.
2. Integer data types.
3. `while` loops.
4. Remainder operator `%`.
5. Integer division `/`.
6. Accumulator variables.

### Next steps for mastery
1. Count the digits of an integer.
2. Reverse an integer.
3. Find the largest digit.
4. Count how many times a particular digit occurs.
5. Check whether a number is a palindrome.
6. Repeatedly transform a number using its digit sum.

## 12. Transferable lesson

Whenever a problem asks you to process every digit of a non-negative integer, ask:

1. Can I extract the last digit using `% 10`?
2. Can I remove it using `/ 10`?
3. What should I accumulate?
4. What invariant connects the processed part to the unprocessed part?
5. What strictly decreases so the loop must terminate?

This reasoning is more valuable than memorizing one digit-sum program.
