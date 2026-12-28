# Solution — Canyon Cartographers: The Right-Angle Expedition

## Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int limit = scanner.nextInt();
        boolean found = false;

        for (int c = 1; c <= limit; c++) {
            long cSquared = (long) c * c;

            for (int a = 1; a < c; a++) {
                long aSquared = (long) a * a;

                for (int b = a; b < c; b++) {
                    long sumOfSquares = aSquared + (long) b * b;

                    if (sumOfSquares == cSquared) {
                        System.out.println(a + " " + b + " " + c);
                        found = true;
                    }
                }
            }
        }

        if (!found) {
            System.out.println(-1);
        }

        scanner.close();
    }
}
```

## Algorithm

1. Read the maximum allowed hypotenuse `H`.
2. Enumerate `c` from `1` through `H`.
3. For each `c`, enumerate `a` from `1` through `c - 1`.
4. For each `a`, enumerate `b` from `a` through `c - 1`.
5. Calculate `a² + b²` using `long` arithmetic.
6. Compare the sum with `c²`.
7. If they are equal, print `(a, b, c)` and mark that a solution was found.
8. After the search, print `-1` if no triple was found.

## Why these loop boundaries matter

The required ordering is:

\[
1\leq a\leq b<c
\]

The loops encode that ordering directly:

- `a` starts at one.
- `b` starts at `a`, so `b` can never be smaller than `a`.
- Both shorter sides remain smaller than `c`.
- `c` is the outer loop, so output is ordered by hypotenuse.

Because `a <= b`, the program never prints both `(3, 4, 5)` and `(4, 3, 5)`.

## Why use `long` for squares?

The expression `a * a` is evaluated using the type of `a`. If `a` is an `int`, multiplication happens as integer arithmetic before any later conversion.

The implementation explicitly converts before multiplication:

```java
long cSquared = (long) c * c;
```

This is a safe habit for mathematical expressions involving squares and products. It also makes the intended arithmetic range explicit.

## Complexity analysis

Let `H` be the maximum hypotenuse.

The outer loop examines at most `H` values. For each `c`, the `a` and `b` loops examine at most `O(c²)` pairs.

Therefore:

- **Time complexity:** `O(H³)` in the worst case.
- **Auxiliary space:** `O(1)`, excluding the output stream.

The upper bound `H <= 300` keeps this exhaustive search manageable.

## Correctness proof

**Every printed triple is valid.**

A triple is printed only when the loops have selected positive integers satisfying `a <= b < c`, with `c <= H`, and the equality `a² + b² = c²` holds. These are exactly the problem's validity conditions.

**Every valid triple is printed.**

Consider any valid triple `(a, b, c)`. Since `c <= H`, the outer loop reaches its value of `c`. Since `1 <= a < c`, the `a` loop reaches its value of `a`. Since `a <= b < c`, the innermost loop reaches its value of `b`. The Pythagorean equality is true, so the program prints the triple.

**No triple is printed more than once.**

Each loop visits each integer in its range exactly once. The ordering `a <= b` excludes the swapped representation. Therefore every ordered triple of side lengths is considered once at most.

**The output order is correct.**

The outer loop increases `c`. For a fixed `c`, the middle loop increases `a`. For fixed `c` and `a`, the inner loop increases `b`. This is exactly the required output order.

## Edge cases

- `H = 1`: no triple exists.
- `H = 4`: no triple exists.
- `H = 5`: the first triple `(3, 4, 5)` is found.
- `H = 10`: both `(3, 4, 5)` and `(6, 8, 10)` are found.
- Non-primitive triples such as `(6, 8, 10)` must be included.
- The boundary `c = H` must be included.
