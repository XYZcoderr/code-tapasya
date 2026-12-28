# The Lighthouse Cipher: Hunt for Two-Way Signal Numbers

## Story

Along a rugged coastline, a chain of automated lighthouses communicates using short numeric signal codes. A code is considered especially trustworthy when it remains prime even after its digits are read in reverse.

The lighthouse engineers call such a code an **Emirp signal**.

For example:

- `13` is prime, and reversing its digits gives `31`, which is also prime. Therefore, `13` is an Emirp signal.
- `17` becomes `71`, and both are prime. Therefore, `17` is an Emirp signal.
- `11` is prime, but reversing it still gives `11`. It is a palindromic prime, not an Emirp signal under this system.
- `21` is not prime, so it cannot be an Emirp signal even though its reverse, `12`, is also not prime.

The coastal monitoring team receives a range of possible signal identifiers. Your task is to inspect every identifier in that range and report all Emirp signals.

## Problem statement

Given two integers `L` and `R`, find every integer `x` in the inclusive range `[L, R]` such that:

1. `x` is prime.
2. The decimal number formed by reversing the digits of `x` is prime.
3. The reversed number is different from `x`.

Print all qualifying numbers in increasing order. If no number qualifies, print `-1`.

This is a **range enumeration** problem: you must examine the candidates in a specified interval, test the required properties, and report every candidate that satisfies all conditions.

## Input

One line containing two space-separated integers:

`L R`

## Output

Print all Emirp signals in increasing order, separated by one space.

If no Emirp signal exists in the range, print `-1`.

## Constraints

- `1 <= L <= R <= 1,000,000`
- Both endpoints are inclusive.
- The input contains exactly two valid integers.

## Examples

### Example 1

**Input**
```text
10 100
```

**Output**
```text
13 17 31 37 71 73 79 97
```

**Explanation**

Each listed number is prime, its digit reversal is also prime, and the reversal is different from the original number.

For example:
- `13` reverses to `31`; both are prime.
- `79` reverses to `97`; both are prime.
- `11` is not included because its reversal is equal to itself.

### Example 2

**Input**
```text
20 40
```

**Output**
```text
31 37
```

**Explanation**

`31` reverses to `13`, and `37` reverses to `73`. All four numbers are prime. Other values in the interval fail at least one condition.

### Example 3

**Input**
```text
2 11
```

**Output**
```text
-1
```

**Explanation**

The prime numbers in this interval are `2`, `3`, `5`, `7`, and `11`. Each is a one-digit prime or a palindrome, so reversing its digits does not produce a different prime number.

### Example 4

**Input**
```text
13 13
```

**Output**
```text
13
```

**Explanation**

A range can contain exactly one integer. Since `13` satisfies all three conditions, it is printed.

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

- The range is inclusive: both `L` and `R` must be considered.
- A number is not an Emirp merely because it is prime. Its reversal must also be prime.
- Palindromic primes are excluded because the reversed number must be different.
- The output must contain every valid number, not just the first one.
- Output order must be increasing, which is naturally achieved by scanning from `L` to `R`.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

By solving this problem, you will practise:

1. Enumerating every candidate in a range.
2. Applying multiple conditions to each candidate.
3. Reusing earlier number-theory ideas: primality and digit reversal.
4. Designing a helper method for a clearly defined mathematical property.
5. Understanding why a correct exhaustive scan is sometimes the simplest reliable solution.

</details>
