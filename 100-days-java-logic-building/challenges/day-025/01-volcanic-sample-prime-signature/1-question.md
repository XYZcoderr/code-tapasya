# The Volcanic Sample's Prime Signature

**Day 25 — Prime Factorization**  
**Primary Problem**

## The story

The Aether Geology Lab studies rock fragments collected near an active volcanic ridge. Each fragment receives a positive integer composition code. The code is not a chemical formula; it is a compact numerical fingerprint used by the lab's analysis pipeline. Before the fragment is catalogued, the pipeline decomposes the code into its prime building blocks. The scientists need the prime factors in non-decreasing order, with repeated factors included. For example, a code of 360 must be represented by 2, 2, 2, 3, 3, and 5 because their product reconstructs 360. Your task is to produce this prime signature.

## Problem statement

Given an integer N greater than or equal to 2, print its prime factorization as a sequence of prime factors in non-decreasing order. Include a prime factor as many times as it appears in the factorization.

For example, 360 = 2 × 2 × 2 × 3 × 3 × 5, so the output must contain `2 2 2 3 3 5`.

You must not store all prime factors in an array, list, or other collection. Print each factor as it is discovered.

## Input format

A single integer N.

## Output format

Print all prime factors of N in non-decreasing order, separated by a single space. Include repeated factors. Do not print a leading or trailing space.

## Constraints

2 ≤ N ≤ 2,147,483,647

## Examples

### Example 1

**Input**
```text
360
```

**Output**
```text
2 2 2 3 3 5
```

**Explanation:** 360 = 2 × 2 × 2 × 3 × 3 × 5. Repeated prime factors must be printed repeatedly.

### Example 2

**Input**
```text
84
```

**Output**
```text
2 2 3 7
```

**Explanation:** 84 = 2 × 2 × 3 × 7.

### Example 3

**Input**
```text
13
```

**Output**
```text
13
```

**Explanation:** 13 is already prime, so its prime factorization contains only itself.

### Example 4

**Input**
```text
49
```

**Output**
```text
7 7
```

**Explanation:** 49 = 7 × 7. The same prime factor appears twice.

### Example 5

**Input**
```text
2
```

**Output**
```text
2
```

**Explanation:** 2 is the smallest prime number and is already fully factorized.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int remaining = scanner.nextInt();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- A prime factor is a prime number that divides the input.
- Prime factors are counted with multiplicity in the primary problem.
- Every input is at least 2, so a prime factorization exists and contains at least one prime factor.
- Print only the required output; do not add labels or explanatory text.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem tests whether you can compute the prime factorization of `N` in `O(√N)` time using trial division, dividing out each factor completely and handling any remaining prime factor `> 1`.

</details>
