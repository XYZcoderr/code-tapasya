# Solution — Desert Sky Observatory: The Three-Orbit Resonators

## Approach A: Exhaustive triple enumeration

The baseline tries every strictly increasing triple:

```java
for (int x = 1; x <= n; x++) {
    for (int y = x + 1; y <= n; y++) {
        for (int z = y + 1; z <= n; z++) {
            if (x + y + z == p
                    && x * x + y * y + z * z == q) {
                System.out.println(x + " " + y + " " + z);
            }
        }
    }
}
```

This explores every possible triple exactly once because `x < y < z`.

Its worst-case candidate count is:

\[
\binom{N}{3}=O(N^3)
\]

## Approach B: Derive the third value

From:

\[
x+y+z=P
\]

derive:

\[
z=P-x-y
\]

Now only `x` and `y` need to be selected by loops.

The derived `z` must satisfy:

\[
y<z\le N
\]

Then check the square-sum equation:

\[
x^2+y^2+z^2=Q
\]

## Final Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int p = scanner.nextInt();
        int q = scanner.nextInt();

        boolean found = false;

        for (int x = 1; x <= n - 2; x++) {
            for (int y = x + 1; y <= n - 1; y++) {
                int z = p - x - y;

                if (z <= y || z > n) {
                    continue;
                }

                int squareSum = x * x + y * y + z * z;

                if (squareSum == q) {
                    System.out.println(x + " " + y + " " + z);
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No solution");
        }

        scanner.close();
    }
}
```

## Why does the reduced approach produce lexicographic order?

The outer loop visits `x` in ascending order.

For a fixed `x`, the inner loop visits `y` in ascending order.

The value `z` is uniquely derived from `x` and `y`.

Therefore, the printed triples are in lexicographic order by `(x, y, z)`.

## Complexity analysis

**Exhaustive baseline**

- Candidate triples: \(\binom{N}{3}\).
- Time: `O(N³)`.
- Auxiliary space: `O(1)` excluding output.

**Reduced search**

- The loops examine at most `O(N²)` pairs `(x,y)`.
- The third value is calculated in constant time.
- The square equation is checked in constant time.
- Time: `O(N²)`.
- Auxiliary space: `O(1)` excluding output.

The optimization removes one independent search dimension.

## Correctness proof

**Every printed triple is valid.**

The loops ensure `1 <= x < y <= N - 1`. The derived value is checked to ensure `y < z <= N`. The program prints only when both the sum equation and square-sum equation hold. Therefore, every printed triple satisfies all constraints.

**Every valid triple is generated.**

Consider any valid triple `(x,y,z)`. Its first value is considered by the outer loop, and its second value is considered by the inner loop because `x < y`. Since the triple satisfies `x + y + z = P`, the derived value `P - x - y` equals its actual third value. The bounds check passes because `y < z <= N`. The square-sum check also passes, so the triple is printed.

**No triple is printed twice.**

Each pair `(x,y)` is visited exactly once. The sum equation determines exactly one `z` for each pair. Therefore, no triple can be generated more than once.

**Output is lexicographically ordered.**

The outer and inner loops both increase monotonically. Since `z` is uniquely determined for each pair, the output follows lexicographic order.

## Edge cases

- `N = 3`: at most one triple can be considered.
- `P` too small or too large: no triple may satisfy the sum equation.
- `Q` too small or too large: the second equation rejects all candidates.
- Derived `z <= y`: violates strict ordering.
- Derived `z > N`: exceeds the permitted range.
- No valid triple: print `No solution`.
