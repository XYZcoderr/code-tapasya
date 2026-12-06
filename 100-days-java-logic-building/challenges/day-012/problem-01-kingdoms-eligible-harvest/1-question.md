# The Kingdom's Eligible Harvest

**Problem ID:** `JAVA100-D012-P01`  
**Day:** 12 of 100  
**Topic:** Counting Loops  
**Difficulty:** Beginner  
**Language:** Java

## The story

The Kingdom of Numeria receives harvest batches from villages numbered consecutively. Every batch has a unique positive identification number. The royal granary has a special inspection rule: only batches whose identification number is divisible by a chosen number `K` are eligible for a particular storage lane.

The granary supervisor is not asking for the eligible batch numbers. The supervisor needs to know **how many** eligible batches exist in a given inclusive range.

Your task is to inspect the batch identifiers one by one and report the count that satisfies the rule.

## Problem statement

You are given three positive integers:

- `L`: the first batch identifier to inspect.
- `R`: the last batch identifier to inspect.
- `K`: the divisibility requirement.

Consider every integer from `L` through `R`, including both endpoints.

Count how many integers in this range are divisible by `K`. An integer `x` is divisible by `K` when `x % K == 0`.

Print the count.

## Input format

A single line containing three space-separated integers:

```text
L R K
```

## Output format

Print one integer: the number of integers in the inclusive range `[L, R]` that are divisible by `K`.

Do not print labels, prompts, extra blank lines, or explanatory text.

## Constraints

- `1 <= L <= R <= 1,000,000,000`
- `1 <= K <= 1,000,000,000`

## Examples

### Example 1 — Standard range

**Input**
```text
1 10 2
```

**Output**
```text
5
```

**Explanation:** The integers from `1` through `10` are `1, 2, 3, 4, 5, 6, 7, 8, 9, 10`. The values divisible by `2` are `2, 4, 6, 8, 10` — five values in total.

### Example 2 — Range not starting at 1

**Input**
```text
7 20 3
```

**Output**
```text
4
```

**Explanation:** The qualifying values in `[7, 20]` are `9, 12, 15, 18` — four values in total.

### Example 3 — No qualifying values

**Input**
```text
8 12 20
```

**Output**
```text
0
```

**Explanation:** No integer between `8` and `12` is divisible by `20`.

### Example 4 — Single-element range

**Input**
```text
6 6 3
```

**Output**
```text
1
```

**Explanation:** The range contains exactly one integer: `6`. It is divisible by `3`, so the count is `1`.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long l = scanner.nextLong();
        long r = scanner.nextLong();
        long k = scanner.nextLong();

        // Write your counting loop here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- Both `L` and `R` are part of the range.
- `K` is always positive, so modulo by zero is not possible.
- Count each qualifying integer exactly once.
- If no integer qualifies, print `0`.
- The required approach for this exercise is to inspect the integers in the range using a loop and increment a counter when the condition is true.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

After solving this problem, you should be able to:

1. Traverse an inclusive numeric range.
2. Use the modulo operator to test divisibility.
3. Distinguish a counter from a sum accumulator.
4. Increment a counter only when a condition is satisfied.
5. Reason about ranges containing no qualifying values and ranges containing one value.
6. Explain why the loop visits exactly `R - L + 1` integers.

</details>
