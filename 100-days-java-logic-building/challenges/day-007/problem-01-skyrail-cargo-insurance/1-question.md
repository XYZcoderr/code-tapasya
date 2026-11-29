# The Skyrail Courier Guild's Cargo Insurance

**Problem ID:** `JAVA100-D007-P01`  
**Difficulty:** Beginner  
**Day:** 7 of 100 Days of Java — Logic Building Challenge  
**Topic:** Piecewise Logic  
**Language:** Java

## Story

The Skyrail Courier Guild carries medicine, machine parts, and rare scientific instruments between floating cities. Every airship consignment must be insured before it can be loaded.

The Guild uses a simple risk policy based on the total mass of a consignment. A light consignment receives the lowest flat insurance charge. A medium consignment receives a higher flat charge, and a heavy consignment receives the highest charge.

The important detail is that the Guild charges one flat amount for the entire consignment. It does not charge one rate for the first part of the mass and another rate for the remaining part. The total mass selects exactly one insurance category.

The Guild has published these rules:
- A mass of at most 10 kilograms costs 12 credits.
- A mass greater than 10 kilograms but at most 50 kilograms costs 30 credits.
- A mass greater than 50 kilograms costs 65 credits.

You are building the Guild's billing console. Given the mass of one consignment, calculate its insurance charge.

## Your Task

Calculate the single flat insurance charge for a consignment using the Guild's mass-based pricing categories.

Write a Java program that reads the input and applies the pricing policy exactly as described.

## Input Format

A single integer `mass`, representing the total mass of the consignment in kilograms.

## Output Format

Print one integer: the insurance charge in credits.

## Constraints

- `1 <= mass <= 1,000,000`
- `mass` is a valid integer.

## Examples

### Example 1

**Input**
```text
7
```

**Output**
```text
12
```

**Explanation:** 7 is at most 10 kilograms, so the light-consignment flat charge is 12 credits.

### Example 2

**Input**
```text
10
```

**Output**
```text
12
```

**Explanation:** The first category includes exactly 10 kilograms.

### Example 3

**Input**
```text
11
```

**Output**
```text
30
```

**Explanation:** 11 is greater than 10 and at most 50, so the medium-consignment charge is 30 credits.

### Example 4

**Input**
```text
50
```

**Output**
```text
30
```

**Explanation:** The second category includes exactly 50 kilograms.

### Example 5

**Input**
```text
51
```

**Output**
```text
65
```

**Explanation:** 51 is greater than 50, so the heavy-consignment charge is 65 credits.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int mass = scanner.nextInt();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- The intervals and their endpoints are part of the business rule. Do not change them.
- The first problem uses one flat charge selected by the total mass category.
- The second problem uses progressive charging: each portion of usage is charged at its own band's rate.
- These two pricing models are intentionally different.
- Your program must work for every valid input, not only the examples.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem tests whether you can divide an input domain into ordered cases, translate each case into conditions, and apply the correct formula or output for the case that contains the input.

</details>
