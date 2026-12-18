# The Volcanic Observatory: Number Fingerprint

**Day 30 — Mathematical Synthesis**  
**Primary Problem**

## Story

The Emberline Volcanic Observatory is deploying autonomous seismic relays. Before a relay identifier is accepted, it must pass three mathematical checks. It must be prime, it must not be a perfect number, and it must be coprime with a fixed network code K. The observatory receives an interval of candidate identifiers and needs the number that pass all three checks. These properties are not interchangeable: primality describes one number, while coprimality describes a relationship between two numbers. All stated conditions must hold simultaneously.

## Problem statement

Given an inclusive interval [L, R] and a positive integer K, count integers X in the interval satisfying all three conditions: (1) X is prime; (2) X is not perfect; and (3) gcd(X, K) = 1. A prime is greater than 1 and has exactly two positive divisors. A perfect number equals the sum of its positive proper divisors, excluding itself; for example, 6 = 1 + 2 + 3. Use divisor-pair enumeration for the perfect-number test, checking divisors only while divisor ≤ X / divisor. Use the Euclidean algorithm for the greatest common divisor. Print the count.

## Input format

Three integers L, R, and K separated by spaces.

## Output format

Print one integer: the number of candidates in the inclusive interval satisfying every required condition.

## Constraints

1 ≤ L ≤ R ≤ 100,000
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
1 10 6
```

**Output**
```text
2
```

**Explanation:** Only 5 and 7 are prime and coprime with 6.

### Example 3

**Input**
```text
10 20 1
```

**Output**
```text
4
```

**Explanation:** The primes are 11, 13, 17, and 19; every positive integer is coprime with 1.

### Example 4

**Input**
```text
2 2 3
```

**Output**
```text
1
```

**Explanation:** Two is prime, not perfect, and coprime with three.

### Example 5

**Input**
```text
20 30 7
```

**Output**
```text
2
```

**Explanation:** Both 23 and 29 qualify.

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

This problem tests whether you can combine multiple Phase 3 number-theory helpers (`isPrime`, `isPerfect`, and `gcd`) to filter and count qualifying integers across an inclusive range `[left, right]`.

</details>
