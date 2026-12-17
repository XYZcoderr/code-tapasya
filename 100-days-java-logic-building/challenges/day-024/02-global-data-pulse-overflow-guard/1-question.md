# The Global Data Pulse Overflow Guard

**Day 24 — Least Common Multiple**  
**Challenge Extension**

## The story

A distributed telemetry platform receives heartbeat signals from two remote data centers. The first center emits a health pulse every A nanoseconds, while the second emits one every B nanoseconds. The monitoring service must calculate the first positive timestamp offset at which both pulse schedules align. Unlike the station's classroom calculator, this service accepts full positive 64-bit interval values. Their least common multiple may be larger than the largest value a signed 64-bit integer can represent. Returning a wrapped, negative, or otherwise corrupted timestamp would be dangerous: downstream systems could schedule a false synchronization event. Compute the LCM exactly when it fits in a signed 64-bit integer, and detect when it cannot be represented.

## Problem statement

Given two positive signed 64-bit integers A and B, calculate their least common multiple using the relationship between LCM and GCD.

If the exact LCM is at most Long.MAX_VALUE, print it. Otherwise, print `OVERFLOW`.

Your implementation must not overflow while calculating the GCD or while checking the multiplication. In particular, divide by the GCD before multiplying, and use a division-based overflow check before performing the product.

## Input format

Two positive signed 64-bit integers A and B, separated by a space.

## Output format

Print the exact LCM as a positive integer if it fits in a signed 64-bit integer. Otherwise, print `OVERFLOW`.

## Constraints

1 ≤ A, B ≤ 9,223,372,036,854,775,807 (Long.MAX_VALUE)

## Examples

### Example 1

**Input**
```text
12 18
```

**Output**
```text
36
```

**Explanation:** gcd(12, 18) = 6. The LCM is (12 / 6) × 18 = 36.

### Example 2

**Input**
```text
9223372036854775807 1
```

**Output**
```text
9223372036854775807
```

**Explanation:** The LCM is the maximum signed 64-bit value and is representable.

### Example 3

**Input**
```text
3037000500 3037000501
```

**Output**
```text
OVERFLOW
```

**Explanation:** The values are coprime. Their product is 9,223,372,037,000,248,500, which exceeds Long.MAX_VALUE, so it cannot be represented by a signed 64-bit integer.

### Example 4

**Input**
```text
9223372036854775807 2
```

**Output**
```text
OVERFLOW
```

**Explanation:** The GCD is 1, so the LCM is twice Long.MAX_VALUE and cannot fit in a signed 64-bit integer.

### Example 5

**Input**
```text
4000000000 6000000000
```

**Output**
```text
12000000000
```

**Explanation:** The GCD is 2,000,000,000. Dividing first produces a representable result.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long a = scanner.nextLong();
        long b = scanner.nextLong();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- A common multiple is an integer divisible by every supplied input.
- The least common multiple is the smallest positive common multiple.
- All input values are positive.
- Follow the exact output contract. Do not print labels or explanatory messages.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem tests whether you can compute `lcm(a, b)` for 64-bit `long` inputs while guarding against overflow using `reducedA > Long.MAX_VALUE / b` before multiplying.

</details>
