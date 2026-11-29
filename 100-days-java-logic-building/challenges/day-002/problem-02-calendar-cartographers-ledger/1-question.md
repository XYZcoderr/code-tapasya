# The Calendar Cartographer's Ledger

**Problem ID:** `JAVA100-D002-P02`  
**Day:** 02 | **Phase:** 1 — Logic Foundations | **Topic:** Multiple Conditions  
**Role:** Challenge Extension | **Difficulty:** Beginner

## The Story

The Meridian Historical Archive is preparing a timeline covering a long period of history. Its cartographers have discovered that not every year in their records contains the same number of days. Some years included an additional day in February.

Before publishing the timeline, the archive needs one figure: how many leap years occurred during a selected period?

The archive uses the Gregorian calendar. Therefore, the cartographer cannot simply count every year divisible by four. Century years introduce exceptions, and some century years qualify through a further exception.

Build the archive's counting tool.

## Your Task

Given `startYear` and `endYear`, count the leap years from `startYear` through `endYear`, including both endpoints.

A year is a leap year if it is divisible by 400, or if it is divisible by 4 and is not divisible by 100.

Print the total count. Do not print the list of qualifying years.

## Input Format

One line containing two space-separated integers:

```text
startYear endYear
```

## Output Format

Print one integer: the number of leap years in the inclusive range.

## Constraints

```text
1 <= startYear <= endYear <= 100000
```

Both endpoints are included.

## Examples

### Example 1 — A Short Range

**Input**
```text
2020 2025
```
**Output**
```text
2
```
**Explanation:** The range contains 2020 through 2025. The leap years are 2020 and 2024, so the count is 2.

### Example 2 — A Century Exception

**Input**
```text
1899 1901
```
**Output**
```text
0
```
**Explanation:** 1900 is divisible by 100 but not by 400, so it is not a leap year. Neither 1899 nor 1901 qualifies.

### Example 3 — An Exception to the Exception

**Input**
```text
1999 2001
```
**Output**
```text
1
```
**Explanation:** 2000 is divisible by 400, so it is a leap year. The other two years are common years.

### Example 4 — No Leap Year in the Range

**Input**
```text
2021 2023
```
**Output**
```text
0
```
**Explanation:** None of these three years is divisible by 4.

### Example 5 — A Single-Year Range

**Input**
```text
2024 2024
```
**Output**
```text
1
```
**Explanation:** The range contains only 2024. Since it is a leap year and the endpoints are included, the count is 1.

<details>
<summary>Optional thinking prompts</summary>

1. How can the leap-year rule from the primary problem be reused?
2. Why must the loop include the ending year?
3. What should happen when the start and end years are equal?
4. Should every year divisible by 100 increase the count?
5. How can you ensure each year is counted at most once?
6. What should the result be if no year qualifies?
7. How many years can the loop inspect at most under these constraints?

</details>

<details>
<summary>Optional clarifications</summary>

- Both endpoints are included.
- The input guarantees `startYear <= endYear`.
- Apply the Gregorian leap-year rule to every year.
- The output is a count, not a list.
- Do not use a built-in calendar library.

</details>

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int startYear = scanner.nextInt();
        int endYear = scanner.nextInt();

        // Write your counting logic here.

        scanner.close();
    }
}
```
