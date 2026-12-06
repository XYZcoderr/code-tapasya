# The Palindrome Checkpoint

**Problem ID:** `JAVA100-D019-P02`  
**Day:** 19 of 100  
**Topic:** Repeated Transformations  
**Difficulty:** Beginner  
**Language:** Java

## The story

A quality-control checkpoint at a digital ticketing company assigns numeric verification codes to batches of printed tickets. A code is accepted as symmetric when it reads the same from left to right and right to left. For example, `7337` is symmetric, while `7307` is not.

The checkpoint receives a signed integer and must decide whether its decimal digits form a palindrome. The company defines negative codes as invalid for this check because the minus sign appears only on the left and has no matching position on the right. Zero is valid because it reads the same in both directions.

Build the validation routine using arithmetic digit processing. Do not convert the number into a string.

## Input format

A single signed integer `N`.

## Output format

Print `YES` if `N` is a non-negative decimal palindrome; otherwise print `NO`.

## Constraints

- `-2,147,483,648 <= N <= 2,147,483,647`
- Do not convert the input to a string or character array.

## Examples

### Example 1
**Input**
```text
7337
```
**Output**
```text
YES
```
Explanation: The digits read `7, 3, 3, 7` in both directions.

### Example 2
**Input**
```text
7307
```
**Output**
```text
NO
```
Explanation: Its reversed value is `7037`, which differs from the original.

### Example 3
**Input**
```text
-121
```
**Output**
```text
NO
```
Explanation: Negative values are invalid by the stated rule.

### Example 4
**Input**
```text
0
```
**Output**
```text
YES
```
Explanation: Zero reads the same in both directions.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();

        // Write your arithmetic-only palindrome check here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- Negative values must return `NO`.
- Zero is a valid palindrome.
- A one-digit non-negative integer is always a palindrome.
- Do not use string conversion or character arrays.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

1. Preserving the original input value while mutating a working copy.
2. Reversing a non-negative integer using `% 10` and `/ 10`.
3. Using `long` for the reversed value to avoid `int` overflow on large inputs.
4. Handling negative inputs and `0` according to the specification.

</details>
