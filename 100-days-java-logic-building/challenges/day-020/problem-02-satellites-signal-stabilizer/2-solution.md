# Solution — The Satellite's Signal Stabilizer

## Java solution

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();

        while (number >= 10) {
            int sum = 0;
            int remaining = number;

            while (remaining > 0) {
                int digit = remaining % 10;
                sum = sum + digit;
                remaining = remaining / 10;
            }

            number = sum;
        }

        System.out.println(number);
        scanner.close();
    }
}
```

## How the two loops cooperate

### Outer loop

```java
while (number >= 10)
```

A non-negative integer has at least two digits when it is greater than or equal to 10. Therefore, this loop repeats the transformation only while another digit-sum operation is required.

### Inner loop

```java
while (remaining > 0)
```

This loop processes every digit of the current number and calculates its sum.

The separate variable `remaining` is important. It allows the inner loop to consume the digits without destroying the current value before the sum is ready.

### Apply the transformation

```java
number = sum;
```

Once all digits have been processed, the current number is replaced by its digit sum. The outer loop then checks whether another transformation is necessary.

## Complexity analysis

Let `d` be the number of decimal digits in the original input.

- Each digit-sum pass takes time proportional to the number of digits in the current value.
- The number of digits becomes much smaller after a pass.
- For a Java `int`, there are at most 10 digits, and the resulting digit sum is at most 90. A second pass produces at most 9.

The algorithm therefore takes `O(d)` time overall for this bounded integer input, with `O(1)` auxiliary space.

More generally, for an arbitrary non-negative integer represented with `d` digits, each pass costs the number of digits in its current value; the total is bounded by a geometric decrease in digit count, and is `O(d)`.

## Why `sum` is reset inside the outer loop

Every outer iteration calculates the digit sum of a new current number.

If `sum` were initialized only once before the outer loop, digits from earlier passes would remain in the accumulator. The next pass would then add new digits to an old result, which would not implement the stated transformation.

The accumulator belongs to one digit-sum pass, so it must be reset to zero for every pass.
