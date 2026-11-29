# The Undersea City's Water Conservation Bill

**Problem ID:** `JAVA100-D007-P02`  
**Difficulty:** Beginner  
**Day:** 7 of 100 Days of Java — Logic Building Challenge  
**Topic:** Piecewise Logic  
**Language:** Java

## Story

The residents of Pelagia, an undersea city, depend on a network of desalination towers for fresh water. The towers consume enormous amounts of energy, so the city council introduced a progressive water-usage bill to encourage conservation.

The billing rule is divided into three usage bands:
- The first 100 units cost 2 credits per unit.
- The next 100 units (units 101 through 200) cost 3 credits per unit.
- Every unit above 200 costs 5 credits per unit.

This is a progressive tariff. A household does not pay the highest rate for every unit just because its total usage crosses a threshold. Each portion of usage is charged at the rate belonging to its own band.

For example, a household that uses 150 units pays:
- 100 units at 2 credits = 200 credits.
- 50 units at 3 credits = 150 credits.
- Total = 350 credits.

The city's billing server receives a household's total usage for the billing period. Calculate the total bill.

## Your Task

Calculate the total progressive water-usage bill in credits using the three published usage bands.

Write a Java program that reads the input and applies the pricing policy exactly as described.

## Input Format

A single integer `units`, representing the total number of water units consumed during the billing period.

## Output Format

Print one integer: the total bill in credits.

## Constraints

- `0 <= units <= 100,000`
- `units` is a valid integer.
- All rates and the final bill are whole numbers, so the answer can be printed as an integer.

## Examples

### Example 1

**Input**
```text
80
```

**Output**
```text
160
```

**Explanation:** All 80 units are in the first band: 80 × 2 = 160 credits.

### Example 2

**Input**
```text
100
```

**Output**
```text
200
```

**Explanation:** The first 100 units cost 100 × 2 = 200 credits.

### Example 3

**Input**
```text
150
```

**Output**
```text
350
```

**Explanation:** The first 100 units cost 200 credits, and the remaining 50 cost 150 credits. Total = 350.

### Example 4

**Input**
```text
200
```

**Output**
```text
500
```

**Explanation:** The first 100 units cost 200 credits and the next 100 cost 300 credits. Total = 500.

### Example 5

**Input**
```text
250
```

**Output**
```text
750
```

**Explanation:** The first 100 cost 200, the next 100 cost 300, and the remaining 50 cost 250. Total = 750.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int units = scanner.nextInt();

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
