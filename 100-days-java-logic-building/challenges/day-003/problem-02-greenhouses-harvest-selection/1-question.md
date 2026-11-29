# The Greenhouse's Harvest Selection

**Problem ID:** `JAVA100-D003-P02`  
**Day:** 03 | **Phase:** 1 — Logic Foundations | **Topic:** Divisibility  
**Role:** Challenge Extension | **Difficulty:** Beginner

## The Story

The Verdant Valley Greenhouse labels every planting tray with a unique positive identification number.

During a seasonal inspection, the team wants to select trays that fit two independent handling schedules. A tray's identification number must align with the watering-cycle interval and with the nutrient-check interval.

A tray that matches only one schedule is not eligible. Both requirements must hold at the same time.

The team has a consecutive range of tray numbers and needs a report containing every eligible identification number.

## Your Task

Given an inclusive range from `L` to `R` and two positive integers `A` and `B`, print every integer `x` in that range that is divisible by **both** `A` and `B`.

A number qualifies when:

```text
x % A == 0 AND x % B == 0
```

Print qualifying numbers in increasing order, separated by one space. If no number qualifies, print `NONE`.

## Input Format

One line containing four space-separated integers:

```text
L R A B
```

## Output Format

Print every qualifying integer in increasing order, separated by one space. If there are no qualifying integers, print `NONE`. Do not print labels or explanations.

## Constraints

```text
1 <= L <= R <= 100000
1 <= A <= 100000
1 <= B <= 100000
```

All values are positive integers.

## Examples

### Example 1 — Several Trays Qualify

**Input**
```text
1 50 3 5
```
**Output**
```text
15 30 45
```
**Explanation:** The values 15, 30, and 45 are divisible by both 3 and 5.

### Example 2 — No Tray Qualifies

**Input**
```text
10 20 4 7
```
**Output**
```text
NONE
```
**Explanation:** No integer in this range is divisible by both 4 and 7.

### Example 3 — Only One Tray Qualifies

**Input**
```text
20 30 5 6
```
**Output**
```text
30
```
**Explanation:** 30 is divisible by both 5 and 6. No other value in the interval satisfies both requirements.

### Example 4 — A Range Containing One Number

**Input**
```text
12 12 3 4
```
**Output**
```text
12
```
**Explanation:** The range contains only 12, and 12 is divisible by both divisors.

### Example 5 — One Divisor Is One

**Input**
```text
1 10 1 3
```
**Output**
```text
3 6 9
```
**Explanation:** Every integer is divisible by 1, so the divisibility-by-3 condition determines the matches.

<details>
<summary>Optional thinking prompts</summary>

1. What does it mean to satisfy both divisibility requirements?
2. Why is OR incorrect?
3. Must the first value `L` be checked?
4. Must the final value `R` be checked?
5. What should the program print if no number qualifies?
6. Why will a left-to-right loop naturally produce increasing output?
7. How can the primary problem's divisibility check be reused here?

</details>

<details>
<summary>Optional clarifications</summary>

- Both `L` and `R` are included.
- A number must be divisible by both `A` and `B`.
- Print every qualifying value exactly once.
- Print values in increasing order.
- Print `NONE` only if no value qualifies.
- The range contains at most 100,000 integers.
- A direct loop is the intended approach; do not use a built-in number-theory library.

</details>

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int l = scanner.nextInt();
        int r = scanner.nextInt();
        int a = scanner.nextInt();
        int b = scanner.nextInt();

        // Find and print every qualifying number.

        scanner.close();
    }
}
```
