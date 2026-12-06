# The Odometer Rewind

**Problem ID:** `JAVA100-D019-P01`  
**Day:** 19 of 100  
**Topic:** Repeated Transformations  
**Difficulty:** Beginner  
**Language:** Java

## The story

A vehicle-testing laboratory is validating odometers for a fleet of electric delivery vans. One diagnostic mode asks the technician to inspect a distance reading with its decimal digits reversed. For example, `48270` becomes `07284`; because the result is an integer, the leading zero is not retained, so the output is `7284`.

Build the diagnostic routine that reverses the decimal digits of a signed integer. Preserve the negative sign. For example, `-350` becomes `-53`. If the mathematical reversed value does not fit in Java's `int` range, print `OVERFLOW`.

## Input format

A single signed integer `N`.

## Output format

Print the reversed integer, preserving its sign. Print `OVERFLOW` if the reversed mathematical value is outside the Java `int` range.

## Constraints

`-2,147,483,648 <= N <= 2,147,483,647`

## Examples

### Example 1
**Input**
```text
48270
```
**Output**
```text
7284
```
Explanation: Reversing the digits gives `07284`, whose integer value is `7284`.

### Example 2
**Input**
```text
-350
```
**Output**
```text
-53
```
Explanation: The sign is preserved, and the reversed digits are `053`, whose integer value is `-53`.

### Example 3
**Input**
```text
0
```
**Output**
```text
0
```
Explanation: Zero remains zero.

### Example 4
**Input**
```text
1534236469
```
**Output**
```text
OVERFLOW
```
Explanation: Its reversed mathematical value is larger than the maximum Java `int`.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();

        // Write your digit-reversal and overflow-detection logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- The minus sign is not a digit.
- Leading zeroes in the reversed representation disappear because the output is numeric.
- Overflow must be detected before performing unsafe arithmetic.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

1. Extracting digits with `% 10` and removing them with `/ 10`.
2. Reconstructing a reversed integer with `reversed * 10 + digit`.
3. Detecting `Integer.MAX_VALUE` and `Integer.MIN_VALUE` overflow before it happens.
4. Handling `0`, negative numbers, and trailing zeroes.

</details>
