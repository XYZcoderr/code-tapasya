# Solution — The Aurora City's Smart Transit Fare Calculator

## Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int age = scanner.nextInt();
        int zones = scanner.nextInt();
        int card = scanner.nextInt();
        int peak = scanner.nextInt();

        if (age < 0 || age > 120 || zones < 1 || zones > 4
                || (card != 0 && card != 1)
                || (peak != 0 && peak != 1)) {
            System.out.println("INVALID_JOURNEY");
        } else {
            int baseFare;

            if (zones == 1) {
                baseFare = 10;
            } else if (zones == 2) {
                baseFare = 18;
            } else if (zones == 3) {
                baseFare = 25;
            } else {
                baseFare = 30;
            }

            int fare = baseFare;

            if (age < 12) {
                fare = fare - (fare * 50 / 100);
            } else if (age >= 60) {
                fare = fare - (fare * 30 / 100);
            }

            if (card == 1) {
                fare = fare - (fare * 10 / 100);
            }

            if (peak == 1) {
                fare = fare + (baseFare * 20 / 100);
            }

            System.out.println(fare);
        }

        scanner.close();
    }
}
```

## Why this implementation follows the policy

The validation condition is evaluated before any fare calculation. The base fare is then selected using a piecewise decision based on the number of zones.

The age discount uses an `if-else if` chain because the policy allows one age category. The travel-card discount and peak surcharge are separate steps because both can apply, and their order matters.

The program keeps `baseFare` unchanged. This is important because the peak surcharge is calculated from the original base fare, not from the discounted fare.

## Correctness argument

For invalid input, at least one validation condition is true, so the program prints `INVALID_JOURNEY` and does not calculate a fare.

For valid input:

1. The zone count is one of `1`, `2`, `3`, or `4`, so the piecewise chain selects the corresponding base fare.
2. The age chain applies the child discount, senior discount, or no age discount, exactly as specified.
3. If the card is valid, the program subtracts ten percent of the current fare.
4. If peak hours apply, the program adds twenty percent of the original base fare.
5. The final integer fare is printed.

Every operation uses integer arithmetic in the required sequence. Therefore, the program implements the specified fare policy.

## Complexity analysis

- **Time complexity:** `O(1)`. The program performs a fixed number of validations, comparisons, and arithmetic operations.
- **Auxiliary space complexity:** `O(1)`. It stores only a fixed number of integer variables.

## Important arithmetic detail

Java integer division discards the fractional part for non-negative operands. For example:

```java
9 * 10 / 100
```

evaluates to `0`, not `0.9`. This behavior is required by the problem statement.

Do not rewrite the sequence as a single combined percentage. Each discount is calculated from the current fare at that point, while the surcharge uses the original base fare.
