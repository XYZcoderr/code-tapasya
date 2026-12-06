# The Meteorologist's Digital Tally

**Problem ID:** `JAVA100-D020-P01`  
**Day:** 20 of 100  
**Topic:** Loop Invariants  
**Difficulty:** Beginner  
**Language:** Java

## The story

A remote weather station receives a long numeric observation code from its atmospheric sensors. Before the code is archived, the station displays a simple tally: the sum of every decimal digit in the code.

For example, the observation code `58304` produces the tally `20`, because `5 + 8 + 3 + 0 + 4 = 20`.

Write a program that calculates this digit sum using arithmetic operations and a loop.

## Problem statement

Given a non-negative integer `N`, calculate and print the sum of its decimal digits.

You must not convert `N` into a string or use string operations to inspect its digits.

## Input format

A single non-negative integer `N`.

## Output format

Print one integer: the sum of the decimal digits of `N`.

## Constraints

- `0 <= N <= 2,147,483,647`
- The input is a valid Java `int`.

## Examples

### Example 1

**Input**
```text
58304
```

**Output**
```text
20
```

**Explanation**

The digits are `5`, `8`, `3`, `0`, and `4`.

Their sum is `5 + 8 + 3 + 0 + 4 = 20`.

### Example 2

**Input**
```text
70009
```

**Output**
```text
16
```

**Explanation**

`7 + 0 + 0 + 0 + 9 = 16`.

### Example 3

**Input**
```text
0
```

**Output**
```text
0
```

**Explanation**

Zero has one decimal digit, and its digit sum is zero.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();

        // Write your digit-sum loop here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

1. Use a loop to process the digits.
2. Extract the last digit using the remainder operator `% 10`.
3. Remove the last digit using integer division by `10`.
4. Do not convert the number into a string.
5. Handle `0` correctly.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

- How a number can be processed one digit at a time.
- How `% 10` and `/ 10` work together.
- How to maintain a loop invariant while processing a changing value.
- How to reason about termination: each iteration removes one decimal digit.

</details>
