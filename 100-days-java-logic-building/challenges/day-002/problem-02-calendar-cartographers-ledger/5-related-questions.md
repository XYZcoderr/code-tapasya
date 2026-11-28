# Related Questions — The Calendar Cartographer's Ledger

These are optional follow-up exercises, not additional Day 2 challenge questions.

## 1. List the Leap Years

Given a starting and ending year, print every leap year in the inclusive range.

**Connection:** Same traversal and decision rule, but output each qualifying value rather than maintaining only a count.

## 2. Count Common Years

Count years that are not leap years in an inclusive range.

**Connection:** Boolean negation and counting the opposite category.

## 3. Find the Next Leap Year

Given a year, find the first leap year greater than or equal to it.

**Connection:** Repeated condition checking and loop termination.

## 4. Process Multiple Ranges

Given several pairs of starting and ending years, calculate the leap-year count for each pair.

**Connection:** Repeating a range-processing operation for multiple inputs.

## 5. Compare Two Calendar Periods

Given two inclusive ranges, determine which contains more leap years, or whether their counts are equal.

**Connection:** Reuse a counting routine and compare aggregated results.

## 6. Optimize the Range Count

For positive year `Y`, use:

```text
countUpTo(Y) = floor(Y / 4) - floor(Y / 100) + floor(Y / 400)
```

Then calculate:

```text
countUpTo(endYear) - countUpTo(startYear - 1)
```

**Connection:** Replace repeated iteration with mathematical counting when the range is extremely large.

## What to Learn Next

- `for` loops.
- Inclusive loop boundaries.
- Counters and accumulation.
- Boolean-returning methods.
- Reusing a decision rule.
- Introductory loop invariants.
- Time complexity as a function of range size.

The next phase topic, divisibility, will reuse modulo while broadening the kinds of divisibility rules learners reason about.
