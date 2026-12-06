# The Museum's Number Scanner

**Problem ID:** `JAVA100-D018-P01`  
**Day:** 18 of 100  
**Topic:** Digit Processing  
**Difficulty:** Beginner  
**Language:** Java

## The story

A science museum is building an interactive exhibit called **Numbers Through Time**. A visitor enters an integer, and the exhibit must display how many decimal digits it contains. The minus sign is a sign, not a digit. For example, `-5082` contains four digits, while `0` contains one digit. Build the number scanner.

## Problem statement

Given an integer `N`, determine the number of decimal digits in its ordinary base-ten representation. Do not count a possible minus sign.

## Input format

A single integer `N`.

## Output format

Print one integer: the number of decimal digits in `N`.

## Constraints

- `-2,147,483,648 <= N <= 2,147,483,647` (the Java `int` range).

## Examples

### Example 1

**Input**
```text
5082
```

**Output**
```text
4
```

**Explanation:** The digits are 5, 0, 8, and 2.

### Example 2

**Input**
```text
-730
```

**Output**
```text
3
```

**Explanation:** The minus sign is excluded.

### Example 3

**Input**
```text
0
```

**Output**
```text
1
```

**Explanation:** Zero is represented by one decimal digit.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();

        // Write your digit-counting logic here.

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

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

1. Using a `while` loop when the number of iterations depends on the input magnitude.
2. Removing the last decimal digit with integer division by `10`.
3. Handling `0` as a special one-digit case.
4. Handling negative integers, including `-2,147,483,648`, without overflow.

</details>
