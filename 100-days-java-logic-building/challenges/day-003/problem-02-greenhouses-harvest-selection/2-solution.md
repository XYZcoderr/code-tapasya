# Solution — The Greenhouse's Harvest Selection

## Approach

Inspect every integer from `L` through `R`, including both endpoints. A candidate qualifies only when its remainder is zero for both divisors. Print each qualifying value. Track whether any value has been printed so that `NONE` can be produced for an empty result.

## Java Solution

```java
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int l = scanner.nextInt();
        int r = scanner.nextInt();
        int a = scanner.nextInt();
        int b = scanner.nextInt();

        boolean found = false;

        for (int number = l; number <= r; number++) {
            if (number % a == 0 && number % b == 0) {
                if (found) {
                    System.out.print(" ");
                }

                System.out.print(number);
                found = true;
            }
        }

        if (!found) {
            System.out.println("NONE");
        } else {
            System.out.println();
        }

        scanner.close();
    }
}
```

## Why AND?

The specification says both conditions must hold. A number divisible by `A` but not `B` is not eligible. The expression `number % a == 0 && number % b == 0` expresses exactly that requirement.

## Why `number <= r`?

The range includes `R`. Using `< r` would skip the final value and fail when the only match is at the upper endpoint.

## Why the `found` Flag?

`found` begins as false. It becomes true when a qualifying number is printed. After the loop, false means the search found no matches, so the program prints `NONE`.

The flag also controls spaces: print a space before a match only if a previous match was already printed. This avoids a trailing space.

## Complexity

Let `N = R - L + 1`.

- **Time:** `O(N)`, because every integer is checked once and each check uses two constant-time remainder operations.
- **Auxiliary space:** `O(1)`, because results are printed directly and no collection is stored.

## Correctness Argument

The loop visits every integer in the inclusive interval exactly once and in increasing order. For each candidate, it prints the value if and only if both remainders are zero. Thus every printed value is valid, and every valid value is printed. The traversal order guarantees increasing output and the single visit per candidate prevents duplicates. The `found` flag is true exactly when at least one qualifying value was printed, so `NONE` is printed exactly when the result set is empty.

## Mathematical Connection: Common Multiples

A number divisible by both `A` and `B` is a common multiple. The smallest positive common multiple is the least common multiple (LCM).

For example, the common multiples of 3 and 5 are 15, 30, 45, and so on. The least common multiple is 15.

A more advanced solution could calculate:

```text
LCM(A, B) = (A / GCD(A, B)) * B
```

and generate multiples within the range. That requires greatest common divisor, least common multiple, and careful boundary arithmetic. The direct loop is the intended beginner solution because it makes the specification visible and is efficient enough for the given constraints.

## Common Mistakes

- Using OR instead of AND.
- Using `< r` and skipping the final endpoint.
- Printing `NONE` as soon as one candidate fails.
- Stopping after the first match even though all matches are required.
- Printing a trailing space after the final match.
- Storing all results unnecessarily when direct ordered printing is sufficient.
