# Comprehensive Explanation — The Midnight Museum's Entry Window

## 1. Where This Topic Fits

Boundary-condition reasoning is part of **conditional logic, validation, and input-domain reasoning**. It asks what should happen at the exact edges of a permitted range.

Many programming errors are not caused by misunderstanding the middle of a range. They occur at the boundary:
- Is the minimum accepted?
- Is the maximum accepted?
- Does the end time belong to the current interval or the next one?
- What happens one unit before or after a limit?

## 2. Prerequisites

Before solving this problem, learners should understand:
1. Integer variables and reading input using Java `Scanner`.
2. Relational operators: `>`, `<`, `>=`, `<=`, and `==`.
3. Boolean expressions.
4. `if` and `else`.
5. Logical AND (`&&`).

## 3. What Is a Boundary?

A boundary is an edge or limit of a set of accepted values.

Suppose a system accepts values from 10 to 20. The important questions are:
- Is 10 accepted?
- Is 20 accepted?
- Is 9 rejected?
- Is 21 rejected?

Testing only 15 tells us very little about endpoint correctness. The middle may work while the exact limits are wrong.

## 4. Inclusive and Exclusive Boundaries

### Inclusive lower boundary

If the lower endpoint is included, use:

```java
value >= minimum
```

This accepts the minimum itself as well as values above it.

### Exclusive lower boundary

If the lower endpoint is excluded, use:

```java
value > minimum
```

This rejects the minimum itself.

### Inclusive upper boundary

If the upper endpoint is included, use:

```java
value <= maximum
```

This accepts the maximum itself.

### Exclusive upper boundary

If the upper endpoint is excluded, use:

```java
value < maximum
```

This rejects the maximum itself.

## 5. The Four Common Interval Types

| Interval meaning | Mathematical notation | Java condition |
|---|---|---|
| Both endpoints included | `[L, R]` | `x >= L && x <= R` |
| Both endpoints excluded | `(L, R)` | `x > L && x < R` |
| Start excluded, end included | `(L, R]` | `x > L && x <= R` |
| Start included, end excluded | `[L, R)` | `x >= L && x < R` |

The square bracket means included. The round bracket means excluded.

## 6. Translate the Story into Comparisons

This schedule uses a half-open interval: the start is included, but the end is excluded.

The visitor may enter when:
- `entryMinute >= openingMinute`: arriving exactly at opening is allowed.
- `entryMinute < closingMinute`: arriving exactly at closing is not allowed.

Join these checks with AND. Notice that the two comparison operators are intentionally different: `>=` at the start and `<` at the end.

This convention is widely used in scheduling and programming because adjacent intervals can meet without overlapping. For example, one session can cover [540, 600) and the next can cover [600, 660). Minute 600 belongs to the second session, not both.

A reliable translation process is:
1. Identify the lower boundary.
2. Identify the upper boundary.
3. Ask whether equality at each boundary is accepted.
4. Choose `>`, `>=`, `<`, or `<=` separately for each side.
5. Combine both comparisons with AND because a value must satisfy both sides of the interval.

Do not assume both endpoints follow the same rule. One may be inclusive while the other is exclusive.

## 7. Why AND Is Required

Being inside an interval means a value must not fall below the lower boundary and must not cross the upper boundary.

For example, for `[10, 20]`:
- `x >= 10` checks the lower side.
- `x <= 20` checks the upper side.

Both must be true. OR would be incorrect because a value far below the range could still satisfy the upper comparison.

## 8. Common Mistakes

### Mistake 1: Using strict comparison at an inclusive endpoint

Using `>` instead of `>=` rejects the exact minimum.

### Mistake 2: Using inclusive comparison at an exclusive endpoint

Using `<=` instead of `<` admits the exact closing boundary when it should be rejected.

### Mistake 3: Testing only values inside the interval

A middle value does not prove the endpoint behavior is correct.

### Mistake 4: Using OR instead of AND

A value must satisfy both interval limits. OR allows values outside one side of the interval.

### Mistake 5: Assuming “between” always means inclusive

Natural-language wording can be ambiguous. A good problem statement explicitly says whether each endpoint is included.

## 9. The Most Useful Boundary Test Set

For a range with lower limit `L` and upper limit `R`, deliberately test:

| Test value | What it checks |
|---|---|
| `L - 1` | Just below lower boundary |
| `L` | Exactly at lower boundary |
| `L + 1` | Just above lower boundary |
| A value strictly inside | Ordinary accepted case |
| `R - 1` | Just below upper boundary |
| `R` | Exactly at upper boundary |
| `R + 1` | Just above upper boundary |

For very small intervals, some of these values may coincide. That is fine; the goal is to test the logical edges.

## 10. A Deeper Connection: Half-Open Intervals

A half-open interval includes one endpoint and excludes the other. The second problem uses `[start, end)`.

This convention is especially useful for adjacent time windows:
- First session: `[540, 600)`
- Second session: `[600, 660)`

The minute 600 belongs to the second session only. There is no overlap and no gap between the intervals.

The same idea appears in array indexing. A range of array positions from index 2 up to index 5, excluding 5, contains indices 2, 3, and 4. Its length is simply `5 - 2`.

## 11. Real Systems Where Boundary Reasoning Appears

- **Age eligibility:** Whether a person qualifies at exactly the minimum age.
- **Pricing slabs:** Whether a value at a threshold belongs to the lower or upper price tier.
- **Scheduling:** Whether an event at the closing timestamp is accepted.
- **Rate limits:** Whether the request at the exact quota limit is permitted.
- **Temperature and pressure controls:** Whether readings exactly at approved limits are safe.
- **Pagination and arrays:** Inclusive and exclusive index ranges.
- **Time windows:** Assigning events to exactly one adjacent interval.

## 12. Transferable Lessons

For every range-based requirement:
1. Write down the lower and upper limits.
2. Decide endpoint inclusion independently.
3. Translate each endpoint into its own comparison.
4. Combine the comparisons with the correct Boolean operator.
5. Test just below, exactly at, and just above each boundary.

This method works regardless of whether the range represents a battery percentage, time, age, score, price, temperature, or index.

## 13. What to Learn Next

After boundary conditions, practise:
- Multiple adjacent intervals.
- Nested `if-else` conditions.
- Piecewise rules and threshold slabs.
- Detecting gaps and overlaps between ranges.
- Boundary-value analysis in software testing.
- Half-open intervals in arrays, timestamps, and scheduling.
