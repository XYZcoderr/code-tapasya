# Explanation — The Greenhouse's Harvest Selection

## Learning Goals

This extension combines divisibility with range traversal and filtering. You will learn to express simultaneous requirements, inspect an inclusive interval, print every match, represent an empty result, and connect common multiples to least common multiple.

## 1. Translate the Story

A tray is eligible only if its identifier aligns with both schedules.

For candidate `x`:

```text
Condition 1: x is divisible by A
Condition 2: x is divisible by B
```

The complete condition is:

```text
x % A == 0 AND x % B == 0
```

Passing one inspection cannot compensate for failing the other.

## 2. Remainder-Based Divisibility

The expression `x % d` gives the remainder after integer division.

- A remainder of zero means the number is divisible by `d`.
- A nonzero remainder means it is not divisible by `d`.

For example, 30 is divisible by both 5 and 6 because `30 % 5` and `30 % 6` are zero. But 20 is not divisible by 6 because `20 % 6` is 2.

## 3. AND Versus OR

For `A = 5` and `B = 6`, candidate 20 gives:

```text
20 % 5 == 0 -> true
20 % 6 == 0 -> false
```

AND produces false; OR produces true. Only AND matches the word “both.”

| Divisible by A? | Divisible by B? | AND | Qualifies? |
|---|---|---|---|
| true | true | true | Yes |
| true | false | false | No |
| false | true | false | No |
| false | false | false | No |

## 4. Traverse the Inclusive Range

```java
for (int number = l; number <= r; number++) {
    // Check the candidate.
}
```

The loop visits `L, L + 1, ... R`. It uses `<=` because both endpoints are included. The number of candidates is `R - L + 1`.

## 5. Separate Traversal from Filtering

The loop decides which candidates are examined. The Boolean expression decides which candidates qualify.

```java
if (number % a == 0 && number % b == 0) {
    // This candidate qualifies.
}
```

Keeping these responsibilities separate makes the solution easier to reason about.

## 6. Why Print Every Match?

The task asks for every qualifying integer, not the first one.

For the range 1 through 50 with divisors 3 and 5, the qualifying values are 15, 30, and 45. The loop encounters them in increasing order, so printing each match immediately already produces sorted output. No sorting algorithm is required.

## 7. Represent an Empty Result

```java
boolean found = false;
```

The flag records whether any match has been printed. Set it to true when a match is found. After the loop, print `NONE` only if it is still false.

Do not print `NONE` for an individual failed candidate: a later candidate may still qualify.

## 8. Output Formatting

Before printing a match, print a space only if a previous match exists. Then print the value and set `found` to true. This produces separators between values without a trailing space.

## 9. Common Incorrect Approaches

- **OR instead of AND:** accepts a candidate that passes only one inspection.
- **`number < r`:** excludes the final endpoint.
- **Printing `NONE` inside the loop:** may report no result before the search is complete.
- **Stopping after the first match:** produces an incomplete list.
- **Printing a separator after each match:** can leave a trailing space.

## 10. Common Multiples and LCM

A number divisible by both `A` and `B` is a common multiple. The least common multiple is the smallest positive common multiple.

For 3 and 5:

```text
15, 30, 45, 60, ...
```

The LCM is 15. More advanced learners can generate the qualifying values by stepping through multiples of the LCM. The formula is:

```text
LCM(A, B) = (A / GCD(A, B)) * B
```

This introduces greatest common divisor and least common multiple. It is not necessary for the intended direct-loop solution.

## 11. Real-System Connections

- Scheduling: find dates aligned with two recurring schedules.
- Manufacturing: select batches satisfying two inspection intervals.
- Inventory: filter identifiers using multiple rules.
- Data processing: retain records satisfying several predicates.
- Resource allocation: find slots meeting multiple alignment constraints.

General pattern:

```text
Visit each candidate
Evaluate every required condition
Keep it only if all conditions pass
Report every retained candidate
```

## 12. Engineering Checklist

1. Is the range inclusive?
2. Does the statement require AND or OR?
3. Is every candidate visited exactly once?
4. Is each qualifying value printed exactly once?
5. Does traversal guarantee sorted output?
6. How is an empty result represented?
7. Can results be printed immediately, or must they be stored?

**Central lesson:** A range search combines systematic traversal with precise filtering. The loop finds candidates; the Boolean condition decides which candidates belong in the answer.
