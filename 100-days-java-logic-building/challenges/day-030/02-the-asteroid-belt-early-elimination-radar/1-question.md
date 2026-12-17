# The Asteroid Belt: Early-Elimination Radar

**Day 30 — Mathematical Synthesis**  
**Challenge Extension**

## Story

The Kepler Drift Observatory tracks candidate resonance markers for an asteroid-belt survey. Each marker must be prime, not perfect, and coprime with a reference cycle K. The first implementation checks every property for every candidate. During a high-volume scan, the team notices that every prime greater than 3 is not divisible by 2 or 3. The observatory wants a second implementation that uses this fact to eliminate impossible candidates before invoking more expensive checks. Preserve the exact qualifying set from the primary problem. Do not change what qualifies; optimize only the order and amount of computation.

## Problem statement

Given an inclusive interval [L, R] and a positive integer K, count integers X satisfying all three conditions: X is prime, X is not perfect, and gcd(X, K) = 1. Before the full checks, eliminate candidates divisible by 2 or 3, except the values 2 and 3 themselves. These two values must still be evaluated because they are prime. Every remaining candidate must still pass the exact primality, perfect-number, and coprimality checks. Print the count.

## Input format

Three integers L, R, and K separated by spaces.

## Output format

Print one integer: the number of candidates in the inclusive interval satisfying every required condition.

## Constraints

1 ≤ L ≤ R ≤ 1,000,000
1 ≤ K ≤ 2,147,483,647

## Examples

### Example 1

**Input**
```text
1 30 10
```

**Output**
```text
8
```

**Explanation:** The qualifying values are 3, 7, 11, 13, 17, 19, 23, and 29.

### Example 2

**Input**
```text
1 20 7
```

**Output**
```text
7
```

**Explanation:** The primes are 2, 3, 5, 7, 11, 13, 17, and 19; 7 is not coprime with itself.

### Example 3

**Input**
```text
2 3 6
```

**Output**
```text
0
```

**Explanation:** Both exceptional primes are evaluated and share factors with 6.

### Example 4

**Input**
```text
5 5 2
```

**Output**
```text
1
```

**Explanation:** Five qualifies.

### Example 5

**Input**
```text
24 36 5
```

**Output**
```text
2
```

**Explanation:** Twenty-nine and thirty-one qualify.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int left = scanner.nextInt();
        int right = scanner.nextInt();
        int reference = scanner.nextInt();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- The interval is inclusive.
- A prime is greater than one and has exactly two positive divisors.
- A perfect number equals the sum of its positive proper divisors, excluding itself.
- Two positive integers are coprime when their greatest common divisor is one.
- `K` is positive.
- Count a candidate only when every required condition is true.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem tests whether you can add safe early-elimination filters (skipping multiples of `2` and `3` other than `2` and `3` themselves) before running heavier number-theory checks (`isPrime`, `isPerfect`, `gcd`).

</details>
