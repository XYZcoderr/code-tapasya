# The Royal Festival's Double-Qualified Days

**Problem ID:** `JAVA100-D012-P02`  
**Day:** 12 of 100  
**Topic:** Counting Loops  
**Difficulty:** Beginner  
**Language:** Java

## The story

The Kingdom of Numeria is preparing a festival calendar. The royal events office assigns a consecutive day number to every day in the planning period.

A day can be selected for the grand celebration only when it satisfies **both** of the office's scheduling rules:

- Its day number must be divisible by `A`, because the first ceremony team is available on those days.
- Its day number must also be divisible by `B`, because the second ceremony team is available on those days.

A day that satisfies only one rule is not eligible. The office needs the number of days in a given inclusive range on which both teams are available.

## Problem statement

You are given four positive integers:

- `L`: first day number to inspect.
- `R`: last day number to inspect.
- `A`: first divisibility requirement.
- `B`: second divisibility requirement.

Consider every integer from `L` through `R`, including both endpoints.

Count how many integers are divisible by **both** `A` and `B`. A number `x` qualifies only when both `x % A == 0` and `x % B == 0` are true.

Print the count.

## Input format

A single line containing four space-separated integers:

```text
L R A B
```

## Output format

Print one integer: the number of values in the inclusive range `[L, R]` that are divisible by both `A` and `B`.

Do not print labels, prompts, extra blank lines, or explanatory text.

## Constraints

- `1 <= L <= R <= 1,000,000,000`
- `1 <= A, B <= 1,000,000,000`

## Examples

### Example 1 — Standard range

**Input**
```text
1 30 2 3
```

**Output**
```text
5
```

**Explanation:** The values divisible by both `2` and `3` are `6, 12, 18, 24, 30` — five values in total.

### Example 2 — Coprime divisors

**Input**
```text
1 20 2 5
```

**Output**
```text
2
```

**Explanation:** The values divisible by both `2` and `5` are `10` and `20`.

### Example 3 — Range not starting at 1

**Input**
```text
5 15 2 3
```

**Output**
```text
2
```

**Explanation:** The values in `[5, 15]` divisible by both `2` and `3` are `6` and `12`.

### Example 4 — No qualifying values

**Input**
```text
1 10 4 6
```

**Output**
```text
0
```

**Explanation:** The smallest positive integer divisible by both `4` and `6` is `12`, which is outside the range `[1, 10]`.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long l = scanner.nextLong();
        long r = scanner.nextLong();
        long a = scanner.nextLong();
        long b = scanner.nextLong();

        // Write your compound counting loop here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- Both range endpoints are included.
- A value must satisfy **both** divisibility rules to be counted.
- Satisfying only one condition is not sufficient.
- `A` and `B` are positive, so modulo by zero cannot occur.
- The required approach for this exercise is to traverse the range and use a logical `AND` condition. Do not replace the traversal with a least-common-multiple shortcut in the required solution.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

After solving this problem, you should be able to:

1. Translate "both conditions" into logical `AND`.
2. Combine modulo checks in one conditional statement.
3. Count each qualifying value exactly once.
4. Distinguish logical `AND` from logical `OR`.
5. Reason about values that satisfy one condition but not the other.
6. Understand how this problem extends single-condition counting.

</details>
