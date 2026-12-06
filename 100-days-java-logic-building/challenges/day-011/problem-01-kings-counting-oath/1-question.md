# The King's Counting Oath

**Problem ID:** `JAVA100-D011-P01`  
**Day:** 11 of 100  
**Topic:** Basic Iteration  
**Difficulty:** Beginner  
**Language:** Java

## The story

Every year, the Kingdom of Numeria conducts a public ceremony to teach young citizens how royal records are maintained. The royal scribe is given a positive integer `N`.

The scribe must write every natural number starting from `1` and ending at `N`, in increasing order. After writing the numbers, the scribe must report their total.

The royal archivist wants the record in a precise format so that it can be checked automatically.

## Problem statement

Given a positive integer `N`, print the integers from `1` through `N` in increasing order on one line, separated by a single space. On the next line, print the sum of those integers.

In other words, calculate:

```text
1 + 2 + 3 + ... + N
```

Your program must use iteration to generate the sequence and calculate the sum.

## Input format

A single line containing one positive integer `N`.

## Output format

Print exactly two lines:

- Line 1: the integers from `1` to `N`, separated by one space.
- Line 2: the sum of all integers from `1` to `N`.

Do not print labels, prompts, extra blank lines, or explanatory text.

## Constraints

- `1 <= N <= 10,000`

The sum fits in a Java `int` for the given constraint.

## Examples

### Example 1 — Standard sequence

**Input**
```text
5
```

**Output**
```text
1 2 3 4 5
15
```

**Explanation:** The scribe writes the numbers `1, 2, 3, 4, 5`. Their total is `1 + 2 + 3 + 4 + 5 = 15`.

### Example 2 — Minimum valid input

**Input**
```text
1
```

**Output**
```text
1
1
```

**Explanation:** There is only one number in the sequence. The sequence is `1`, and its sum is also `1`.

### Example 3 — Larger even input

**Input**
```text
8
```

**Output**
```text
1 2 3 4 5 6 7 8
36
```

**Explanation:** The scribe writes `1` through `8`, and their total is `1 + 2 + 3 + 4 + 5 + 6 + 7 + 8 = 36`.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        // Write your loop and accumulator logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- `N` is included in the sequence.
- The sequence always starts at `1`.
- The first output line contains one space between adjacent numbers, with no leading or trailing spaces.
- The second output line contains only the numeric sum.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

After solving this problem, you should be able to:

1. Identify the three essential parts of a counting loop: initialization, continuation condition, and update.
2. Execute a loop exactly `N` times.
3. Use an accumulator to maintain a running total.
4. Distinguish between generating values and aggregating values.
5. Explain why the loop terminates and why the final sum is correct.

</details>
