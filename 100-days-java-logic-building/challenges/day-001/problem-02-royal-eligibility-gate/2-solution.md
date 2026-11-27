# Solution — The Royal Eligibility Gate

## Approach

We need to classify one integer relative to an inclusive interval.

Let:

- `registrationNumber` be the value being checked.
- `lowerLimit` be the first permitted value.
- `upperLimit` be the last permitted value.

There are three possible outcomes:

1. If the registration number is smaller than the lower limit, it is below the interval.
2. If the registration number is greater than the upper limit, it is above the interval.
3. Otherwise, it lies within the interval, including either endpoint.

## Java Solution

```java
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int registrationNumber = scanner.nextInt();
        int lowerLimit = scanner.nextInt();
        int upperLimit = scanner.nextInt();

        if (registrationNumber < lowerLimit) {
            System.out.println("BELOW_RANGE");
        } else if (registrationNumber > upperLimit) {
            System.out.println("ABOVE_RANGE");
        } else {
            System.out.println("ELIGIBLE");
        }

        scanner.close();
    }
}
```

## Alternative: Express the Inclusive Condition Directly

The eligibility rule can also be written as:

```java
if (registrationNumber >= lowerLimit && registrationNumber <= upperLimit) {
    System.out.println("ELIGIBLE");
} else if (registrationNumber < lowerLimit) {
    System.out.println("BELOW_RANGE");
} else {
    System.out.println("ABOVE_RANGE");
}
```

Both approaches are correct under the stated constraint `lowerLimit <= upperLimit`.

The first solution is a useful example of reasoning by elimination: once the value is neither below nor above the interval, it must be inside it.

## Complexity Analysis

- **Time Complexity:** `O(1)` — a fixed number of comparisons is performed.
- **Auxiliary Space Complexity:** `O(1)` — only three integer variables are stored.

## Correctness Reasoning

The interval is valid because `lowerLimit <= upperLimit`.

- If the registration number is less than the lower limit, it is outside and below the interval.
- Otherwise, if it is greater than the upper limit, it is outside and above the interval.
- If neither condition is true, the value is at least the lower limit and at most the upper limit. Therefore, it belongs to the inclusive interval.

The three outcomes are mutually exclusive and cover every possible registration number. Thus, the program prints exactly the required classification.

## Why the Conditions Are Complete

The constraints guarantee `lowerLimit <= upperLimit`. For any `registrationNumber`, either it is less than `lowerLimit`, greater than `upperLimit`, or neither. In the last case, it is at least `lowerLimit` and at most `upperLimit`, so it lies in the inclusive interval. These outcomes cannot overlap for a valid interval, and exactly one status is printed.

## Complexity

The program performs at most two comparisons, regardless of the values, so the running time is `O(1)`. It stores three input integers and a fixed amount of scanner and control-flow state, so auxiliary space is `O(1)`.
