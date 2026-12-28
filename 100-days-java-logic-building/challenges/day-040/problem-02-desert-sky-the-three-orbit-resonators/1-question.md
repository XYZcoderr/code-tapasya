# Desert Sky Observatory: The Three-Orbit Resonators

## Story

An observatory in a remote desert is tuning three acoustic resonators used to detect faint atmospheric vibrations. Each resonator must be assigned a different positive integer frequency unit.

The engineering team has two calibration measurements:

- The sum of the three assigned values is exactly `P`.
- The sum of their squares is exactly `Q`.

To avoid interchangeable configurations, the resonator values must be strictly increasing:

\[
1 \le x < y < z \le N
\]

The observatory's original diagnostic program tries every possible triple. The team suspects this is wasteful because the sum equation already determines the third value once the first two are chosen.

Your task is to find every valid triple and understand how a mathematical relationship can reduce a cubic search to a quadratic search.

## Problem statement

Given integers `N`, `P`, and `Q`, find all integer triples `(x, y, z)` satisfying:

1. `1 <= x < y < z <= N`
2. `x + y + z = P`
3. `x*x + y*y + z*z = Q`

Print every valid triple in lexicographic order, one triple per line.

If no valid triple exists, print `No solution`.

## Input format

A single line containing three integers:

```text
N P Q
```

## Output format

For each valid triple, print:

```text
x y z
```

Print triples in lexicographic order.

If no valid triple exists, print:

```text
No solution
```

## Constraints

- `3 <= N <= 500`
- `3 <= P <= 1500`
- `3 <= Q <= 750000`
- `x`, `y`, and `z` are positive integers.
- All three values must be distinct.
- The values must be printed in strictly increasing order.

## Example 1

**Input**
```text
10 12 62
```

**Output**
```text
1 5 6
2 3 7
```

**Explanation**

Both triples have sum twelve and square sum sixty-two.

For `(1, 5, 6)`:

\[
1+5+6=12
\]

\[
1^2+5^2+6^2=1+25+36=62
\]

For `(2, 3, 7)`:

\[
2+3+7=12
\]

\[
2^2+3^2+7^2=4+9+49=62
\]

## Example 2

**Input**
```text
10 15 89
```

**Output**
```text
2 6 7
```

**Explanation**

\[
2+6+7=15
\]

\[
2^2+6^2+7^2=4+36+49=89
\]

## Example 3

**Input**
```text
5 30 400
```

**Output**
```text
No solution
```

**Explanation**

The largest possible strictly increasing triple under `N = 5` is `(3, 4, 5)`, whose sum is twelve. A sum of thirty is impossible.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int p = scanner.nextInt();
        int q = scanner.nextInt();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- The triple is represented in strictly increasing order.
- Do not print permutations of the same triple.
- Both equations must hold exactly.
- Values must not exceed `N`.
- The output must be lexicographically ordered.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

1. Compare a direct triple-loop baseline with a reduced search.
2. Derive the third value from the sum equation.
3. Use bounds to keep the derived variable in the valid range.
4. Apply the second equation as a final mathematical filter.
5. Understand why reducing one independent loop changes the search-space growth.

</details>
