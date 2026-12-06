# Solution — The Kingdom's Eligible Harvest

## Approach: Traverse, test, and count

We must inspect every integer from `L` through `R`. For each integer, test whether it is divisible by `K`. If it is, increase the count by one.

This is conditional counting.

### Java solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long l = scanner.nextLong();
        long r = scanner.nextLong();
        long k = scanner.nextLong();

        long count = 0;

        for (long number = l; number <= r; number++) {
            if (number % k == 0) {
                count++;
            }
        }

        System.out.println(count);

        scanner.close();
    }
}
```

## Why this works

- `number` begins at `L`.
- The condition `number <= r` makes the upper endpoint inclusive.
- `number++` moves to the next integer.
- `number % k == 0` checks divisibility.
- `count++` records one additional qualifying integer.

The counter is initialized before the loop so that its value is preserved across iterations.

## Complexity analysis

Let:

$
M = R - L + 1
$

There are exactly `M` integers in the inclusive range.

- **Time complexity:** $1$, because each integer is inspected once.
- **Auxiliary space complexity:** `O(1)`, because the algorithm stores only the current integer, the inputs, and the counter.

## Correctness argument

Before the loop begins, `count = 0`, which is the number of qualifying values among the values processed so far: none.

For each current value:

- If it is divisible by `K`, the algorithm increments `count` exactly once.
- Otherwise, it leaves `count` unchanged.

Thus, after each iteration, `count` equals the number of qualifying values among all integers processed so far.

The loop processes every integer from `L` through `R`, inclusive. Therefore, when it terminates, `count` is exactly the number of integers in the required range divisible by `K`.

## Important distinction: counting is not summing

If the qualifying values are `2, 4, 6`, their **count** is `3`, while their **sum** is `12`.

This problem asks for the number of qualifying values, so the correct operation is `count++`, not `sum = sum + number`.
