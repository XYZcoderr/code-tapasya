# The Museum of Self-Describing Numbers

**Day 27 — Digit Properties**  
**Primary Problem**

## The story

The Helix Museum stores each artifact under a numeric catalogue code. A curious class of codes has a remarkable property: when every decimal digit is raised to the power equal to the total number of digits, and those powers are added, the result reconstructs the original code. The museum calls such a code an Armstrong number. For example, 153 has three digits and 1³ + 5³ + 3³ = 153. The museum's catalogue validator must decide whether a supplied non-negative code has this property. The digit count is part of the rule; it is not fixed at three.

## Problem statement

A non-negative integer N is an Armstrong number if the sum of each of its decimal digits raised to the power equal to the number of digits in N is exactly N.

For a number with digits d₁, d₂, ..., dₖ, the condition is:

`d₁^k + d₂^k + ... + dₖ^k = N`

A single-digit number is considered an Armstrong number because its digit count is 1 and d¹ = d.

Given N, determine whether it is an Armstrong number.

## Input format

A single non-negative integer N.

## Output format

Print exactly `ARMSTRONG` if N is an Armstrong number. Otherwise, print `NOT ARMSTRONG`.

## Constraints

0 ≤ N ≤ 1,000,000,000

## Examples

### Example 1

**Input**
```text
153
```

**Output**
```text
ARMSTRONG
```

**Explanation:** 153 has three digits. 1³ + 5³ + 3³ = 1 + 125 + 27 = 153.

### Example 2

**Input**
```text
9474
```

**Output**
```text
ARMSTRONG
```

**Explanation:** 9474 has four digits. 9⁴ + 4⁴ + 7⁴ + 4⁴ = 6561 + 256 + 2401 + 256 = 9474.

### Example 3

**Input**
```text
123
```

**Output**
```text
NOT ARMSTRONG
```

**Explanation:** 1³ + 2³ + 3³ = 36, which is not 123.

### Example 4

**Input**
```text
7
```

**Output**
```text
ARMSTRONG
```

**Explanation:** 7 has one digit, so 7¹ = 7.

### Example 5

**Input**
```text
0
```

**Output**
```text
ARMSTRONG
```

**Explanation:** 0 has one digit under the usual decimal representation, and 0¹ = 0.

### Example 6

**Input**
```text
1
```

**Output**
```text
ARMSTRONG
```

**Explanation:** Every single-digit non-negative integer satisfies the definition.

### Example 7

**Input**
```text
10
```

**Output**
```text
NOT ARMSTRONG
```

**Explanation:** 1² + 0² = 1, which is not 10.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- The input is a non-negative base-ten integer.
- The number of digits is counted from its ordinary decimal representation.
- Zero is treated as a one-digit number.
- The exponent is the digit count of the number being evaluated.
- The range in the challenge is inclusive at both endpoints.
- Output must match the required format exactly.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem tests whether you can count decimal digits (including the `0` edge case), extract each digit with `% 10` and `/ 10`, compute exact integer powers without floating-point rounding, and check the Armstrong condition.

</details>
