# The Deep-Space Relay: Binary Power Engine

**Day 28 — Modular Arithmetic**  
**Challenge Extension**

## Story

A deep-space relay network authenticates telemetry packets using compact modular power signatures. During a solar storm, the relay must process exponents with billions of steps while keeping response time predictable. A linear loop would take too long. The engineers exploit the binary representation of the exponent: every exponent is a sum of powers of two, and successive squaring produces the corresponding powers of the base. Build the relay's fast modular-power engine using binary exponentiation. The full power must never be constructed, and the method must work with prime and composite moduli.

## Problem statement

Given non-negative integers A and B and a positive integer M, calculate (A^B) mod M. The exponent may be extremely large, so performing B individual multiplications is not sufficient. Implement binary exponentiation, also called exponentiation by squaring: if the current exponent is odd, multiply the answer by the current base modulo M; square the current base modulo M; divide the exponent by two; and continue until the exponent becomes zero.

## Input format

Three integers A, B, and M separated by spaces.

## Output format

Print one integer: the value of (A^B) mod M.

## Constraints

0 ≤ A ≤ 1,000,000,000
0 ≤ B ≤ 9,000,000,000,000,000,000
1 ≤ M ≤ 1,000,000,000

## Examples

### Example 1

**Input**
```text
2 10 1000
```

**Output**
```text
24
```

**Explanation:** The method computes the remainder without constructing the full power.

### Example 2

**Input**
```text
3 13 17
```

**Output**
```text
12
```

**Explanation:** 3¹³ = 1,594,323, whose remainder modulo 17 is 12.

### Example 3

**Input**
```text
7 0 13
```

**Output**
```text
1
```

**Explanation:** The exponent is zero.

### Example 4

**Input**
```text
0 999999999999 11
```

**Output**
```text
0
```

**Explanation:** Zero raised to a positive exponent is zero.

### Example 5

**Input**
```text
123456789 1000000000000000000 1000000007
```

**Output**
```text
228100152
```

**Explanation:** Very large exponent.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long base = scanner.nextLong();
        long exponent = scanner.nextLong();
        long modulus = scanner.nextLong();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- `A^B` denotes integer exponentiation.
- `X mod M` is the remainder after division by positive `M`.
- The exponent is non-negative.
- For this programming problem, `A^0` is defined as `1`, including the `0^0` input case.
- The answer is the least non-negative remainder from `0` through `M - 1`.
- The full power must not be constructed.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem tests whether you can compute `(A^B) mod M` for huge exponents (`B <= 10^18`) in `O(log B)` time using binary exponentiation (squaring and halving).

</details>
