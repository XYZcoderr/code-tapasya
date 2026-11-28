# Explanation — The Skywatcher's Missing Day

## What This Problem Teaches

This is a problem about translating a rule containing exceptions into Boolean logic. It introduces modulo, logical AND, logical OR, condition grouping, exception precedence, and adversarial test design.

## 1. Understand the Calendar Rule

Under the Gregorian calendar:
- A year divisible by 400 is a leap year.
- Otherwise, a year divisible by 100 is a common year.
- Otherwise, a year divisible by 4 is a leap year.
- Otherwise, it is a common year.

The important point is that “divisible by four” is only the ordinary rule. It is not the complete specification.

## 2. Divisibility in Java

The remainder operator `%` returns the remainder after integer division.

```java
year % 4 == 0
```

This expression is true exactly when `year` is divisible by 4.

| Expression | Result | Reason |
|---|---|---|
| `2024 % 4 == 0` | true | Remainder is 0 |
| `2023 % 4 == 0` | false | Remainder is 3 |
| `2000 % 400 == 0` | true | Remainder is 0 |
| `1900 % 400 == 0` | false | Remainder is 300 |

## 3. Translate the Rule into Boolean Logic

Let:
- `A` mean divisible by 4.
- `B` mean divisible by 100.
- `C` mean divisible by 400.

Then:

```text
Leap year = C OR (A AND NOT B)
```

In Java:

```java
year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)
```

Read it in English: the year qualifies if it is divisible by 400, or if it is divisible by 4 and not divisible by 100.

## 4. AND Versus OR

`&&` means both conditions must be true.

| Divisible by 4? | Not divisible by 100? | AND result |
|---|---|---|
| true | true | true |
| true | false | false |
| false | true | false |
| false | false | false |

`||` means at least one alternative must be true. The leap-year rule has two valid paths: divisible by 400, or divisible by 4 without being divisible by 100.

## 5. Why the 400 Rule Must Be Preserved

Consider 1900 and 2000:

| Year | Divisible by 4 | Divisible by 100 | Divisible by 400 | Result |
|---:|---|---|---|---|
| 1900 | Yes | Yes | No | Common |
| 2000 | Yes | Yes | Yes | Leap |

Both are century years. The distinction is divisibility by 400.

If the program rejects every year divisible by 100, it rejects 2000 incorrectly. If it accepts every year divisible by 4, it accepts 1900 incorrectly.

## 6. Decision-Tree Ordering

The alternative implementation checks:
1. Divisible by 400?
2. Otherwise, divisible by 100?
3. Otherwise, divisible by 4?
4. Otherwise, common year.

The 400 check must precede the 100 rejection in this decision tree because every multiple of 400 is also a multiple of 100.

This illustrates a general engineering principle: overlapping rules require deliberate precedence.

## 7. Common Incorrect Solutions

**Checking only divisibility by four**

```java
if (year % 4 == 0) { ... }
```

Fails for 1900 and 2100.

**Rejecting every century year**

```java
if (year % 4 == 0 && year % 100 != 0) { ... }
```

Fails for 2000 and 2400 because it omits the 400-year exception.

**Using OR between the wrong conditions**

```java
year % 4 == 0 || year % 100 != 0
```

This accepts many years that are not divisible by four. The Boolean relationship is part of the specification and cannot be rearranged casually.

## 8. Design Tests That Challenge the Rule

A test set containing only 2024 and 2023 would not reveal a solution that checks only divisibility by four. Include:
- 2024: ordinary leap-year path.
- 1900: century exception.
- 2000: exception to the exception.
- 2023: not divisible by four.

Good tests are selected to challenge assumptions, not merely to demonstrate normal behavior.

## 9. Where This Pattern Appears

Rules with exceptions appear in:
- Tax calculations with exemptions.
- Shipping prices with remote-area surcharges and waivers.
- Access control with explicit overrides.
- Promotional pricing with excluded products.
- Scheduling rules with holidays and special dates.

The transferable skill is expressing the complete rule without losing its exceptions.

## 10. Engineering Checklist

Before implementing a multi-condition rule, ask:
1. What is the ordinary rule?
2. What exceptions exist?
3. Is there an exception to an exception?
4. Which conditions must all be true?
5. Which alternatives can independently make the result true?
6. Do branches overlap?
7. Which test would expose an incomplete implementation?

**Central lesson:** Correct conditional logic comes from understanding the relationships between rules, not from adding more `if` statements.
