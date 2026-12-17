# The Tidal Observatory's Array Layouts

**Day 22 — Divisor Enumeration**  
**Primary Problem**

## The story

The Pelagia Tidal Observatory operates a long sensor rail containing exactly N identical pressure sensors. During maintenance, engineers temporarily rearrange the sensors into a rectangular grid: every row must contain the same number of sensors, no sensor may be left unused, and neither dimension may be fractional. The maintenance console needs to list every possible number of rows. For a chosen row count R, the number of sensors per row is N / R, so a layout is valid precisely when R is a positive divisor of N. The console must display every valid row count in increasing order.

## Problem statement

Given a positive integer N, print all positive divisors of N in strictly increasing order, separated by a single space. A positive integer D is a divisor of N when N % D == 0. Every divisor must appear exactly once.

## Input format

A single positive integer N.

## Output format

Print all positive divisors of N in increasing order on one line, separated by one space. Do not print leading, trailing, or repeated spaces.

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
1 2 3 4 6 9 12 18 36
```

**Explanation:** 36 has factor pairs (1, 36), (2, 18), (3, 12), (4, 9), and (6, 6). Each member of every pair is a positive divisor.

### Example 2

**Input**
```text
13
```

**Output**
```text
1 13
```

**Explanation:** 13 is prime, so its only positive divisors are 1 and 13.

### Example 3

**Input**
```text
1
```

**Output**
```text
1
```

**Explanation:** The only positive divisor of 1 is 1.

### Example 4

**Input**
```text
49
```

**Output**
```text
1 7 49
```

**Explanation:** 49 is a perfect square. Its paired factors meet at 7, which must be printed only once.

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

This problem tests whether you can enumerate all positive divisors of `N` in ascending order in `O(√N)` time and `O(1)` auxiliary space using factor pairs, without duplicating the square root of a perfect square.

</details>
