# The Moonbase Rover's Mission Decision Tree

**Problem ID:** `JAVA100-D009-P01` | **Day:** 9 | **Topic:** Decision Trees | **Difficulty:** Beginner

## Story

The Asteria research team operates a rover on the Moon. Before every movement, its controller must choose one safe action using battery level, terrain, and sensor status. The rules have priority: once a rule selects an action, later rules must not override it.

## Decision policy — apply in this exact order

1. If battery percentage `B` is less than `20`, output `RETURN_TO_BASE`.
2. Otherwise, if terrain `T` is `STORM`, output `SHELTER`.
3. Otherwise, if terrain is `ROCKY`, output `PROCEED_SLOWLY` when sensor status `S` is `1`; otherwise output `SHELTER`.
4. Otherwise terrain is `CLEAR`: output `EXPLORE` when `B` is at least `60`; otherwise output `PROCEED_CAUTIOUSLY`.

Every valid input produces exactly one action.

## Input format

One line: integer `B`, string `T`, integer `S`, separated by spaces.

## Output format

Print exactly one of `RETURN_TO_BASE`, `SHELTER`, `PROCEED_SLOWLY`, `EXPLORE`, or `PROCEED_CAUTIOUSLY`.

## Constraints

- `0 <= B <= 100`
- `T` is `CLEAR`, `ROCKY`, or `STORM`
- `S` is `0` (sensor failed) or `1` (sensor operational)

## Examples

**Example 1**
```text
15 CLEAR 1
```
Output:
```text
RETURN_TO_BASE
```
Battery below 20 is the highest-priority rule.

**Example 2**
```text
75 ROCKY 1
```
Output:
```text
PROCEED_SLOWLY
```
The battery is not critical; rocky terrain with an operational sensor permits slow movement.

**Example 3**
```text
85 STORM 1
```
Output:
```text
SHELTER
```
Storm routing applies after the critical-battery check.

**Example 4**
```text
45 CLEAR 0
```
Output:
```text
PROCEED_CAUTIOUSLY
```
The sensor is irrelevant on clear terrain.

**Example 5**
```text
18 STORM 0
```
Output:
```text
RETURN_TO_BASE
```
Critical battery takes priority over the storm.

## Boundary interpretation

- `19` triggers return; `20` does not.
- On clear terrain, `59` means cautious movement; `60` means explore.
- The sensor is checked only for rocky terrain.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int battery = scanner.nextInt();
        String terrain = scanner.next();
        int sensor = scanner.nextInt();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- Follow the priority order strictly: critical battery overrides storm, and storm overrides rocky/clear terrain checks.
- Compare strings in Java using `.equals(...)`, not `==`.
- Print the exact output label with matching uppercase letters and underscores.
- Your solution must handle every valid combination of inputs, not only the examples.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem tests whether you can model a priority-ordered policy as a decision tree, nest branch-specific checks (such as the rocky-terrain sensor) at the right level, and guarantee that every valid input reaches exactly one outcome.

</details>
