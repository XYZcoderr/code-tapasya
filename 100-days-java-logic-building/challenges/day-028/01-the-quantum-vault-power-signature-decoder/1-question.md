# The Quantum Vault: Power Signature Decoder

**Day 28 — Modular Arithmetic**  
**Primary Problem**

## Story

At the Axiom Quantum Archive, every sealed data capsule is assigned a numeric signature. The controller never needs to store an enormous exponentiation in full; it stores only the remainder after division by a fixed modulus. A request may ask for a value such as 7 raised to the power 256, but the archive needs only the final remainder. Build the arithmetic engine that computes that remainder exactly without constructing the enormous power.

## Problem statement

Given three non-negative integers A, B, and M, calculate (A^B) mod M. The modulus M is guaranteed to be positive. The exponent B may be zero. Use repeated multiplication with modular reduction so that the full value of A^B is never constructed. A straightforward loop that performs B modular multiplications is sufficient for this primary problem.

## Input format

Three integers A, B, and M separated by spaces.

## Output format

Print one integer: the value of (A^B) mod M.

## Constraints

0 ≤ A ≤ 1,000,000,000
0 ≤ B ≤ 1,000,000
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

**Explanation:** 2¹⁰ = 1024, and 1024 divided by 1000 leaves remainder 24.

### Example 2

**Input**
```text
7 0 13
```

**Output**
```text
1
```

**Explanation:** The exponent is zero, so the result is 1 modulo 13.

### Example 3

**Input**
```text
10 3 6
```

**Output**
```text
4
```

**Explanation:** 1000 divided by 6 leaves remainder 4.

### Example 4

**Input**
```text
0 5 7
```

**Output**
```text
0
```

**Explanation:** Zero raised to a positive power is zero.

### Example 5

**Input**
```text
5 3 1
```

**Output**
```text
0
```

**Explanation:** Every integer has remainder zero modulo 1.

### Example 6

**Input**
```text
0 0 9
```

**Output**
```text
1
```

**Explanation:** This problem defines A⁰ as 1, including the 0⁰ input case.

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

This problem tests whether you can compute `(A^B) mod M` using modular multiplication at each step, handling `B = 0` and `M = 1` (`1 % M`) without integer overflow.

</details>
