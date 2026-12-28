# Glasshouse Architects: The Solar Frame Audit

## Story

An architectural studio is designing triangular support frames for a glasshouse roof. Each frame must be a right triangle made from three integer-length support beams.

The construction team has two constraints:

- The longest beam, the hypotenuse, cannot exceed the workshop's maximum cutting length `H`.
- The total length of all three beams must equal a specified perimeter `P`.

A frame is acceptable only when its side lengths satisfy the Pythagorean theorem and the perimeter requirement at the same time.

The architects need every frame design that meets both constraints. If there is no such design, they need an explicit confirmation that no frame can be built with the supplied measurements.

## Problem statement

Given two positive integers `H` and `P`, find every triple of positive integers `(a, b, c)` such that:

1. `1 <= a <= b < c`.
2. `c <= H`.
3. `a² + b² = c²`.
4. `a + b + c = P`.

Here, `c` is the hypotenuse and `P` is the exact perimeter.

Print all matching triples in increasing order of `c`, then increasing order of `a`, then increasing order of `b`.

If no triple satisfies all conditions, print `-1`.

## Input format

One line contains two space-separated integers:

```text
H P
```

## Output format

For every matching triple, print one line:

```text
a b c
```

If no triple exists, print:

```text
-1
```

## Constraints

- `1 <= H <= 500`
- `3 <= P <= 1500`
- `a`, `b`, and `c` are positive integers.
- `a <= b < c`.
- The hypotenuse must not exceed `H`.
- The perimeter must equal `P` exactly.
- Primitive and non-primitive triples are both allowed.
- Every distinct triple must be printed exactly once.

## Example 1

**Input**
```text
20 12
```

**Output**
```text
3 4 5
```

**Explanation**

The triple `(3, 4, 5)` satisfies:

\[
3^2+4^2=5^2
\]

and its perimeter is:

\[
3+4+5=12
\]

Its hypotenuse is five, which does not exceed twenty.

## Example 2

**Input**
```text
30 30
```

**Output**
```text
5 12 13
```

**Explanation**

The triple `(5, 12, 13)` satisfies the right-angle equation:

\[
25+144=169
\]

Its perimeter is:

\[
5+12+13=30
\]

Other right-triangle triples with hypotenuse at most thirty do not have perimeter thirty.

## Example 3

**Input**
```text
10 13
```

**Output**
```text
-1
```

**Explanation**

The only Pythagorean triple with hypotenuse at most ten is `(3, 4, 5)` and its perimeter is twelve. No triple has the required perimeter thirteen.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int limit = scanner.nextInt();
        int targetPerimeter = scanner.nextInt();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- The perimeter must equal `P`, not merely be less than or equal to it.
- The hypotenuse must be at most `H`.
- Both the Pythagorean relationship and perimeter condition must hold.
- Non-primitive triples are allowed.
- The shorter sides must be ordered so that `a <= b`.
- The program must print every match, not just the first one.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This challenge adds a second constraint to a mathematical search:

1. Enumerate candidate triples.
2. Check the right-angle relationship.
3. Check the exact perimeter.
4. Enforce the hypotenuse bound.
5. Return all candidates satisfying every condition.

It teaches how multiple independent conditions combine into one validity rule.

</details>
