# The Royal Eligibility Gate

**Problem ID:** `JAVA100-D001-P02`  
**Day:** 01  
**Topic:** Conditions and Decisions  
**Difficulty:** Beginner  
**Role:** Challenge Extension

This problem continues Day 01's practice with conditional classification. It uses an inclusive interval instead of classifying a value by its sign.

## The Story

The Kingdom of Numeria is preparing for its annual Royal Scholars' Tournament.

Every applicant receives a registration number. The tournament committee has announced that only applicants whose registration numbers fall within an officially approved interval may enter the main competition.

The interval is defined by two values:

- The **lower seal** marks the first permitted registration number.
- The **upper seal** marks the last permitted registration number.

Both seals are valid. An applicant whose number matches either seal must be allowed through the gate.

The Royal Eligibility Gate receives an applicant's registration number and the two seals. It must report whether the applicant is within the permitted interval or on which side of the interval the applicant falls.

The gate must make this decision consistently. A single incorrect comparison could reject an eligible applicant or admit someone who is not eligible.

## Your Task

Given three integers:

- `registrationNumber` — the applicant's registration number.
- `lowerLimit` — the first permitted number.
- `upperLimit` — the last permitted number.

Print exactly one of the following:

- `ELIGIBLE` if the registration number is greater than or equal to the lower limit and less than or equal to the upper limit.
- `BELOW_RANGE` if the registration number is smaller than the lower limit.
- `ABOVE_RANGE` if the registration number is greater than the upper limit.

The lower and upper limits are both included in the permitted interval.

## Input Format

A single line containing three space-separated integers:

```text
registrationNumber lowerLimit upperLimit
```

## Output Format

Print exactly one uppercase status:

- `ELIGIBLE`
- `BELOW_RANGE`
- `ABOVE_RANGE`

Do not print additional explanatory text.

## Constraints

```text
-1,000,000,000 <= registrationNumber <= 1,000,000,000
-1,000,000,000 <= lowerLimit <= 1,000,000,000
-1,000,000,000 <= upperLimit <= 1,000,000,000
lowerLimit <= upperLimit
```

## Examples

### Example 1 — Applicant Inside the Interval

**Input**
```text
45 20 60
```

**Output**
```text
ELIGIBLE
```

**Explanation:** Registration number `45` lies between `20` and `60`.

### Example 2 — Applicant Matches the First Seal

**Input**
```text
20 20 60
```

**Output**
```text
ELIGIBLE
```

**Explanation:** The registration number is exactly equal to the lower limit. The lower limit is included, so the applicant is eligible.

### Example 3 — Applicant Matches the Last Seal

**Input**
```text
60 20 60
```

**Output**
```text
ELIGIBLE
```

**Explanation:** The registration number is exactly equal to the upper limit. The upper limit is included, so the applicant is eligible.

### Example 4 — Applicant Below the Interval

**Input**
```text
12 20 60
```

**Output**
```text
BELOW_RANGE
```

**Explanation:** Registration number `12` is smaller than the lower limit `20`.

### Example 5 — Applicant Above the Interval

**Input**
```text
75 20 60
```

**Output**
```text
ABOVE_RANGE
```

**Explanation:** Registration number `75` is greater than the upper limit `60`.

<details>
<summary>Optional thinking prompts</summary>

1. What does it mean for an interval to include both its limits?
2. Should a registration number equal to the lower limit be accepted?
3. Should a registration number equal to the upper limit be accepted?
4. What is the difference between `<` and `<=`?
5. Can a number be both below and above a valid interval?
6. If a number is neither below nor above the interval, what can you conclude?
7. Why does the constraint `lowerLimit <= upperLimit` matter?

</details>

<details>
<summary>Optional clarifications</summary>

- The interval is inclusive: both endpoints are permitted.
- The input guarantees that `lowerLimit` is not greater than `upperLimit`.
- The three input values may be negative, zero, or positive.
- You must classify the registration number; you do not need to validate the tournament's interval configuration.

</details>

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int registrationNumber = scanner.nextInt();
        int lowerLimit = scanner.nextInt();
        int upperLimit = scanner.nextInt();

        // Write your decision logic here.

        scanner.close();
    }
}
```
