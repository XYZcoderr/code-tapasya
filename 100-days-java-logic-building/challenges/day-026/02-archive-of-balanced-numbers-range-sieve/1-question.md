# The Archive of Balanced Numbers

**Day 26 — Perfect and Special Numbers**  
**Challenge Extension**

## The story

The Meridian Institute is restoring a lost astronomical archive. Each catalogue entry is identified by a positive integer, and the archivists are searching for entries whose number is exactly balanced by the sum of its proper divisors. Checking every entry independently would repeat much of the same divisor work. The archive team wants a range report for every identifier from L through R, inclusive. Design the audit so that each possible proper divisor contributes to all identifiers it divides, rather than recomputing every divisor sum from scratch. Report every perfect number in the requested range in ascending order.

## Problem statement

A positive integer is perfect when it equals the sum of all its positive proper divisors.

Given two integers L and R, find every perfect number in the inclusive range [L, R].

Use a divisor-sum sieve:
- Create an array `sum` whose index represents a number.
- For each possible proper divisor d, add d to every multiple of d that is strictly greater than d.
- After building the sums, output each number x in [L, R] for which sum[x] equals x.

Print the perfect numbers in ascending order, separated by single spaces. If there are none, print `NONE`.

## Input format

Two integers L and R, separated by a space.

## Output format

Print all perfect numbers in the inclusive range [L, R] in ascending order, separated by single spaces. If the range contains no perfect number, print `NONE`.

## Constraints

1 ≤ L ≤ R ≤ 1,000,000

## Examples

### Example 1

**Input**
```text
1 30
```

**Output**
```text
6 28
```

**Explanation:** The perfect numbers in this range are 6 and 28.

### Example 2

**Input**
```text
7 27
```

**Output**
```text
NONE
```

**Explanation:** Neither 6 nor 28 is in the inclusive range from 7 to 27.

### Example 3

**Input**
```text
1 500
```

**Output**
```text
6 28 496
```

**Explanation:** The perfect numbers not exceeding 500 are 6, 28, and 496.

### Example 4

**Input**
```text
28 28
```

**Output**
```text
28
```

**Explanation:** The range contains exactly one value, and 28 is perfect.

### Example 5

**Input**
```text
29 100
```

**Output**
```text
NONE
```

**Explanation:** The next perfect number after 28 is 496, outside this range.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int left = scanner.nextInt();
        int right = scanner.nextInt();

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

This problem tests whether you can precompute proper-divisor sums across a range `[left, right]` in `O(R log R)` time using a divisor-sum sieve and print all perfect numbers (or `NONE`).

</details>
