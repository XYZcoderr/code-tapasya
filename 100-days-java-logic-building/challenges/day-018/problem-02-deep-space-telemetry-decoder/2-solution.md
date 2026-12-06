# Solution — The Deep-Space Telemetry Decoder

## Core idea

Repeated integer division by 10 removes the rightmost decimal digit. Count one removal per loop iteration. For every nonzero integer, the value eventually becomes zero.

Handle zero before the loop: its representation contains one digit, but a `while (number != 0)` loop would execute zero times for input zero.

Negative values work without converting them to positive. Java integer division truncates toward zero, so `-730 / 10` becomes `-73`, then `-7`, then `0`. Do not negate the input: `-2147483648` has no positive counterpart representable as a Java `int`. This also explains why `Math.abs(Integer.MIN_VALUE)` is not a safe shortcut.

## Algorithm

1. Read `N`.
2. If `N == 0`, print `1`.
3. Otherwise, initialize `count = 0`.
4. While `N != 0`, divide `N` by `10` and increment `count`.
5. Print `count`.

## Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();

        if (number == 0) {
            System.out.println(1);
        } else {
            int count = 0;

            while (number != 0) {
                number = number / 10;
                count++;
            }

            System.out.println(count);
        }

        scanner.close();
    }
}
```

## Correctness argument

For a nonzero integer, integer division by 10 removes exactly its final decimal digit. Each loop iteration performs exactly one such removal and increments the counter exactly once. The loop reaches zero only after every decimal digit has been removed. Therefore, the counter equals the number of decimal digits.

The zero case is handled separately and returns one, matching the representation `0`. The sign is never counted because the algorithm processes the signed numeric value, not its characters. The input is never negated, so the minimum Java `int` value is safe.

## Complexity

Let `d` be the number of decimal digits.

- **Time:** `O(d)`, one iteration per digit.
- **Auxiliary space:** `O(1)`, a fixed number of variables.

For a Java `int`, at most ten iterations are required.
