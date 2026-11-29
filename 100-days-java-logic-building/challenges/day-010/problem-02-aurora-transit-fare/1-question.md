# The Aurora City's Smart Transit Fare Calculator

**Problem ID:** `JAVA100-D010-P02`  
**Day:** 10 of 100  
**Topic:** Combined Reasoning  
**Difficulty:** Beginner to Intermediate  
**Language:** Java

## The story

Aurora City has introduced a smart public-transit fare system. The fare depends on the passenger's age, the number of zones travelled, whether the passenger has a valid travel card, and whether the journey begins during peak hours.

The transit authority wants the fare rules to be predictable and transparent. The system must first reject invalid journeys, then apply eligible discounts, and finally calculate the fare using a zone-based pricing rule.

Your task is to implement the fare calculator exactly as specified.

## Fare policy

Apply the following steps in order.

### Step 1 — Validate the journey

A journey is invalid if any of these conditions is true:

- Age `A` is less than `0` or greater than `120`.
- Zones travelled `Z` is less than `1` or greater than `4`.
- Travel-card status `C` is neither `0` nor `1`.
- Peak-hour status `P` is neither `0` nor `1`.

If any input is invalid, print:

```text
INVALID_JOURNEY
```

Do not calculate a fare for an invalid journey.

### Step 2 — Calculate the base fare

The base fare depends on zones travelled:

| Zones | Base fare |
|---:|---:|
| 1 | 10 |
| 2 | 18 |
| 3 | 25 |
| 4 | 30 |

### Step 3 — Apply the age discount

- If age is less than `12`, apply a `50%` discount.
- Otherwise, if age is at least `60`, apply a `30%` discount.
- Otherwise, no age discount applies.

Only one age discount can apply. The age categories do not overlap.

### Step 4 — Apply the travel-card discount

If the passenger has a valid travel card (`C = 1`), apply an additional `10%` discount to the fare remaining after the age discount.

If `C = 0`, no travel-card discount applies.

### Step 5 — Apply the peak-hour surcharge

If the journey is during peak hours (`P = 1`), add `20%` of the original base fare to the discounted fare.

If `P = 0`, no peak-hour surcharge applies.

### Step 6 — Output the final fare

Print the final fare as a whole number of currency units. All percentage calculations are performed using integer arithmetic, and any fractional part is discarded after each percentage calculation.

Use this exact calculation order:

1. Start with the base fare.
2. Subtract the age discount, calculated as a percentage of the current fare.
3. Subtract the travel-card discount, calculated as a percentage of the current fare after the age discount.
4. Add the peak-hour surcharge, calculated as a percentage of the original base fare.

Do not round fractional values. Integer division should discard the fractional part at each discount calculation.

## Input format

One line containing four space-separated integers:

- `A` — passenger age.
- `Z` — number of zones travelled.
- `C` — travel-card status (`1` for valid, `0` for no valid card).
- `P` — peak-hour status (`1` for peak hours, `0` otherwise).

## Output format

Print exactly one of:

- `INVALID_JOURNEY`
- The final fare as an integer.

Do not print currency symbols or additional text.

## Constraints

- `-5 <= A <= 125`
- `0 <= Z <= 5`
- `C` is an integer; valid values are `0` and `1`.
- `P` is an integer; valid values are `0` and `1`.

The wider numeric constraints allow invalid values to be tested.

## Examples

### Example 1 — Child fare with a travel card

**Input**
```text
10 2 1 0
```

**Output**
```text
9
```

**Explanation:** Two zones cost `18`. A child discount of `50%` reduces the fare to `9`. The travel-card discount is `10%` of `9`, which is `0` after integer truncation. No peak surcharge applies. Final fare: `9`, not `8`.

### Example 2 — Senior fare during peak hours

**Input**
```text
65 3 0 1
```

**Output**
```text
23
```

**Explanation:** Three zones cost `25`. The senior discount is `30%` of `25`, which is `7` after integer truncation. The remaining fare is `18`. The peak surcharge is `20%` of the original base fare, which is `5`. Final fare: `23`.

### Example 3 — Standard passenger with travel card

**Input**
```text
30 4 1 0
```

**Output**
```text
27
```

**Explanation:** Four zones cost `30`. No age discount applies. The travel-card discount is `10%` of `30`, which is `3`. No peak surcharge applies. Final fare: `27`.

### Example 4 — Invalid zone count

**Input**
```text
25 0 1 1
```

**Output**
```text
INVALID_JOURNEY
```

**Explanation:** A journey must include between one and four zones.

### Example 5 — Peak-hour child journey

**Input**
```text
8 4 0 1
```

**Output**
```text
21
```

**Explanation:** The base fare is `30`. The child discount is `15`, leaving `15`. The peak surcharge is `20%` of the original base fare (`6`). Final fare: `21`.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int age = scanner.nextInt();
        int zones = scanner.nextInt();
        int card = scanner.nextInt();
        int peak = scanner.nextInt();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

The fare calculation uses integer arithmetic in the exact order specified. For example, if the current fare is `9`, a `10%` discount is calculated as:

```text
9 * 10 / 100 = 0
```

The fractional part is discarded. Do not combine percentages into one formula, and do not calculate the peak surcharge from the discounted fare. It is always `20%` of the original base fare.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

1. Validating several independent input ranges and flags.
2. Mapping a category to a piecewise base fare.
3. Selecting one age category.
4. Applying sequential percentage changes.
5. Preserving calculation order and integer truncation.
6. Combining conditional logic with arithmetic reasoning.

</details>
