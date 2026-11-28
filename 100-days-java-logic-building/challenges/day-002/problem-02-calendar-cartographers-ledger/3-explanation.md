# Explanation — The Calendar Cartographer's Ledger

## What This Problem Teaches

The primary problem asks whether one year qualifies. This extension asks how many years qualify in a range.

The calendar rule stays the same. We add iteration and accumulation.

You will learn:
1. Reusing a decision rule.
2. Traversing an inclusive integer range.
3. Maintaining a counter.
4. Understanding off-by-one errors.
5. Reasoning about loop correctness.
6. Connecting input constraints to algorithm choice.

## 1. From One Decision to Many Decisions

The primary problem asks:

> Is this year a leap year?

This extension asks:

> How many years in this interval are leap years?

We should not invent another leap-year rule. We should apply the same rule to each year in the interval.

```text
One year:       evaluate one item
A range:        evaluate every item, then combine the outcomes
```

## 2. Model the Inclusive Range

Suppose:

```text
startYear = 2020
endYear = 2025
```

The values to inspect are:

```text
2020, 2021, 2022, 2023, 2024, 2025
```

There are six values. The number of integers in an inclusive range is:

```text
endYear - startYear + 1
```

For this example:

```text
2025 - 2020 + 1 = 6
```

The `+ 1` accounts for including both endpoints.

## 3. Why a Loop?

The range is provided as input, so the number of years is not known in advance. A loop lets the program process each year without writing a separate condition for every possible value.

```java
for (int year = startYear; year <= endYear; year++) {
    // Evaluate this year.
}
```

The three parts are:

- **Initialization:** `int year = startYear` — begin at the first year.
- **Condition:** `year <= endYear` — continue through the final year.
- **Update:** `year++` — move to the next year.

## 4. Why `<=` Instead of `<`?

The statement says the range is inclusive.

Consider:

```text
startYear = 2024
endYear = 2024
```

This interval contains one year. With `year <= endYear`, the loop executes once. With `year < endYear`, it executes zero times.

That would incorrectly report zero leap years for a range containing the leap year 2024.

This is an off-by-one error: the loop boundary does not match the problem statement.

## 5. Understand the Counter

```java
int count = 0;
```

At the beginning, no year has been examined, so the count is zero.

When a year qualifies:

```java
count++;
```

This is shorthand for:

```java
count = count + 1;
```

The counter changes only for a leap year. Common years leave it unchanged.

A counter is accumulated state: it remembers how many successful checks have occurred so far.

## 6. Reuse the Decision Rule

```java
public static boolean isLeapYear(int year) {
    return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
}
```

This method answers one focused question. The loop then uses that answer:

```java
for (int year = startYear; year <= endYear; year++) {
    if (isLeapYear(year)) {
        count++;
    }
}
```

This separation gives each part one responsibility:
- The method decides whether a single year qualifies.
- The loop visits the interval.
- The counter records the number of qualifying years.

## 7. The Counter Invariant

A loop invariant is a statement that should remain true as the loop progresses.

For this problem:

> After processing the current year, `count` equals the number of leap years from `startYear` through that current year.

Initially, before any year is processed, the count is zero.

For each year:
- If it is a leap year, the counter increases by one.
- Otherwise, the counter remains unchanged.

So the statement remains true after every iteration. When the loop finishes, all years in the interval have been processed, and the counter is the required answer.

## 8. Detailed Example

Input:

```text
2020 2025
```

Initial state:

```text
count = 0
```

| Iteration | Year | Leap year? | Action | Count |
|---:|---:|---|---|---:|
| 1 | 2020 | Yes | Increment | 1 |
| 2 | 2021 | No | No change | 1 |
| 3 | 2022 | No | No change | 1 |
| 4 | 2023 | No | No change | 1 |
| 5 | 2024 | Yes | Increment | 2 |
| 6 | 2025 | No | No change | 2 |

After 2025, the loop increments to 2026. The condition `2026 <= 2025` is false, so the loop ends. The answer is 2.

## 9. Common Incorrect Approaches

### Mistake 1: Excluding the ending year

```java
for (int year = startYear; year < endYear; year++)
```

This skips the final year. It fails for a single-year range and whenever the ending year is a leap year.

Use `<=` for this inclusive interval.

### Mistake 2: Starting the counter at one

```java
int count = 1;
```

No year has been examined yet. Start at zero.

### Mistake 3: Incrementing for every year

```java
for (int year = startYear; year <= endYear; year++) {
    count++;
}
```

This counts all years, not leap years. Increment only after the leap-year condition succeeds.

### Mistake 4: Reusing an incomplete leap-year rule

Checking only `year % 4 == 0` incorrectly counts century years such as 1900 and 2100.

Reuse the complete Gregorian rule from the primary problem.

### Mistake 5: Checking only the endpoints

The answer depends on every year in the interval, not just its first and last values.

### Mistake 6: Printing the qualifying years

The output contract asks for one count. Maintain the count and print it once after the loop.

## 10. Complexity and the Importance of Constraints

Let:

```text
N = endYear - startYear + 1
```

The loop checks `N` years. Each leap-year check takes constant time.

- Time: `O(N)`.
- Auxiliary space: `O(1)`.

The constraints limit the interval to at most 100,000 years, so iteration is suitable for this exercise.

For a much larger range, use the mathematical count:

```text
countUpTo(Y) = floor(Y / 4) - floor(Y / 100) + floor(Y / 400)
```

Then:

```text
rangeCount = countUpTo(endYear) - countUpTo(startYear - 1)
```

That approach is `O(1)`. It is a useful optimization, but the loop is the intended learning solution here.

## 11. Where This Pattern Appears

The same structure appears in:
- Transaction reporting: count transactions matching a risk rule.
- Attendance: count days on which a student was present.
- Monitoring: count readings crossing a threshold.
- Inventory: count products requiring replenishment.
- Scheduling: count dates satisfying a calendar rule.
- Log analysis: inspect events in a time window and count matching events.

General pattern:

```text
Initialize a result
Visit each item
Evaluate a rule
Update the result when the rule matches
Return the accumulated result
```

## 12. Engineering Checklist

Before implementing a range-counting problem, ask:

1. Are the endpoints inclusive?
2. What is the rule for one item?
3. Can that rule be reused in a method?
4. Does the loop visit every item exactly once?
5. Does the counter start at zero?
6. Is it updated only when an item qualifies?
7. Have single-element and zero-match ranges been tested?
8. Is iteration suitable for the maximum input size?

**Central lesson:** A loop repeats a well-defined decision over many inputs and accumulates the outcomes. It does not remove the need to get the decision rule right.
