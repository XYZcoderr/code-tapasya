# The Skyport's Autonomous Baggage Routing System

**Problem ID:** `JAVA100-D009-P02` | **Day:** 9 | **Topic:** Decision Trees | **Difficulty:** Beginner

## Story

At Skyport International, every suitcase enters an automated sorting area. Conveyor belts route bags to manual inspection, oversized handling, customs, careful handling, or the standard belt. The sorting controller follows a strict priority policy. A failed scan must be handled before any other property; oversized bags must be diverted before destination-specific routing.

Implement the routing decision tree. Print exactly one destination for each valid bag.

## Routing policy — apply in this exact order

1. If scan status `S` is `0`, output `MANUAL_INSPECTION`.
2. Otherwise, if oversized status `O` is `1`, output `SPECIAL_BELT`.
3. Otherwise, if destination `D` is `INTERNATIONAL`, output `CUSTOMS_BELT`.
4. Otherwise destination is `DOMESTIC`:
   - If fragile status `F` is `1`, output `CARE_HANDLING_BELT`.
   - Otherwise, output `STANDARD_BELT`.

## Input format

One line containing four space-separated values: integer `S`, integer `O`, string `D`, integer `F`.

## Output format

Print exactly one of `MANUAL_INSPECTION`, `SPECIAL_BELT`, `CUSTOMS_BELT`, `CARE_HANDLING_BELT`, or `STANDARD_BELT`.

## Constraints

- `S` and `O` and `F` are each `0` or `1`.
- `D` is exactly `DOMESTIC` or `INTERNATIONAL`.

## Examples

**Example 1**
```text
0 0 DOMESTIC 0
```
Output: `MANUAL_INSPECTION` — scan failure is the first rule.

**Example 2**
```text
1 1 DOMESTIC 1
```
Output: `SPECIAL_BELT` — oversized handling wins before destination and fragile checks.

**Example 3**
```text
1 0 INTERNATIONAL 0
```
Output: `CUSTOMS_BELT` — the bag is scanned, not oversized, and international.

**Example 4**
```text
1 0 DOMESTIC 1
```
Output: `CARE_HANDLING_BELT` — a fragile domestic bag uses careful handling.

**Example 5**
```text
1 0 DOMESTIC 0
```
Output: `STANDARD_BELT` — a non-fragile domestic bag uses the standard belt.

## Important interpretation

- Scan failure has the highest priority.
- Oversized handling is checked before destination.
- International bags go to customs even when fragile.
- Fragility is checked only for successfully scanned, non-oversized domestic bags.
- The input guarantee means the final `else` after excluding international is domestic.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int scanSuccessful = scanner.nextInt();
        int oversized = scanner.nextInt();
        String destination = scanner.next();
        int fragile = scanner.nextInt();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- Follow the routing priority strictly: scan failure overrides oversized, oversized overrides international, and international overrides domestic fragility.
- Compare strings in Java using `.equals(...)`, not `==`.
- Print the exact belt label with matching uppercase letters and underscores.
- Your solution must handle every valid combination of inputs, not only the examples.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem tests whether you can convert a multi-level routing policy into a clean decision tree, scope branch-specific checks (such as fragility) to the right subtree, and resolve priority conflicts accurately.

</details>
