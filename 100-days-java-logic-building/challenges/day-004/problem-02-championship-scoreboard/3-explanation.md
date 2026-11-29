# Detailed Explanation — The Championship Scoreboard

## 1. The Core Idea

First determine the maximum without sorting:
- Start by assuming `scoreA` is the maximum.
- Compare `scoreB` with the current maximum and update it when `scoreB` is greater.
- Compare `scoreC` with the current maximum and update it when `scoreC` is greater.

Then make a separate pass over the three values conceptually (three explicit equality checks) and count how many are equal to the maximum.

Separating maximum selection from counting makes the reasoning easier to verify. Use `>` to update the maximum and `==` to count matches. Do not use `>=` when updating as a way to count winners: the maximum value itself is unchanged by equal scores, and the count is a separate requirement.

Comparison problems are not primarily about writing many `if` statements. They are about identifying the possible relationships between values and ensuring that every valid relationship leads to the correct outcome.

## 2. Prerequisites

Before solving this problem, a learner should understand:
- Variables and integer input using `Scanner`.
- Relational operators: `>`, `<`, and `==`.
- `if`, `else if`, and `else`.
- Assignment using `=`.
- The difference between assignment (`=`) and equality comparison (`==`).

## 3. Understand the Comparison Operators

| Operator | Meaning | Example |
|---|---|---|
| `>` | Left value is greater than right value | `8 > 5` is true |
| `<` | Left value is less than right value | `3 < 7` is true |
| `==` | Both values are equal | `6 == 6` is true |

A common beginner mistake is to confuse `=` and `==`. Assignment stores a value in a variable. Equality comparison asks whether two values are equal.

## 4. Translate the Requirement into Logic

1. Read `scoreA`, `scoreB`, and `scoreC`.
2. Set `highest = scoreA`.
3. If `scoreB > highest`, assign `scoreB` to `highest`.
4. If `scoreC > highest`, assign `scoreC` to `highest`.
5. Set `championCount = 0`.
6. If `scoreA == highest`, increase `championCount` by one.
7. If `scoreB == highest`, increase `championCount` by one.
8. If `scoreC == highest`, increase `championCount` by one.
9. Print `highest`, then print `championCount` on the next line.

The order and meaning of the checks matter. Read each condition as a precise question. Avoid guessing the outcome from the story or relying on the sample cases alone.

## 5. Why the Edge Cases Matter

- **Equal values:** A tie or shared maximum is a valid outcome, not an error.
- **Negative values:** Negative integers still follow the ordinary ordering rules. For example, -2 is greater than -5.
- **Zero:** Zero must be compared normally; it is neither automatically the smallest nor the largest possible value under these constraints.
- **Boundary values:** The solution must work at the minimum and maximum values in the constraints.

## 6. Common Incorrect Approaches

- **Ignoring equality:** Checking only greater-than relationships without handling the equal case can produce no output or an incorrect answer.
- **Assuming distinct values:** Real inputs may contain ties unless the statement explicitly forbids them.
- **Using the wrong operator:** `>=` and `>` express different requirements. Equality must be treated deliberately.
- **Hardcoding example behavior:** The program must implement the rule, not memorize the sample inputs.
- **Overcomplicating the solution:** Sorting or using an array is unnecessary for this fixed, small number of values.

## 7. How to Verify Your Own Reasoning

For every comparison problem, ask:
1. What exact relationship am I trying to determine?
2. What happens when the values are equal?
3. Have I considered both possible orderings?
4. Do negative and boundary values change the logic?
5. Does every valid input reach exactly one correct result?

## 8. Transferable Learning

The same comparison reasoning appears in:
- Choosing the lower price among offers.
- Comparing service response times.
- Selecting the highest examination score.
- Comparing account balances.
- Deciding whether a measured value is above, below, or equal to a threshold.

The story changes, but the underlying reasoning remains the same: define the relationship, express it with the correct operator, and handle equality explicitly.

## 9. What to Learn Next

After this problem, practise:
- Finding the minimum and maximum among more values.
- Counting how many values match an extremum.
- Combining comparisons with Boolean conditions.
- Boundary-value testing and decision tables.
