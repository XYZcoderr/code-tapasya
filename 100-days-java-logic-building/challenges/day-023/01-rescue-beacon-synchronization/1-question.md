# The Rescue Beacon Synchronization

**Day 23 — Greatest Common Divisor**  
**Primary Problem**

## The story

A severe storm has separated a fleet of autonomous rescue boats across a wide coastal region. Each boat sends a short-range emergency beacon at a fixed interval. The coastal coordination center receives two interval values, A and B, measured in seconds. To synchronize a shared diagnostic test, the engineers need the largest positive time unit that can divide both intervals exactly. For example, if the intervals are 18 and 30 seconds, the largest common unit is 6 seconds: both intervals can be split into whole groups of six. Your task is to calculate this largest common divisor reliably, even when the intervals are large.

## Problem statement

Given two positive integers A and B, find their greatest common divisor (GCD): the largest positive integer that divides both A and B without leaving a remainder.

## Input format

Two positive integers A and B, separated by a space.

## Output format

Print one positive integer: the greatest common divisor of A and B.

## Constraints

1 ≤ A, B ≤ 2,147,483,647

## Examples

### Example 1

**Input**
```text
18 30
```

**Output**
```text
6
```

**Explanation:** The common positive divisors are 1, 2, 3, and 6. The largest is 6.

### Example 2

**Input**
```text
17 29
```

**Output**
```text
1
```

**Explanation:** The numbers share no positive divisor other than 1, so they are coprime.

### Example 3

**Input**
```text
42 56
```

**Output**
```text
14
```

**Explanation:** 42 = 3 × 14 and 56 = 4 × 14.

### Example 4

**Input**
```text
25 25
```

**Output**
```text
25
```

**Explanation:** A number's greatest common divisor with itself is the number.

### Example 5

**Input**
```text
1 2147483647
```

**Output**
```text
1
```

**Explanation:** The only positive divisor of 1 is 1, so the greatest common divisor must be 1.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- The greatest common divisor is the largest positive integer that divides every input exactly.
- Both inputs are positive integers.
- All required divisions in the problem are exact integer divisions.
- Print only the required output values; do not print labels or explanations.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem tests whether you can compute the Greatest Common Divisor (GCD) of two positive integers in `O(log(min(a, b)))` time using the Euclidean algorithm (`a, b = b, a % b`).

</details>
