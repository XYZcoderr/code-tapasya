# Solution — Glasshouse Architects: The Solar Frame Audit

## Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int limit = scanner.nextInt();
        int targetPerimeter = scanner.nextInt();

        boolean found = false;

        for (int c = 1; c <= limit; c++) {
            long cSquared = (long) c * c;

            for (int a = 1; a < c; a++) {
                long aSquared = (long) a * a;

                for (int b = a; b < c; b++) {
                    long sumOfSquares = aSquared + (long) b * b;

                    if (sumOfSquares == cSquared) {
                        int perimeter = a + b + c;

                        if (perimeter == targetPerimeter) {
                            System.out.println(a + " " + b + " " + c);
                            found = true;
                        }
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

1. Read the hypotenuse limit `H` and exact target perimeter `P`.
2. Enumerate `c` from `1` through `H`.
3. Enumerate `a` from `1` through `c - 1`.
4. Enumerate `b` from `a` through `c - 1`.
5. Check whether `a² + b² = c²`.
6. Only if the Pythagorean condition passes, calculate `a + b + c`.
7. Print the triple if the perimeter equals `P`.
8. Continue searching because more than one triple may satisfy the constraints.
9. Print `-1` if no matching triple was found.

## Why check the Pythagorean condition first?

The problem requires both conditions:

- The sides form a right triangle.
- The perimeter equals the target.

The Pythagorean check establishes that the candidate is a right triangle. Only then is it useful to check the perimeter.

This is a simple validation-ordering strategy: perform one required check, and continue to the next check only if the first succeeds.

## Complexity analysis

The three loops examine at most `O(H³)` candidate combinations.

Each candidate requires a constant number of arithmetic operations.

- **Time complexity:** `O(H³)`.
- **Auxiliary space:** `O(1)`, excluding output.

The upper bound `H <= 500` is intended for this exhaustive learning exercise. The solution is a clear baseline before introducing stronger mathematical pruning.

## Correctness proof

**Every printed triple satisfies all conditions.**

A triple is printed only after the loop boundaries establish `1 <= a <= b < c <= H`, the Pythagorean equality succeeds, and its perimeter equals `P`. Therefore every printed triple is valid.

**Every valid triple is printed.**

Consider any valid triple `(a, b, c)`. Since `c <= H`, the outer loop reaches `c`. Since `1 <= a < c`, the middle loop reaches `a`. Since `a <= b < c`, the inner loop reaches `b`. Both required equalities hold by the definition of a valid triple, so the program prints it.

**No valid triple is printed more than once.**

Every combination of loop values is visited once. The condition `a <= b` ensures that the two shorter sides have one canonical order. Thus a triple is printed at most once.

**The output order is correct.**

The loops increase `c`, then `a`, then `b`. Printing matches immediately preserves the requested lexicographic order.

## Edge cases

- `H` is smaller than five: no Pythagorean triple exists.
- The target perimeter is not the perimeter of any candidate: print `-1`.
- The target matches a non-primitive triple: include it.
- The target matches more than one triple: print all of them.
- The exact perimeter must be checked with equality, not `<=`.
