# Canyon Cartographers: The Right-Angle Expedition

## Story

A team of canyon cartographers is preparing a set of triangular survey routes for autonomous mapping drones. Each route uses three straight flight segments whose lengths are whole numbers of metres.

For a route to form a perfect right angle, the two shorter segments must satisfy the Pythagorean relationship with the longest segment:

\[
a^2+b^2=c^2
\]

The cartographers want every possible integer-sized right triangle whose longest side does not exceed a supplied safety limit. They need the complete collection, not just one familiar example.

To avoid reporting the same triangle in different orders, the shorter sides must be written in non-decreasing order.

## Problem statement

Given a positive integer `H`, find every triple of positive integers `(a, b, c)` such that:

1. `1 <= a <= b < c`.
2. `c <= H`.
3. `a * a + b * b = c * c`.

Here, `c` is the hypotenuse, the longest side of the right triangle.

Print each valid triple in increasing order of `c`, then increasing order of `a`, then increasing order of `b`.

If no triple exists, print `-1`.

## Input format

A single integer:

```text
H
```

## Output format

For every valid triple, print one line containing:

```text
a b c
```

The output order must be:

1. Increasing `c`.
2. For equal `c`, increasing `a`.
3. For equal `c` and `a`, increasing `b`.

If there are no valid triples, print:

```text
-1
```

## Constraints

- `1 <= H <= 300`
- `a`, `b`, and `c` must be positive integers.
- `a <= b < c`.
- The hypotenuse `c` cannot exceed `H`.
- Non-primitive triples are allowed. For example, `(6, 8, 10)` is valid even though it is a scaled version of `(3, 4, 5)`.
- Every distinct triple must be printed exactly once.

## Example 1

**Input**
```text
10
```

**Output**
```text
3 4 5
6 8 10
```

**Explanation**

For `(3, 4, 5)`:

\[
3^2+4^2=9+16=25=5^2
\]

For `(6, 8, 10)`:

\[
6^2+8^2=36+64=100=10^2
\]

Both triples satisfy the right-angle relationship, and both hypotenuses are at most ten.

## Example 2

**Input**
```text
4
```

**Output**
```text
-1
```

**Explanation**

No positive integer right triangle has a hypotenuse of four or less.

## Example 3

**Input**
```text
25
```

**Output**
```text
3 4 5
6 8 10
5 12 13
9 12 15
8 15 17
12 16 20
7 24 25
15 20 25
```

**Explanation**

The program reports every integer triple whose hypotenuse is at most 25. Notice that the output includes both primitive and non-primitive triples.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int limit = scanner.nextInt();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- The third value is always the hypotenuse.
- The first two values are ordered so that `a <= b`.
- A triple is identified by its side lengths, not by a permutation of those lengths.
- The bound applies to the hypotenuse, not to the perimeter.
- Non-primitive triples must not be discarded.
- The output must contain all valid triples and no invalid triples.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem introduces mathematical triple enumeration:

1. Define the complete candidate space.
2. Use ordering rules to avoid duplicate permutations.
3. Test a mathematical relationship.
4. Distinguish primitive triples from all integer triples.
5. Estimate the cost of nested enumeration.
6. Prove that the search covers every possible solution.

</details>
