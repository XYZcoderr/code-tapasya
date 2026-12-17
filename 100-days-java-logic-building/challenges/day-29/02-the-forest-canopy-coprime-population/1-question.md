# The Forest Canopy: Coprime Population Count

**Day 29 — Coprimality**  
**Challenge Extension**

## Story

The Verdant Canopy Observatory studies how biological rhythms align across a forest ecosystem. Each sensor station has a fixed reference cycle length K. A candidate station with cycle length X is considered independently synchronized when X and K are coprime: their only common positive divisor is 1. The observatory has installed candidate cycle lengths across a continuous interval [L, R] and needs to know how many stations meet this condition. Checking each candidate with a fresh divisor scan would repeat work. Use the Euclidean algorithm for each candidate and count the qualifying values. The interval is inclusive, and the reference cycle remains fixed.

## Problem statement

Two positive integers are coprime when their greatest common divisor is 1.

Given an inclusive integer range [L, R] and a positive reference integer K, count how many integers X in the range satisfy gcd(X, K) = 1.

For every candidate X from L through R, use the Euclidean algorithm to calculate gcd(X, K). Count the candidate if the result is 1.

Print the count.

## Input format

Three integers L, R, and K separated by spaces.

## Output format

Print one integer: the number of candidates in the inclusive interval that are coprime with K.

## Constraints

1 ≤ L ≤ R ≤ 1,000,000
1 ≤ K ≤ 2,147,483,647

## Examples

### Example 1

**Input**
```text
1 10 10
```

**Output**
```text
4
```

**Explanation:** The values coprime with 10 are 1, 3, 7, and 9. The count is 4.

### Example 2

**Input**
```text
5 12 6
```

**Output**
```text
3
```

**Explanation:** The values are 5, 7, 11, and? Check: 5, 7, 11 are coprime with 6;  12 is not. Also  1? Outside range. The count is 3.

### Example 3

**Input**
```text
10 20 7
```

**Output**
```text
10
```

**Explanation:** Every multiple of 7 is excluded; the remaining ten values are coprime with 7.

### Example 4

**Input**
```text
8 8 15
```

**Output**
```text
1
```

**Explanation:** The only candidate is 8, and gcd(8, 15) = 1.

### Example 5

**Input**
```text
6 10 12
```

**Output**
```text
1
```

**Explanation:** The only integer in `[6, 10]` coprime with `12` is `7` (since `11` is outside the range). The count is `1`.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int left = scanner.nextInt();
        int right = scanner.nextInt();
        long reference = scanner.nextLong();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- Two positive integers are coprime if their greatest common divisor is exactly 1.
- The greatest common divisor is the largest positive integer that divides both inputs.
- All input values are positive.
- In the range problem, both endpoints are included.
- Output must match the required format exactly.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem tests whether you can reuse a `gcd` helper method across an inclusive range `[left, right]` to count how many integers are coprime with a given `reference` value.

</details>
