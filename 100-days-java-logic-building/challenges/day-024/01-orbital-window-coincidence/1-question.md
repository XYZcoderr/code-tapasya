# The Orbital Window Coincidence

**Day 24 — Least Common Multiple**  
**Primary Problem**

## The story

The Helios Research Station operates two independent observation instruments. One instrument completes its calibration cycle every A minutes; the other completes its cycle every B minutes. Both instruments have just completed a calibration together. The mission team wants to know the earliest number of whole minutes after now when both instruments will complete a calibration at the same time again. Each instrument repeats its cycle exactly, without drift. Find that first positive reunion time.

## Problem statement

Given two positive integers A and B, representing the repeat intervals of two independent periodic events, calculate the smallest positive integer time that is a multiple of both A and B. This value is their least common multiple (LCM).

## Input format

Two positive integers A and B, separated by a space.

## Output format

Print one integer: the least common multiple of A and B.

## Constraints

1 ≤ A, B ≤ 2,147,483,647. The answer is guaranteed to fit in a signed 64-bit integer.

## Examples

### Example 1

**Input**
```text
6 8
```

**Output**
```text
24
```

**Explanation:** The multiples of 6 are 6, 12, 18, 24, ... and the multiples of 8 are 8, 16, 24, ... . The first positive common multiple is 24.

### Example 2

**Input**
```text
4 10
```

**Output**
```text
20
```

**Explanation:** The first positive integer divisible by both 4 and 10 is 20.

### Example 3

**Input**
```text
7 9
```

**Output**
```text
63
```

**Explanation:** The two values are coprime, so their LCM is 7 × 9 = 63.

### Example 4

**Input**
```text
12 12
```

**Output**
```text
12
```

**Explanation:** When both intervals are equal, their first positive common multiple is that same interval.

### Example 5

**Input**
```text
1 2147483647
```

**Output**
```text
2147483647
```

**Explanation:** Every positive integer is divisible by 1, so the LCM is the other input.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- A common multiple is an integer divisible by every supplied input.
- The least common multiple is the smallest positive common multiple.
- All input values are positive.
- Follow the exact output contract. Do not print labels or explanatory messages.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem tests whether you can compute the Least Common Multiple (LCM) using `gcd(a, b)` and `((long) (a / gcd)) * b`, dividing before multiplying to avoid intermediate overflow.

</details>
