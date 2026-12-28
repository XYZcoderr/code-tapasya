# Volcanic Sensor Array: The Product-Signature Hunt

## Story

A volcanic observatory deploys small sensor tags around an active crater. Every tag is identified by a fixed-length decimal number. During a hardware audit, engineers discover that some tags have a special mathematical signature: the tag number is equal to a calibration multiplier times the product of all its decimal digits.

For example, if a three-digit tag has digits `a`, `b`, and `c`, its signature rule is:

\[
N=K\times a\times b\times c
\]

The observatory can change both the required number of digits and the multiplier `K`. It needs a program that finds every tag satisfying the rule.

A candidate containing digit zero has a digit product of zero. Since every candidate is a positive fixed-length integer, such a candidate cannot satisfy the equation when `K` is positive. Your program must handle that naturally rather than treating zero as a special valid tag.

## Problem statement

You are given:

- `L`: the required number of digits.
- `K`: a positive calibration multiplier.

Find every positive integer `N` that:

1. Has exactly `L` decimal digits.
2. Satisfies:

\[
N=K\times productOfDigits(N)
\]

where `productOfDigits(N)` is the product of every decimal digit in `N`.

Print all qualifying numbers in increasing order.

If no number satisfies the equation, print `-1`.

## Input format

One line contains two space-separated integers:

```text
L K
```

## Output format

Print every qualifying number on its own line, in increasing numeric order.

If there are no qualifying numbers, print:

```text
-1
```

## Constraints

- `1 <= L <= 6`
- `1 <= K <= 1000`
- `N` must be a positive integer with exactly `L` digits.
- Digit repetition is allowed.
- Leading zero is not allowed.
- The product of digits is computed using all `L` digits.
- Use a numeric type capable of safely storing the candidate and the digit-product multiplication under the given constraints.

## Examples

### Example 1

**Input**
```text
2 2
```

**Output**
```text
36
```

**Explanation**

For `36`, the product of its digits is `3 × 6 = 18`.

Multiplying by `K = 2` gives `2 × 18 = 36`, which equals the original number.

No other two-digit number satisfies the equation.

### Example 2

**Input**
```text
3 1
```

**Output**
```text
-1
```

**Explanation**

The candidate must equal the product of its three digits. A three-digit number is at least 100, while the product of three decimal digits is at most `9 × 9 × 9 = 729`. That bound alone does not prove there is no solution, so the candidates must be checked. The exhaustive search finds no three-digit number satisfying the equation.

### Example 3

**Input**
```text
1 1
```

**Output**
```text
1
2
3
4
5
6
7
8
9
```

**Explanation**

For a one-digit number `N`, its digit product is simply `N`. With `K = 1`, the equation `N = 1 × N` holds for every one-digit positive integer.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int length = scanner.nextInt();
        long multiplier = scanner.nextLong();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- `L` is the number of decimal digits, not the number of characters in an input string.
- The candidate range is from `10^(L-1)` through `10^L - 1`.
- The multiplier `K` is positive.
- Repeated digits are allowed.
- A zero digit makes the digit product zero, so a positive candidate cannot satisfy the equation.
- Print every solution, not just the first one.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem generalizes a two-digit digit equation to an arbitrary fixed number of digits.

You must:

1. Enumerate the complete fixed-length candidate range.
2. Extract all digits of each candidate.
3. Compute their product.
4. Compare the candidate with the product multiplied by `K`.
5. Print every match in increasing order.

It also introduces a useful search habit: derive mathematical bounds before or during enumeration, but do not apply a bound unless it is logically proven.

</details>
