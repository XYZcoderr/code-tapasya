# Solution — The Signal Engineer's Compatibility Test

## Approach

The number is compatible only if every divisor divides it exactly. For each divisor, check `number % divisor == 0`. If any remainder is nonzero, the overall result must be false.

## Java Solution

```java
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();
        int k = scanner.nextInt();

        boolean compatible = true;

        for (int i = 0; i < k; i++) {
            int divisor = scanner.nextInt();

            if (number % divisor != 0) {
                compatible = false;
            }
        }

        if (compatible) {
            System.out.println("COMPATIBLE");
        } else {
            System.out.println("NOT_COMPATIBLE");
        }

        scanner.close();
    }
}
```

## Why Initialize `compatible` to True?

At the beginning, no requirement has failed. The variable means “all requirements checked so far have passed.” The first failure changes it to false. It must never become true again.

This is a universal-validation pattern: all mandatory checks must pass.

## Why AND?

For divisors 2, 3, and 7, the overall condition is:

```text
(number divisible by 2)
AND (number divisible by 3)
AND (number divisible by 7)
```

For 60, the results are `true`, `true`, and `false`. Their AND is false. OR would describe a different problem: at least one divisor matches.

## Complexity

Let `K` be the number of divisors.

- **Time:** `O(K)`, because each divisor is read and checked once.
- **Auxiliary space:** `O(1)`, because only the current divisor and a fixed number of variables are stored.

## Correctness Argument

The variable `compatible` begins as true. For each divisor, the program checks whether the remainder is zero. If any check fails, it sets the variable to false. No later check changes it back. After all divisors have been processed, the variable is true exactly when no requirement failed. This is equivalent to being divisible by every listed divisor, so the printed result is correct.

## Optional Early Exit

Once a failure is found, the answer is known. A `break` could stop checking. The submitted solution deliberately reads the full divisor list, keeping input consumption straightforward and the main teaching logic simple.

## Common Mistakes

- Using `||` instead of `&&` in the logical interpretation.
- Checking only the first divisor.
- Resetting `compatible` to true after a successful check.
- Using integer division instead of remainder.
- Assuming the last check determines the final result.

The key is preserving the word **every**.
