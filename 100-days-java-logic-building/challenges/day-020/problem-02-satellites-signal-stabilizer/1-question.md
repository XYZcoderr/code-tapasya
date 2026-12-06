# The Satellite's Signal Stabilizer

**Problem ID:** `JAVA100-D020-P02`  
**Day:** 20 of 100  
**Topic:** Loop Invariants  
**Difficulty:** Beginner to Intermediate  
**Language:** Java

## The story

A deep-space satellite compresses a diagnostic reading into a stable one-digit indicator.

Its firmware follows a simple repeated procedure:

1. Add all decimal digits of the current number.
2. Replace the current number with that sum.
3. If the result still has more than one digit, repeat the procedure.
4. Stop when exactly one digit remains.

For example, starting with `9875`:

```text
9 + 8 + 7 + 5 = 29
2 + 9 = 11
1 + 1 = 2
```

The stabilized signal value is `2`.

Your task is to implement this repeated transformation using loops and arithmetic digit extraction.

## Problem statement

Given a non-negative integer `N`, repeatedly replace the current number with the sum of its decimal digits until the current number becomes a single digit.

Print that final single-digit value.

You must not convert the number into a string or use string operations to inspect its digits.

## Input format

A single non-negative integer `N`.

## Output format

Print the final single-digit value.

## Constraints

- `0 <= N <= 2,147,483,647`
- The input is a valid Java `int`.

## Examples

### Example 1

**Input**
```text
9875
```

**Output**
```text
2
```

**Explanation**

```text
9875 -> 29 -> 11 -> 2
```

The process stops at `2` because it contains one digit.

### Example 2

**Input**
```text
456
```

**Output**
```text
6
```

**Explanation**

```text
4 + 5 + 6 = 15
1 + 5 = 6
```

### Example 3

**Input**
```text
7
```

**Output**
```text
7
```

**Explanation**

The input is already a single digit, so no transformation is needed.

### Example 4

**Input**
```text
0
```

**Output**
```text
0
```

**Explanation**

Zero is already a single digit.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();

        // Write your nested digit-sum loops here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

1. Use an outer loop to repeat the digit-sum transformation while the current number has more than one digit.
2. Use an inner loop to calculate the digit sum of the current number.
3. Extract digits using `% 10` and remove them using `/ 10`.
4. Do not convert the number into a string.
5. Handle zero and single-digit inputs correctly.
6. Do not replace the required iterative process with a direct mathematical formula.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

- Nested repetition: one loop performs a transformation, another processes the digits.
- The difference between a loop's local progress and the overall algorithm's progress.
- How to define invariants for nested loops.
- How to reason about termination at two levels.
- How repeated transformations can converge to a stable representation.

</details>
