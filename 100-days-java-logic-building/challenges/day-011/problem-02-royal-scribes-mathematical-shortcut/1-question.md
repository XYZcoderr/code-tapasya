# The Royal Scribe's Mathematical Shortcut

**Problem ID:** `JAVA100-D011-P02`  
**Day:** 11 of 100  
**Topic:** Basic Iteration  
**Difficulty:** Beginner  
**Language:** Java

## The story

The royal archive has a new challenge. The scribe has already learned to add the natural numbers one by one, but the royal mathematician wants to know whether the same total can be calculated without visiting every number.

For a positive integer `N`, the mathematician asks for the sum:

```text
1 + 2 + 3 + ... + N
```

The mathematician proposes a shortcut based on pairing the first and last terms. The scribe must calculate the total using that mathematical rule and also verify it by performing the addition iteratively.

The archive accepts the result only when both methods agree.

## Problem statement

Given a positive integer `N`, calculate the sum of all natural numbers from `1` through `N` using both of the following methods:

1. **Iterative method:** Use a loop to add the integers from `1` through `N`.
2. **Formula method:** Use the arithmetic-series formula:

$$S = \frac{N(N+1)}{2}$$

Print the iterative result on the first line, the formula result on the second line, and a verification message on the third line.

- Print `MATCH` if both results are equal.
- Print `MISMATCH` otherwise.

For valid input and a correct implementation, the results should match.

## Input format

A single line containing one positive integer `N`.

## Output format

Print exactly three lines:

- Line 1: the sum calculated using a loop.
- Line 2: the sum calculated using the formula.
- Line 3: `MATCH` if the two sums are equal; otherwise, `MISMATCH`.

Do not print labels, prompts, extra blank lines, or explanatory text.

## Constraints

- `1 <= N <= 1,000,000,000`

Both results fit in a Java `long`.

## Examples

### Example 1 — Small odd input

**Input**
```text
5
```

**Output**
```text
15
15
MATCH
```

**Explanation:** The iterative method adds `1 + 2 + 3 + 4 + 5`, giving `15`. The formula method gives `5 * 6 / 2 = 15`. Both results are equal.

### Example 2 — Minimum valid input

**Input**
```text
1
```

**Output**
```text
1
1
MATCH
```

**Explanation:** The sum of the range containing only `1` is `1` by both methods.

### Example 3 — Even input

**Input**
```text
10
```

**Output**
```text
55
55
MATCH
```

**Explanation:** The loop adds all ten values to get `55`. The formula gives `10 * 11 / 2 = 55`. Both results match.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long n = scanner.nextLong();

        // Write your iterative and formula calculations here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- The range is inclusive: both `1` and `N` are part of the sum.
- The iterative result must be calculated using a loop; do not replace it with the formula.
- The formula result must be calculated from `N` using `N * (N + 1) / 2`.
- Use Java `long` for the sums and for the multiplication in the formula to prevent `int` overflow.
- The output must contain only the two numeric results and the verification word.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

After solving this problem, you should be able to:

1. Derive the arithmetic-series formula by pairing terms.
2. Implement two independent methods for the same mathematical result.
3. Understand why a formula can reduce the number of operations.
4. Recognize integer overflow risks in intermediate calculations.
5. Compare an `O(N)` iterative approach with an `O(1)` formula-based approach.
6. Understand why an independent verification method is valuable in software.

</details>
