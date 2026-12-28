# Arctic Specimen Vault: The Square-Root Triage

## Story

An Arctic research station stores measurements from a long-running ice-core experiment. Every measurement is assigned a positive integer specimen identifier.

The research team is interested in a special class of identifiers called **triple-marked square identifiers**:

- The identifier must be a perfect square.
- The sum of its decimal digits must be divisible by `3`.

The station has received a very large interval of possible identifiers. Checking every integer and then testing whether it is a square would work, but the team wants a more intelligent inspection plan.

Your task is to list all qualifying identifiers while using a mathematical observation to avoid checking unnecessary candidates.

## Problem statement

Given two integers `L` and `R`, print every integer `x` in the inclusive interval `[L, R]` that satisfies both conditions:

1. `x` is a perfect square. In other words, there is a positive integer `k` such that `x = k * k`.
2. The sum of the decimal digits of `x` is divisible by `3`.

Print the qualifying identifiers in increasing order. If no identifier qualifies, print `-1`.

## The important mathematical observation

A positive integer is divisible by `3` if and only if the sum of its decimal digits is divisible by `3`.

If `x` is a perfect square, write:

\[
x = k^2
\]

The digit-sum condition tells us that `x` is divisible by `3`. Therefore:

\[
3 \mid k^2
\]

Since `3` is prime, this implies:

\[
3 \mid k
\]

So the square root `k` must itself be divisible by `3`.

Instead of checking every integer in `[L, R]`, we can enumerate only roots that:

- lie between the square-root boundaries of `L` and `R`, and
- are divisible by `3`.

For each such root, calculate `k * k`. Every generated square is guaranteed to satisfy the digit-sum divisibility condition.

This is the central challenge: use mathematics to reduce the candidate search space without losing any valid answer.

## Input

One line containing two space-separated integers:

`L R`

## Output

Print all qualifying identifiers in increasing order, separated by one space.

If no qualifying identifier exists, print `-1`.

## Constraints

- `1 <= L <= R <= 1,000,000,000,000`
- Both endpoints are inclusive.
- The input contains exactly two valid integers.
- All qualifying square values fit in Java's `long` type.

## Examples

### Example 1

**Input**
```text
1 100
```

**Output**
```text
9 36 81
```

**Explanation**

- `9 = 3 * 3`, and its digit sum is `9`.
- `36 = 6 * 6`, and its digit sum is `9`.
- `81 = 9 * 9`, and its digit sum is `9`.

All three digit sums are divisible by `3`.

### Example 2

**Input**
```text
10 200
```

**Output**
```text
36 81 144
```

**Explanation**

The qualifying roots are `6`, `9`, and `12`, producing `36`, `81`, and `144`.

### Example 3

**Input**
```text
2 8
```

**Output**
```text
-1
```

**Explanation**

There is no perfect square in this interval whose digit sum is divisible by `3`.

### Example 4

**Input**
```text
80 150
```

**Output**
```text
81 144
```

**Explanation**

`81 = 9 * 9` and `144 = 12 * 12`. Both satisfy the digit-sum rule.

### Example 5

**Input**
```text
9 9
```

**Output**
```text
9
```

**Explanation**

The interval contains exactly one number. It is a qualifying square, so it must be included.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long left = scanner.nextLong();
        long right = scanner.nextLong();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- Both interval endpoints are included.
- The square root must be an integer; nearby non-square values are not accepted.
- The digit sum is calculated in base ten.
- Divisibility by `3` includes zero remainder.
- The output must include every valid value in increasing order.
- Do not scan all integers from `L` to `R` in the final solution. Use the root-based enumeration described above.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

1. How to transform a search over values into a search over their mathematical representations.
2. How a divisibility property can eliminate entire groups of candidates.
3. How to derive safe lower and upper bounds for a generated candidate.
4. How to use integer square-root boundaries carefully.
5. How to prove that a reduced search still finds every valid answer.

</details>
