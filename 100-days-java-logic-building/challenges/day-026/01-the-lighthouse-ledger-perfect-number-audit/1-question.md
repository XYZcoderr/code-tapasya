# The Lighthouse Ledger: Perfect Number Audit

**Day 26 — Perfect and Special Numbers**  
**Primary Problem**

## The story

Along the storm-battered coast of Vesper Bay, each lighthouse maintains a reserve ledger. The ledger assigns one positive integer to each reserve chamber. During a safety audit, engineers inspect the chamber's number by adding every positive divisor except the number itself. A chamber is considered perfectly balanced only when the total of those proper divisors equals the chamber number exactly. For instance, chamber 28 has proper divisors 1, 2, 4, 7, and 14; their sum is 28. The audit software must classify a supplied chamber number without counting the number itself as one of its proper divisors.

## Problem statement

A positive integer N is called a perfect number if it is equal to the sum of all its positive proper divisors. A proper divisor is a positive divisor smaller than the number itself.

Given a positive integer N, determine whether it is a perfect number.

Print `PERFECT` if the sum of all positive proper divisors of N equals N. Otherwise, print `NOT PERFECT`.

## Input format

A single positive integer N.

## Output format

Print exactly `PERFECT` or `NOT PERFECT`.

## Constraints

1 ≤ N ≤ 2,147,483,647

## Examples

### Example 1

**Input**
```text
6
```

**Output**
```text
PERFECT
```

**Explanation:** The proper divisors of 6 are 1, 2, and 3. Their sum is 6.

### Example 2

**Input**
```text
28
```

**Output**
```text
PERFECT
```

**Explanation:** The proper divisors are 1, 2, 4, 7, and 14. Their sum is 28.

### Example 3

**Input**
```text
12
```

**Output**
```text
NOT PERFECT
```

**Explanation:** The proper divisors are 1, 2, 3, 4, and 6. Their sum is 16, which is not 12.

### Example 4

**Input**
```text
1
```

**Output**
```text
NOT PERFECT
```

**Explanation:** The number 1 has no positive proper divisors. The empty sum is 0, not 1.

### Example 5

**Input**
```text
496
```

**Output**
```text
PERFECT
```

**Explanation:** The proper divisors are 1, 2, 4, 8, 16, 31, 62, 124, and 248. Their sum is 496.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- A positive proper divisor of `N` is a positive divisor strictly smaller than `N`.
- The number itself must never be included in its proper-divisor sum.
- The range in the challenge problem is inclusive at both ends.
- Follow the exact output contract. Do not print labels or explanations.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem tests whether you can compute the proper-divisor sum of `N` in `O(√N)` time using factor pairs, while excluding `N` itself and avoiding duplicate counting on perfect squares.

</details>
