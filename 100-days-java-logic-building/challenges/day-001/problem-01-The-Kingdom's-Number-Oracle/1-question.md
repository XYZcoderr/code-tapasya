# The Kingdom's Number Oracle

**Problem ID:** `JAVA100-D001-P01`  
**Day:** 01  
**Topic:** Conditions and Decisions  
**Difficulty:** Beginner  
**Role:** Primary Problem

## The Story

The Kingdom of Numeria has introduced a machine called the **Royal Treasury Oracle**.

At the end of each day, the royal accountants send the Oracle one integer representing the treasury's net change. Money received increases this value, while money spent decreases it. When the amount received exactly matches the amount spent, the net change is zero.

The Oracle must announce the day's treasury status:

- `SURPLUS`: the treasury gained money.
- `SHORTFALL`: the treasury lost money.
- `BALANCED`: there was no net change.

The Oracle can process only one integer at a time. Help the royal engineers build its decision logic.

## Your Task

Given the treasury's net change, print exactly one status:

- Print `SURPLUS` when the value is greater than zero.
- Print `SHORTFALL` when the value is less than zero.
- Print `BALANCED` when the value is exactly zero.

The input is already the final net change. Do not calculate individual deposits or expenses.

## Input Format

A single line containing an integer `netChange`.

## Output Format

Print exactly one uppercase word: `SURPLUS`, `SHORTFALL`, or `BALANCED`.

Do not print additional explanatory text.

## Constraints

```text
-1,000,000,000 <= netChange <= 1,000,000,000
```

## Examples

### Example 1

**Input**
```text
125
```

**Output**
```text
SURPLUS
```

**Explanation:** The net change is greater than zero, so the treasury gained money.

### Example 2

**Input**
```text
-48
```

**Output**
```text
SHORTFALL
```

**Explanation:** The net change is less than zero, so the treasury lost money.

### Example 3

**Input**
```text
0
```

**Output**
```text
BALANCED
```

**Explanation:** The net change is exactly zero, so the amount received and spent cancelled each other out.

<details>
<summary>Optional thinking prompts</summary>

1. What does a positive net change mean in this story?
2. What does a negative net change mean?
3. Does zero represent a surplus or a shortfall?
4. Can one integer belong to more than one of the three categories?
5. Do the three categories cover every possible integer?
6. Which condition should be checked first, and why?

</details>

<details>
<summary>Optional clarification</summary>

The input is the **net change**, not the total money currently held by the kingdom. A wealthy kingdom can still report a shortfall for a particular day. Only the sign of the supplied value determines the output.

</details>

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);    
        int netChange = scanner.nextInt();

        if(netChange > 0){
        System.out.println("SURPLUS");
        }
        else if(netChange < 0){
        System.out.println("SHORTFALL");
        }
        else{
        System.out.println("BALANCED");
        }

        scanner.close();
    }
}
```
