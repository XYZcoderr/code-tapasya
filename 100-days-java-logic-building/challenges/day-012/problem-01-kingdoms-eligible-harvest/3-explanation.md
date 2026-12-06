# Deep Explanation — The Kingdom's Eligible Harvest

## 1. What concept are we learning?

This problem introduces **conditional counting**.

In Day 11, we visited every number and added its value to a running total. Here, we still visit a range, but we do not want every value. We want to know how many values satisfy a rule.

The general pattern is:

1. Visit an item.
2. Evaluate a condition.
3. If the condition is true, increase a counter.
4. Continue until every required item has been inspected.

This pattern appears in attendance reports, monitoring dashboards, transaction screening, analytics, and data validation.

For example, an attendance system may inspect every student record and count how many students are marked present. It does not add student identifiers. It counts records satisfying a condition.

## 2. Translate the story into mathematics

The input provides:

- a starting value `L`,
- an ending value `R`,
- a divisor `K`.

The values to inspect are:

$
L, L+1, L+2, \ldots, R
$

A value qualifies when:

$
number \bmod K = 0
$

The modulo operator gives the remainder after division. A remainder of zero means the value is exactly divisible by `K`.

For example:

- `12 % 3 = 0`, so 12 qualifies for divisor 3.
- `14 % 3 = 2`, so 14 does not qualify for divisor 3.

The output is the number of values for which this condition is true.

## 3. Why do we need a counter?

A counter answers the question: **How many times has an event occurred?**

```java
long count = 0;
```

Every time a value qualifies:

```java
count++;
```

The variable changes by one, not by the current number.

Consider the qualifying values `3, 6, 9`.

- After seeing `3`, count is `1`.
- After seeing `6`, count is `2`.
- After seeing `9`, count is `3`.

The final answer is `3`.

### Counter versus accumulator

| Counter | Sum accumulator |
|---|---|
| Tracks how many items qualify | Tracks the combined value of items |
| Usually increases by one | Increases by the current value |
| `count++` | `sum += number` |
| Example: number of successful payments | Example: total payment amount |

The variable's purpose should determine its update rule.

## 4. Understand the inclusive range

The phrase “from `L` through `R`” means both endpoints are included.

The loop is:

```java
for (long number = l; number <= r; number++)
```

The number of values in this range is:

$
R-L+1
$

Why add one? Because the distance between endpoints counts the gaps, not the values. The range from 4 through 4 has zero gaps but contains one value.

For example, from 4 through 7:

`4, 5, 6, 7`

There are:

$
7-4+1=4
$

values.

If the loop used `number < r`, it would omit the final endpoint.

## 5. Why use modulo?

Divisibility is naturally expressed using the remainder.

For positive `K`:

$
x \text{ is divisible by } K \iff x \bmod K = 0
$

This makes the test direct and constant-time for Java primitive integer values.

The constraint guarantees `K >= 1`, so the expression never attempts division or modulo by zero.

## 6. Trace the condition, not just the loop variable

For input `1 10 2`:

| Current number | `number % 2` | Qualifies? | Count after check |
|---:|---:|---|---:|
| 1 | 1 | No | 0 |
| 2 | 0 | Yes | 1 |
| 3 | 1 | No | 1 |
| 4 | 0 | Yes | 2 |
| 5 | 1 | No | 2 |
| 6 | 0 | Yes | 3 |
| 7 | 1 | No | 3 |
| 8 | 0 | Yes | 4 |
| 9 | 1 | No | 4 |
| 10 | 0 | Yes | 5 |

The counter changes only on rows where the condition is true.

## 7. Why initialize the counter to zero?

Before inspecting any value, zero values have qualified. Therefore, zero is the correct starting count.

This is a useful general rule:

- A count starts at zero because no events have been observed.
- A sum starts at zero because no values have been added.
- A product usually starts at one because one is the multiplicative identity.
- A maximum or minimum often starts from the first actual value, not an arbitrary constant.

Initialization should represent the truth before processing begins.

## 8. What if no value qualifies?

Consider `L = 8`, `R = 12`, and `K = 20`.

Every value fails the divisibility condition. The counter remains zero.

This is not an error. Zero is a valid answer and must be printed.

Do not assume that every range contains at least one qualifying value.

## 9. Common mistakes

### Mistake 1: Summing qualifying values instead of counting them

`count = count + number` calculates a sum, not a count.

### Mistake 2: Incrementing the counter unconditionally

The increment belongs inside the `if` block. Otherwise, the program counts every value in the range.

### Mistake 3: Excluding the right endpoint

Use `number <= r` for an inclusive range.

### Mistake 4: Starting the counter at one

No value has been inspected initially, so the correct initial count is zero.

### Mistake 5: Using `number % k == 1`

A remainder of one does not mean divisible. Divisibility requires remainder zero.

### Mistake 6: Forgetting the single-element range

When `L == R`, exactly one number is inspected. The algorithm must still test it.

## 10. Real systems where this pattern appears

- **Attendance:** count students whose attendance status is present.
- **Payments:** count transactions whose amount exceeds a threshold.
- **Monitoring:** count servers whose response time exceeds a limit.
- **Data quality:** count records with missing or invalid fields.
- **Security:** count login attempts that match a suspicious rule.

The loop is the traversal mechanism; the condition defines eligibility; the counter stores the number of eligible records.

## 11. Prerequisites path

Before this problem, understand:

1. Variables and assignment.
2. `for` loops and inclusive bounds.
3. `if` statements.
4. Relational operators.
5. The modulo operator.
6. The difference between incrementing by one and adding a value.

## 12. What to learn next

- Count values satisfying two conditions simultaneously.
- Count values satisfying at least one of several conditions.
- Count values in a range that meet a compound rule.
- Compare a loop-based count with a mathematical counting formula.
- Learn prefix counts for answering many range queries efficiently.

## 13. Transferable lesson

A large class of programming tasks can be expressed as:

$
\text{Answer} = \text{number of items that satisfy a predicate}
$

The predicate decides whether an item qualifies. The counter records how many times it does. Keeping those two responsibilities separate makes the algorithm easier to reason about, test, and extend.
