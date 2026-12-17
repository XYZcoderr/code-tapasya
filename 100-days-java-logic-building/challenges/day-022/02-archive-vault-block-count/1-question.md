# The Archive Vault's Block-Size Audit

**Day 22 — Divisor Enumeration**  
**Challenge Extension**

## The story

The Meridian Deep Archive stores each sealed record in a vault whose capacity is measured in indivisible data cells. A maintenance audit asks a deceptively simple question: how many different positive block sizes divide the vault capacity exactly? A block size is valid only when the capacity can be split into an integer number of equally sized blocks with no remainder. The audit report needs the count, not the list of block sizes. The vault controller has limited memory, so it must count valid sizes directly without building or storing a collection.

## Problem statement

Given a positive integer N, determine how many positive divisors N has. A positive integer D is a divisor of N when N % D == 0. Print the total count as a single integer.

Your solution must use factor-pair reasoning and must not store the divisors in an array, list, or other collection.

## Input format

A single positive integer N.

## Output format

Print one integer: the number of distinct positive divisors of N.

## Constraints

1 ≤ N ≤ 2,147,483,647

## Examples

### Example 1

**Input**
```text
36
```

**Output**
```text
9
```

**Explanation:** The positive divisors are 1, 2, 3, 4, 6, 9, 12, 18, and 36. There are 9 distinct values.

### Example 2

**Input**
```text
13
```

**Output**
```text
2
```

**Explanation:** 13 is prime, so it has exactly two positive divisors: 1 and 13.

### Example 3

**Input**
```text
49
```

**Output**
```text
3
```

**Explanation:** The positive divisors are 1, 7, and 49. The square root 7 must be counted once.

### Example 4

**Input**
```text
1
```

**Output**
```text
1
```

**Explanation:** The only positive divisor of 1 is 1.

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

- A positive divisor of `N` is a positive integer `D` for which `N % D == 0`.
- Every input is positive, so the set of positive divisors is finite.
- Divisors are distinct values; a perfect-square root is counted or printed once.
- The output format is exact. Do not add explanatory text to program output.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem tests whether you can count all positive divisors of `N` in `O(√N)` time and `O(1)` space by adding `2` for each distinct factor pair `(d, N / d)` and `1` when `d == N / d`.

</details>
