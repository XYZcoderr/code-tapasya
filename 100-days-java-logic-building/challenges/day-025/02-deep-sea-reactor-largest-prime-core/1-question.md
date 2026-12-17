# The Deep-Sea Reactor's Largest Prime Core

**Day 25 — Prime Factorization**  
**Challenge Extension**

## The story

A deep-sea research vessel runs a pressure reactor whose maintenance controller assigns every reactor cartridge a positive integer identity code. The controller must identify the largest prime component hidden inside that code. This is not the largest divisor: a composite divisor is not an acceptable answer. For example, the code 630 can be decomposed into 2 × 3 × 3 × 5 × 7, so its largest prime component is 7. The vessel has limited memory, and the controller only needs the largest prime factor, not the complete factorization. Determine that value without storing the factorization.

## Problem statement

Given an integer N greater than or equal to 2, find and print its largest prime factor.

You must not store the prime factors in an array, list, or other collection. Use factor stripping: repeatedly divide out a discovered prime factor from the working value, and keep track of the largest prime factor seen. If the value remaining after trial division is greater than 1, it is itself a prime factor and may be the largest.

## Input format

A single integer N.

## Output format

Print one integer: the largest prime factor of N.

## Constraints

2 ≤ N ≤ 2,147,483,647

## Examples

### Example 1

**Input**
```text
630
```

**Output**
```text
7
```

**Explanation:** 630 = 2 × 3 × 3 × 5 × 7. The largest prime factor is 7.

### Example 2

**Input**
```text
72
```

**Output**
```text
3
```

**Explanation:** 72 = 2 × 2 × 2 × 3 × 3. The largest prime factor is 3.

### Example 3

**Input**
```text
97
```

**Output**
```text
97
```

**Explanation:** 97 is prime, so it is its own largest prime factor.

### Example 4

**Input**
```text
49
```

**Output**
```text
7
```

**Explanation:** 49 = 7 × 7. Its largest prime factor is 7.

### Example 5

**Input**
```text
2147483647
```

**Output**
```text
2147483647
```

**Explanation:** The input is prime, so the entire number is its largest prime factor.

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

This problem tests whether you can find the largest prime factor of `N` in `O(√N)` time by dividing out smaller prime factors and checking whether the final remaining value is greater than `1`.

</details>
