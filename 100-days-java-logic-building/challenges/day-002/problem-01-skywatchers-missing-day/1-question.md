# The Skywatcher's Missing Day

**Problem ID:** `JAVA100-D002-P01`  
**Day:** 02 | **Phase:** 1 — Logic Foundations | **Topic:** Multiple Conditions  
**Role:** Primary Problem | **Difficulty:** Beginner

## The Story

At the Meridian Observatory, skywatchers maintain a calendar used to record celestial events. Their records must remain aligned with the seasons.

A normal Gregorian calendar year has 365 days. Occasionally, an additional day is added to February. But the calendar does not add this day using a simple “every four years” rule. Century years are treated differently, and some century years qualify through a further exception.

The observatory needs a small checker that can apply the complete rule without overlooking either exception.

## Your Task

Given a year, determine whether it is a leap year according to the Gregorian calendar.

Print:
- `LEAP_YEAR` if the year contains February 29.
- `COMMON_YEAR` otherwise.

A year is a leap year if it is divisible by 400, **or** if it is divisible by 4 **and** is not divisible by 100.

## Input Format

One integer `year`.

## Output Format

Print exactly `LEAP_YEAR` or `COMMON_YEAR`.

## Constraints

```text
1 <= year <= 100000
```

## Examples

### Example 1
**Input**
```text
2024
```
**Output**
```text
LEAP_YEAR
```
**Explanation:** 2024 is divisible by 4 and not divisible by 100.

### Example 2
**Input**
```text
1900
```
**Output**
```text
COMMON_YEAR
```
**Explanation:** 1900 is divisible by 100 but not by 400, so the century exception applies.

### Example 3
**Input**
```text
2000
```
**Output**
```text
LEAP_YEAR
```
**Explanation:** 2000 is divisible by 400, so it qualifies despite being a century year.

### Example 4
**Input**
```text
2023
```
**Output**
```text
COMMON_YEAR
```
**Explanation:** 2023 is not divisible by 4.

<details>
<summary>Optional thinking prompts</summary>

1. What is the ordinary divisibility rule?
2. Why does divisibility by 100 create an exception?
3. Why does divisibility by 400 override that exception?
4. Which parts of the rule require AND?
5. Which part requires OR?
6. Which test years would expose a solution that checks only divisibility by 4?

</details>

<details>
<summary>Optional clarifications</summary>

- Apply the Gregorian leap-year rule exactly as stated.
- Divisibility means that the remainder is zero.
- Do not use a built-in calendar library. Implement the rule yourself.
- Print no additional text.

</details>

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int year = scanner.nextInt();

        // Write your decision logic here.

        scanner.close();
    }
}
```
