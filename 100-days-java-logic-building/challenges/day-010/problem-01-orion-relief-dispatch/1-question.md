# The Orion Relief Network's Emergency Dispatch

**Problem ID:** `JAVA100-D010-P01`  
**Day:** 10 of 100  
**Topic:** Combined Reasoning  
**Difficulty:** Beginner to Intermediate  
**Language:** Java

## The story

A severe storm has affected several districts in the Orion region. The Orion Relief Network receives a request for each district and must decide which response team to dispatch.

The network cannot send every request to the same team. It must consider the district's emergency level, whether the supply depot can serve the district, whether the request is eligible for the priority lane, and whether the district lies inside the flood-risk boundary.

The dispatch policy is intentionally precise. Some rules have priority over others, some decisions require multiple conditions to be true, and some checks apply only after earlier checks have passed.

You are implementing the first version of the dispatch decision engine.

## Dispatch policy

Read all rules before coding. Apply them in the exact order below.

### Rule 1 — Invalid request

If the emergency level `E` is not between `1` and `5` inclusive, output:

```text
INVALID_REQUEST
```

### Rule 2 — Unserviceable district

Otherwise, if the supply depot is unavailable (`D = 0`), output:

```text
DEPOT_UNAVAILABLE
```

### Rule 3 — Critical emergency

Otherwise, if the emergency level is `5`, output:

```text
CRITICAL_RESPONSE
```

This rule takes priority over the remaining routing decisions.

### Rule 4 — Flood-risk routing

Otherwise, if the district is in the flood-risk zone (`F = 1`), output:

```text
FLOOD_RESPONSE
```

### Rule 5 — Priority-lane eligibility

Otherwise, the request is eligible for the priority lane only when **both** conditions are true:

- Emergency level is at least `3`.
- The district has an approved priority pass (`P = 1`).

If both conditions are true, output:

```text
PRIORITY_RESPONSE
```

### Rule 6 — Standard routing

If none of the earlier rules selected an action, output:

```text
STANDARD_RESPONSE
```

Every input must produce exactly one output.

## Input format

One line containing four space-separated integers:

- `E` — emergency level.
- `D` — depot availability (`1` means available, `0` means unavailable).
- `F` — flood-risk status (`1` means in flood-risk zone, `0` otherwise).
- `P` — priority-pass status (`1` means approved, `0` otherwise).

## Output format

Print exactly one of:

- `INVALID_REQUEST`
- `DEPOT_UNAVAILABLE`
- `CRITICAL_RESPONSE`
- `FLOOD_RESPONSE`
- `PRIORITY_RESPONSE`
- `STANDARD_RESPONSE`

Do not print any additional text.

## Constraints

- `-10 <= E <= 10`
- `D` is either `0` or `1`.
- `F` is either `0` or `1`.
- `P` is either `0` or `1`.

The emergency-level constraint deliberately includes invalid values so that Rule 1 can be tested.

## Examples

### Example 1 — Invalid emergency level

**Input**
```text
0 1 0 1
```

**Output**
```text
INVALID_REQUEST
```

**Explanation:** Emergency levels must be from `1` through `5`, inclusive. The request is rejected before any routing decision.

### Example 2 — Depot unavailable

**Input**
```text
3 0 1 1
```

**Output**
```text
DEPOT_UNAVAILABLE
```

**Explanation:** The emergency level is valid, but the depot is unavailable. Depot availability is checked before critical, flood, or priority routing.

### Example 3 — Critical emergency overrides flood risk

**Input**
```text
5 1 1 1
```

**Output**
```text
CRITICAL_RESPONSE
```

**Explanation:** The depot is available and the emergency level is `5`. The critical-response rule appears before flood-risk routing, so it wins even though the district is in a flood-risk zone.

### Example 4 — Flood response

**Input**
```text
4 1 1 0
```

**Output**
```text
FLOOD_RESPONSE
```

**Explanation:** The request is valid, the depot is available, and the emergency is not level `5`. The flood-risk rule selects the response before priority eligibility is considered.

### Example 5 — Priority response

**Input**
```text
3 1 0 1
```

**Output**
```text
PRIORITY_RESPONSE
```

**Explanation:** The emergency level is at least `3`, and the district has an approved priority pass. Both conditions are required.

### Example 6 — Standard response

**Input**
```text
2 1 0 1
```

**Output**
```text
STANDARD_RESPONSE
```

**Explanation:** The request is valid, the depot is available, the emergency is not critical, and the district is not flood-risk. Although the priority pass is approved, emergency level `2` is below the required priority threshold.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int emergencyLevel = scanner.nextInt();
        int depotAvailable = scanner.nextInt();
        int floodRisk = scanner.nextInt();
        int priorityPass = scanner.nextInt();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- Valid emergency levels are `1`, `2`, `3`, `4`, and `5`.
- “At least `3`” means `E >= 3`.
- Priority eligibility requires both conditions: `E >= 3` **and** `P == 1`.
- A critical emergency (`E == 5`) is handled before flood and priority rules.
- Flood routing is checked before priority routing.
- The first applicable rule wins. Do not print multiple responses.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

You must combine:

1. Range validation using inclusive boundaries.
2. Ordered decision making and priority.
3. Boolean `AND` for a rule requiring two conditions.
4. Nested reasoning through a multi-stage policy.
5. Boundary testing around emergency levels `1`, `3`, and `5`.
6. Correct handling of overlapping conditions.

</details>
