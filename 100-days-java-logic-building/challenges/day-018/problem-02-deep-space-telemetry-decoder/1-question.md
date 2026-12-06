# The Deep-Space Telemetry Decoder

**Problem ID:** `JAVA100-D018-P02`  
**Day:** 18 of 100  
**Topic:** Digit Processing  
**Difficulty:** Beginner  
**Language:** Java

## The story

A deep-space probe sends numeric telemetry values to its ground station. The decoder is restricted to arithmetic: it must not convert the integer into a string or character array. The ground station needs the number of decimal digits, excluding a possible minus sign. Zero contains one digit. Build this arithmetic-only decoder.

## Problem statement

Given an integer `N`, determine the number of decimal digits in its ordinary base-ten representation. Do not count a possible minus sign.

## Input format

A single integer `N`.

## Output format

Print one integer: the number of decimal digits in `N`.

## Constraints

- `-2,147,483,648 <= N <= 2,147,483,647` (the Java `int` range).
- Do not use `String.valueOf`, `Integer.toString`, string conversion, or character arrays.

## Examples

### Example 1

**Input**
```text
-80406
```

**Output**
```text
5
```

**Explanation:** Repeated division removes one digit at a time.

### Example 2

**Input**
```text
0
```

**Output**
```text
1
```

**Explanation:** Zero is a one-digit integer.

### Example 3

**Input**
```text
-6
```

**Output**
```text
1
```

**Explanation:** The minus sign is not counted.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();

        // Write your arithmetic-only digit-counting logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- A minus sign is not a digit.
- Zero has exactly one digit.
- Zeroes inside a number count normally. For example, `5003` has four digits.
- Leading zeroes are not part of an integer's representation. Input `007` is read as integer `7`.
- Do not use `String.valueOf`, `Integer.toString`, or character arrays.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

1. Implementing digit counting purely with arithmetic (`number / 10`).
2. Using a `while` loop with `number != 0`.
3. Handling `0` and negative integers safely without `Math.abs(Integer.MIN_VALUE)` overflow.
4. Understanding `O(log10 |N|)` time and `O(1)` auxiliary space complexity.

</details>
