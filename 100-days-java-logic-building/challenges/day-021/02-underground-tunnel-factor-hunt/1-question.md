# The Underground Tunnel Factor Hunt

**Day 21 — Prime Numbers**  
**Challenge Extension**

## The story

A city is building the Meridian underground transit line. Before a tunnel segment can be sealed, its inspection code is checked by a small offline device. A code is considered structurally indivisible when it is prime. If it is composite, the device must reveal a non-trivial factor pair so the engineering team can investigate the code's construction. The device must avoid wasting time checking divisors that cannot possibly be the smallest factor.

## Problem statement

Given an integer N, classify it as prime or composite. If N is composite, print one non-trivial factor pair A and B such that A × B = N and 1 < A ≤ B < N. If N is prime, print `PRIME`. If N is less than or equal to 1, print `NOT PRIME`.

For a composite N, print `COMPOSITE` on the first line and A and B on the second line, separated by one space. Your solution must search for a factor only while the candidate divisor is at most the square root of N. In your explanation, establish why this stopping condition cannot miss a composite number.

## Input format

A single integer N.

## Output format

- If N ≤ 1, print `NOT PRIME`.
- If N is prime, print `PRIME`.
- If N is composite, print `COMPOSITE` followed by a second line containing a non-trivial factor pair A B, where A × B = N and 1 < A ≤ B < N.

## Constraints

-2,147,483,648 ≤ N ≤ 2,147,483,647

## Examples

### Example 1

**Input**
```text
35
```

**Output**
```text
COMPOSITE\n5 7
```

**Explanation:** 5 × 7 = 35. The first divisor found by an increasing search is 5.

### Example 2

**Input**
```text
49
```

**Output**
```text
COMPOSITE\n7 7
```

**Explanation:** 49 is a perfect square: 7 × 7 = 49. The square-root boundary must be included.

### Example 3

**Input**
```text
37
```

**Output**
```text
PRIME
```

**Explanation:** No integer from 2 through √37 divides 37.

### Example 4

**Input**
```text
1
```

**Output**
```text
NOT PRIME
```

**Explanation:** The input is not greater than 1, so it is neither prime nor composite.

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

- Prime numbers are defined only for integers greater than 1.
- A composite number is an integer greater than 1 that is not prime.
- Values less than or equal to 1 are neither prime nor composite.
- Follow the exact output strings and line structure shown above.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem tests whether you can distinguish prime, composite, and neither (`<= 1`), find the smallest non-trivial divisor in `O(√N)` time, and output a valid factor pair `(divisor, number / divisor)`.

</details>
