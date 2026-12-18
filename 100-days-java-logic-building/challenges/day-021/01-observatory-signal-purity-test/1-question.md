# The Observatory's Signal Purity Test

**Day 21 — Prime Numbers**  
**Primary Problem**

## The story

At the Asterion Observatory, every newly discovered pulsar is assigned a positive integer signal identifier. Before the identifier is entered into the public star catalogue, the validation console checks whether the number has exactly two positive divisors: 1 and itself. Such an identifier is called prime. An identifier with any additional positive divisor is rejected as composite. The observatory has asked you to implement this validation rule.

## Problem statement

Given an integer N, determine whether N is a prime number. A prime number is an integer greater than 1 whose only positive divisors are 1 and itself. Print `PRIME` if N is prime; otherwise, print `NOT PRIME`.

## Input format

A single integer N.

## Output format

Print exactly one line: `PRIME` when N is prime, otherwise `NOT PRIME`.

## Constraints

-2,147,483,648 ≤ N ≤ 2,147,483,647

## Examples

### Example 1

**Input**
```text
17
```

**Output**
```text
PRIME
```

**Explanation:** 17 has exactly two positive divisors: 1 and 17.

### Example 2

**Input**
```text
21
```

**Output**
```text
NOT PRIME
```

**Explanation:** 21 is divisible by 1, 3, 7, and 21, so it has more than two positive divisors.

### Example 3

**Input**
```text
1
```

**Output**
```text
NOT PRIME
```

**Explanation:** 1 has only one positive divisor. Prime numbers must be greater than 1.

### Example 4

**Input**
```text
2
```

**Output**
```text
PRIME
```

**Explanation:** 2 has exactly two positive divisors: 1 and 2. It is the only even prime number.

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

This problem tests whether you can apply the exact mathematical definition of primality, handle edge cases (`<= 1`, `2`), and optimize divisor search up to `√N` using `divisor <= number / divisor` without integer overflow.

</details>
