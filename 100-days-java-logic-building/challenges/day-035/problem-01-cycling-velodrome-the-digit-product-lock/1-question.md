# Cycling Velodrome: The Digit-Product Lock

## Story

A cycling velodrome uses a mechanical scoreboard whose maintenance panel accepts special two-digit calibration codes. During a rebuild, the engineers discover that the lock was designed around a curious arithmetic relationship: the numeric value of a code must be exactly twice the product of its two digits.

For example, a code with tens digit `a` and units digit `b` is accepted only when:

\[
10a+b=2ab
\]

The engineers want to recover every code that satisfies this rule. They do not want guesses or a few hand-picked examples. They want a complete, ordered list of all qualifying two-digit codes.

Your task is to search the entire two-digit number range and identify every code that satisfies the equation.

## Problem statement

Find every two-digit positive integer `N` such that:

\[
N = 2 \times a \times b
\]

where:

- `a` is the tens digit of `N`.
- `b` is the units digit of `N`.
- `N = 10a + b`.
- `1 <= a <= 9`.
- `0 <= b <= 9`.

Print every qualifying number in increasing order, one per line.

If no number satisfies the equation, print `-1`.

## Input format

There is no input.

## Output format

Print every two-digit integer satisfying the equation, in increasing order.

If there is no solution, print:

```text
-1
```

## Constraints and interpretation

- Only ordinary two-digit positive integers from `10` through `99` are considered.
- The tens digit cannot be zero.
- The units digit may be zero.
- The equation uses the numeric value of the number, not the text formed by its digits.
- Every qualifying number must be printed exactly once.

## Example

**Output**
```text
36
```

**Explanation**

For `36`:

- Tens digit `a = 3`.
- Units digit `b = 6`.
- Numeric value: `10 × 3 + 6 = 36`.
- Twice the product of the digits: `2 × 3 × 6 = 36`.

Therefore, `36` satisfies the equation.

No other two-digit number satisfies the equation.

## Starter Code

```java
public class Main {
    public static void main(String[] args) {
        // No input is required for this problem.
        // Write your decision logic here.
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- Only two-digit positive integers (`10` through `99`) are candidates.
- Extract the tens digit (`number / 10`) and units digit (`number % 10`).
- Check `number == 2 * (tensDigit * unitsDigit)` and print every match in increasing order (or `-1` if none).

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This is a constrained-search problem:

1. Define the complete candidate range.
2. Extract the structural properties of each candidate.
3. Express the business rule as a mathematical predicate.
4. Test every candidate against that predicate.
5. Report every valid candidate without missing or duplicating one.

The central skill is not discovering a clever formula immediately. It is translating a rule into a precise condition and searching the complete, manageable space correctly.

</details>
