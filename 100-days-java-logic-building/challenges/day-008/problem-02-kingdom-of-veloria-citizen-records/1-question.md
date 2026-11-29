# The Kingdom of Veloria's Citizen Records

**Problem ID:** `JAVA100-D008-P02`  
**Difficulty:** Beginner  
**Day:** 8 of 100 Days of Java — Logic Building Challenge  
**Topic:** Logical Classification  
**Language:** Java

## Story

The Kingdom of Veloria maintains a public registry that assigns every resident a civic age category. The category determines which information desk handles the resident's annual registration.

The royal registry uses four categories:
- **CHILD:** age below 13.
- **TEENAGER:** age from 13 through 19, including both limits.
- **ADULT:** age from 20 through 59, including both limits.
- **ELDER:** age 60 or above.

The registry receives one resident's age at a time. Its classification must be exhaustive: every valid age belongs to one category, and no age may belong to more than one category.

The registry clerk has asked you to automate this classification step.

## Your Task

Read a resident's age and print the exact civic age category assigned by the Kingdom of Veloria.

Write a Java program that reads the input value and prints the one category that applies.

## Input Format

A single integer `age`, representing the resident's age in completed years.

## Output Format

Print exactly one word:
- `CHILD` if age is below 13.
- `TEENAGER` if age is from 13 through 19, inclusive.
- `ADULT` if age is from 20 through 59, inclusive.
- `ELDER` if age is 60 or above.

## Constraints

- `0 <= age <= 120`
- `age` is a valid integer representing completed years.

## Examples

### Example 1

**Input**
```text
8
```

**Output**
```text
CHILD
```

**Explanation:** 8 is below 13, so the resident is classified as a child.

### Example 2

**Input**
```text
13
```

**Output**
```text
TEENAGER
```

**Explanation:** 13 is the first age in the teenager category.

### Example 3

**Input**
```text
19
```

**Output**
```text
TEENAGER
```

**Explanation:** 19 is the final age in the teenager category.

### Example 4

**Input**
```text
42
```

**Output**
```text
ADULT
```

**Explanation:** 42 lies between 20 and 59, inclusive.

### Example 5

**Input**
```text
59
```

**Output**
```text
ADULT
```

**Explanation:** 59 is the final age in the adult category.

### Example 6

**Input**
```text
60
```

**Output**
```text
ELDER
```

**Explanation:** 60 is the first age in the elder category.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int age = scanner.nextInt();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- Category boundaries are part of the rules. Pay special attention to values exactly at each threshold.
- Every valid input belongs to exactly one category.
- The categories do not overlap.
- Print only the required category label, with exact spelling and capitalization.
- Your program must work for every valid input, not only the examples.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem tests whether you can partition a domain into exhaustive, mutually exclusive categories and implement that classification using an ordered conditional structure.

</details>
