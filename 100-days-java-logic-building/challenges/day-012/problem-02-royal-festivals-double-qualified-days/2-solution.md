# Solution — The Royal Festival's Double-Qualified Days

## Approach: Count only when both conditions are true

Traverse every integer from `L` through `R`.

For each current number:

1. Check whether it is divisible by `A`.
2. Check whether it is divisible by `B`.
3. Increment the counter only if both checks are true.

### Java solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long l = scanner.nextLong();
        long r = scanner.nextLong();
        long a = scanner.nextLong();
        long b = scanner.nextLong();

        long count = 0;

        for (long number = l; number <= r; number++) {
            if (number % a == 0 && number % b == 0) {
                count++;
            }
        }

        System.out.println(count);

        scanner.close();
    }
}
```

## Understanding the condition

The operator `&&` means logical AND.

The complete condition is true only when:

- `number % a == 0` is true, and
- `number % b == 0` is true.

If either condition is false, the number is not counted.

## Complexity analysis

Let:

$
M = R - L + 1
$

- **Time complexity:** $1$. Every integer in the range is inspected once, with two constant-time divisibility checks.
- **Auxiliary space complexity:** `O(1)`. Only a fixed number of variables are maintained.

## Correctness argument

Initially, `count = 0`, correctly representing that no values have been processed.

For each integer in `[L, R]`, the program evaluates both divisibility conditions. It increments the counter if and only if both are true. Therefore, after processing any prefix of the range, the counter equals the number of values in that prefix divisible by both `A` and `B`.

The loop includes every integer from `L` through `R`. Consequently, when the loop terminates, the counter equals the required number of double-qualified values.

## Why not use OR?

The requirement says that both teams must be available. Logical OR would accept a day when either team is available, even if the other is not.

For example, with `A = 2` and `B = 3`, the number `8` is divisible by `2` but not by `3`. It must not be counted. The `&&` condition correctly rejects it.
