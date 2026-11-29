# The Signal Engineer's Compatibility Test

**Problem ID:** `JAVA100-D003-P01`  
**Day:** 03 | **Phase:** 1 — Logic Foundations | **Topic:** Divisibility  
**Role:** Primary Problem | **Difficulty:** Beginner

## The Story

At the Northstar Signal Laboratory, every communication device must pass a compatibility inspection before it can join the network. Each device has an identification number. The inspection team checks whether that number aligns exactly with several independent maintenance cycles.

A device may satisfy some cycles and fail another. That is not enough: the laboratory accepts a device only when **every** required cycle is satisfied.

The laboratory receives one identification number and a list of required cycle lengths. Build the checker that makes the final decision.

## Your Task

Given a positive integer `number`, an integer `K`, and a list of `K` positive integers, determine whether `number` is divisible by **every** value in the list.

Print `COMPATIBLE` if all divisibility checks pass. Otherwise, print `NOT_COMPATIBLE`.

A number `x` is divisible by `d` exactly when `x % d == 0`.

## Input Format

The first line contains `number` and `K`.

The second line contains `K` space-separated positive integers: the required divisors.

## Output Format

Print exactly one word: `COMPATIBLE` or `NOT_COMPATIBLE`.

## Constraints

```text
1 <= number <= 1000000000
1 <= K <= 100
1 <= divisor[i] <= 1000000000
```

Repeated divisors are allowed. All divisors are positive.

## Examples

### Example 1
**Input**
```text
105 3
3 5 7
```
**Output**
```text
COMPATIBLE
```
**Explanation:** 105 leaves remainder zero when divided by 3, 5, and 7. Every requirement passes.

### Example 2
**Input**
```text
60 3
2 3 7
```
**Output**
```text
NOT_COMPATIBLE
```
**Explanation:** 60 is divisible by 2 and 3, but `60 % 7` is 4. One failed requirement makes the complete inspection fail.

### Example 3
**Input**
```text
81 1
9
```
**Output**
```text
COMPATIBLE
```
**Explanation:** There is one requirement, and 81 is divisible by 9.

### Example 4
**Input**
```text
37 2
1 37
```
**Output**
```text
COMPATIBLE
```
**Explanation:** Every positive integer is divisible by 1, and 37 is divisible by itself.

<details>
<summary>Optional thinking prompts</summary>

1. Does one successful check make the number compatible, or must every check pass?
2. What does a remainder of zero mean?
3. What should happen if the first two checks pass but the third fails?
4. Which logical operator represents the word “every”?
5. What test would expose a solution that accidentally uses OR instead of AND?
6. Can a later successful check undo an earlier failure?

</details>

<details>
<summary>Optional clarifications</summary>

- The requirement is divisibility by **all** listed divisors, not at least one.
- The divisor list may contain repeated values.
- Divisor values are positive, so division by zero cannot occur.
- The order of the divisors does not affect the answer.
- Use integer remainder; do not use floating-point division.

</details>

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();
        int k = scanner.nextInt();

        // Read the divisors and implement the compatibility check.

        scanner.close();
    }
}
```
