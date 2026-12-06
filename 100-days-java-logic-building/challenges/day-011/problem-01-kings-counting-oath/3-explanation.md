# Deep Explanation — The King's Counting Oath

## 1. What is the problem really teaching?

The story describes a scribe writing a sequence. The programming task is a general pattern:

> Visit a predictable sequence of values, perform an action for each value, and maintain a result across visits.

This is the foundation of iteration. Iteration is not merely repeating a statement. It is controlled repetition in which the program changes state and checks whether more work remains.

The same idea appears when:

- A billing system processes every item in an invoice.
- A report generator examines every day in a date range.
- A game updates every active player.
- A data pipeline processes records one by one.
- A monitoring job checks a fixed set of servers.

The royal scribe is analogous to a program processing a collection of work in a defined order.

## 2. Understand the range before writing the loop

The required sequence is:

$
1, 2, 3, \ldots, N
$

There are three important facts:

- The first value is `1`.
- The last value is `N`.
- Both endpoints are included.

For `N = 5`, the values are `1, 2, 3, 4, 5`. There are five values, not four.

This directly determines the loop:

```java
for (int number = 1; number <= n; number++)
```

### The three parts of a counting loop

| Part | Code | Question it answers |
|---|---|---|
| Initialization | `int number = 1` | Where should we begin? |
| Condition | `number <= n` | Should another iteration run? |
| Update | `number++` | How do we move to the next value? |

A useful mental model is a train moving through numbered stations:

- Initialization selects the first station.
- The condition checks whether the current station is still within the route.
- The update moves the train to the next station.

If any one of these parts is wrong, the route may be incomplete, excessive, or infinite.

## 3. Why is the condition `number <= n`?

The last required number must be included.

For `N = 5`:

- At `number = 5`, the condition `5 <= 5` is true, so `5` is processed.
- The update makes `number = 6`.
- The condition `6 <= 5` is false, so the loop stops.

If we wrote `number < n`, the loop would stop before processing `N`. It would print only `1` through `N - 1`.

This is a classic off-by-one error: a boundary is excluded or included incorrectly.

## 4. Why does the sum need an accumulator?

Printing and summing are different operations.

- Printing makes the current value visible.
- Summing combines the current value with the result of all previous values.

We need a variable whose value survives from one iteration to the next. That variable is called an **accumulator**.

```java
int sum = 0;
```

It starts at zero because zero is the identity element for addition:

$
0 + x = x
$

Then, for every current number:

```java
sum = sum + number;
```

This means: take the old total, add the current number, and store the new total.

For `N = 4`, the accumulator evolves as follows:

| Current number | Previous sum | New sum |
|---:|---:|---:|
| 1 | 0 | 1 |
| 2 | 1 | 3 |
| 3 | 3 | 6 |
| 4 | 6 | 10 |

Notice that `sum` is not the current number. It is the combined result of all values processed so far.

### Real-world analogy: a running bill

Imagine a cashier scanning products:

- The first product costs 100.
- The next costs 50.
- The next costs 25.

The cashier does not forget the previous total after scanning a new product. The bill evolves from 0 to 100, then 150, then 175.

That running bill is an accumulator.

## 5. Why can one loop perform both tasks?

Both required actions use the same current number:

- Print `number`.
- Add `number` to `sum`.

There is no reason to traverse the range twice. Keeping both operations in the same loop:

- avoids a second traversal,
- keeps the logic close to the value it processes,
- makes the relationship between printing and summing clear.

This is a general engineering principle: when multiple independent operations can safely be performed during the same traversal, one pass is often simpler and more efficient than repeated passes.

Do not combine operations blindly, however. If one operation changes data needed by another, or if the operations require different ordering, separate passes may be safer.

## 6. Why is separator handling explicit?

The required output has one space between adjacent numbers, but no leading or trailing spaces.

A simple approach is to print a space before every value except the first:

```java
if (number > 1) {
    System.out.print(" ");
}
System.out.print(number);
```

For the first value, no separator is printed. Before the second and every later value, one separator is printed.

This is a small output-formatting rule, but exact formatting matters in automated evaluation. A human may consider `1 2 3` and `1 2 3 ` equivalent; a strict output checker may not.

## 7. Loop invariant: a way to reason about correctness

A **loop invariant** is a statement that remains true at a particular point in every iteration.

For this problem, before processing `number = k`:

1. The program has already printed every integer from `1` to `k - 1`.
2. `sum` equals the sum of all those previously processed integers.

Initially, `k = 1`. No numbers have been printed, and `sum = 0`. Both statements are true.

During the iteration, the program prints `k` and adds `k` to `sum`. The statements become true for the next value.

When the loop ends, `number` is `N + 1`. Therefore, all required values through `N` have been processed, and the sum is complete.

This style of reasoning is useful far beyond this exercise. It helps prove that algorithms preserve the right information while progressing.

## 8. Common incorrect approaches

### Mistake 1: Starting at zero

```java
for (int number = 0; number <= n; number++)
```

This prints zero, which is not part of the required sequence, and performs one extra iteration.

### Mistake 2: Using a strict upper bound

```java
for (int number = 1; number < n; number++)
```

This omits `N`.

### Mistake 3: Resetting the accumulator inside the loop

```java
for (int number = 1; number <= n; number++) {
    int sum = 0;
    sum = sum + number;
}
```

The variable is recreated on every iteration. It never remembers the previous total. The accumulator must be initialized before the loop.

### Mistake 4: Updating the wrong variable

```java
sum = sum + 1;
```

This counts iterations rather than adding the values. For `N = 5`, it produces `5`, not `15`.

### Mistake 5: Updating before processing without adjusting the start

Changing the order of initialization, printing, and incrementing can shift the sequence. Always define what the current loop variable represents before changing the code.

## 9. Prerequisites path

Before this problem, you should understand:

1. Integer variables and assignment.
2. Addition.
3. Relational operators such as `<=`.
4. The `for` loop syntax.
5. Basic console input and output.

If any of these are unclear, practise tracing a variable's value after each statement before moving to nested loops.

## 10. What to learn next

After this problem, build on the same loop structure:

- Count values satisfying a condition.
- Track the largest or smallest value.
- Maintain multiple accumulators.
- Compare a loop-based solution with a mathematical formula.
- Learn loop invariants formally and use them to reason about algorithms.

## 11. Transferable lesson

The central pattern is:

1. Define the sequence of work.
2. Initialize the state that must be maintained.
3. Process one current item.
4. Update the state.
5. Advance to the next item.
6. Stop exactly when the required range is exhausted.

This pattern is the starting point for array traversal, searching, counting, aggregation, and many data-processing algorithms.
