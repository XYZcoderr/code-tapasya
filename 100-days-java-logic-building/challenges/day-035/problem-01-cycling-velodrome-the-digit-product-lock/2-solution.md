# Solution — Cycling Velodrome: The Digit-Product Lock

## Java implementation

```java
public class Main {
    public static void main(String[] args) {
        boolean found = false;

        for (int number = 10; number <= 99; number++) {
            int tensDigit = number / 10;
            int unitsDigit = number % 10;

            int digitProduct = tensDigit * unitsDigit;

            if (number == 2 * digitProduct) {
                System.out.println(number);
                found = true;
            }
        }

        if (!found) {
            System.out.println(-1);
        }
    }
}
```

## Algorithm

1. Start from `10`, the smallest two-digit integer.
2. Continue through `99`, the largest two-digit integer.
3. Extract the tens digit using integer division by ten.
4. Extract the units digit using remainder by ten.
5. Multiply the two digits.
6. Check whether the original number equals twice that product.
7. Print the number when the equation is true.
8. Track whether at least one solution was found.
9. Print `-1` if no solution was found.

## Why the digit extraction works

For a two-digit number `N`:

\[
a = \lfloor N/10 \rfloor
\]

\[
b = N \bmod 10
\]

For `N = 36`:

- `36 / 10 = 3`, so the tens digit is `3`.
- `36 % 10 = 6`, so the units digit is `6`.

The original number can also be reconstructed as:

\[
N = 10a+b
\]

## Why enumerate from 10 through 99?

The problem asks for every two-digit positive integer. That set contains exactly ninety candidates.

The loop covers every member of the set once:

- It starts at the smallest two-digit integer.
- It increments by one.
- It stops after the largest two-digit integer.

No two-digit candidate is skipped, and no candidate is visited twice.

## Complexity analysis

There are exactly 90 candidates. Each candidate requires a constant number of arithmetic operations.

- **Time complexity:** `O(1)` for this fixed two-digit range. More generally, it is `O(C)` where `C` is the number of candidates.
- **Auxiliary space:** `O(1)`.

The problem is deliberately small so the learner can focus on translating a rule into a correct predicate.

## Correctness proof

**Every printed number satisfies the equation.**

The program prints a number only when `number == 2 * tensDigit * unitsDigit`. The extracted values are exactly the tens and units digits of that number. Therefore every printed number satisfies the required equation.

**Every valid number is printed.**

The loop examines every integer from 10 through 99. Any valid two-digit number is therefore examined. Its extracted digits satisfy the equation, so the condition evaluates to true and the number is printed.

**No number is printed more than once.**

Each integer in the range is visited exactly once, and each iteration can print its candidate at most once. Therefore no qualifying number is duplicated.

**The output is increasing.**

Candidates are examined in increasing order, and qualifying candidates are printed immediately. Therefore the output is increasing.

## Edge cases and reasoning checks

- A units digit of zero is allowed, but such a number cannot satisfy the equation because the digit product becomes zero while the number remains positive.
- A tens digit of zero is excluded because the search starts at ten.
- The loop includes both endpoints: `10` and `99`.
- The solution prints `-1` if no candidate passes the equation.
