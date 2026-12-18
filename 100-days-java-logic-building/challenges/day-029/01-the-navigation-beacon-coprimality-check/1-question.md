# The Navigation Beacon: Coprimality Check

**Day 29 — Coprimality**  
**Primary Problem**

## Story

The Pelagos ocean-navigation network assigns each autonomous buoy a positive integer channel identifier. Two buoys can share a synchronization cycle without a smaller repeating alignment only when their identifiers have no common positive divisor other than 1. The network calls such a pair coprime. Before a pair of buoys is allowed to join the same synchronization group, the controller must verify this mathematical condition. You are building that validation step. The identifiers can be large, so checking every possible divisor is not an acceptable design; use the Euclidean algorithm to determine their greatest common divisor.

## Problem statement

Two positive integers A and B are called coprime if their greatest common divisor is exactly 1.

Given A and B, determine whether they are coprime.

Use the Euclidean algorithm to calculate the greatest common divisor. Print `COPRIME` if the greatest common divisor is 1. Otherwise, print `NOT COPRIME`.

## Input format

Two positive integers A and B separated by a space.

## Output format

Print exactly `COPRIME` or `NOT COPRIME`.

## Constraints

1 ≤ A, B ≤ 2,147,483,647

## Examples

### Example 1

**Input**
```text
14 25
```

**Output**
```text
COPRIME
```

**Explanation:** The greatest common divisor of 14 and 25 is 1, so they are coprime.

### Example 2

**Input**
```text
18 24
```

**Output**
```text
NOT COPRIME
```

**Explanation:** Both numbers are divisible by 6, so their greatest common divisor is not 1.

### Example 3

**Input**
```text
1 999
```

**Output**
```text
COPRIME
```

**Explanation:** The greatest common divisor of 1 and any positive integer is 1.

### Example 4

**Input**
```text
35 64
```

**Output**
```text
COPRIME
```

**Explanation:** 35 = 5 × 7 and 64 = 2 × 2 × 2 × 2 × 2 × 2. They share no prime factor.

### Example 5

**Input**
```text
81 153
```

**Output**
```text
NOT COPRIME
```

**Explanation:** Both numbers are divisible by 9.

### Example 6

**Input**
```text
17 17
```

**Output**
```text
NOT COPRIME
```

**Explanation:** The greatest common divisor of a positive integer with itself is that integer, which is 17 here.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long first = scanner.nextLong();
        long second = scanner.nextLong();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- Two positive integers are coprime if their greatest common divisor is exactly 1.
- The greatest common divisor is the largest positive integer that divides both inputs.
- All input values are positive.
- In the range problem, both endpoints are included.
- Output must match the required format exactly.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem tests whether you can determine coprimality of two 64-bit integers in `O(log(min(a, b)))` time by checking `gcd(first, second) == 1` using the Euclidean algorithm.

</details>
