# Coral Reef Rescue: The Supply Capsule Combinations

## Story

A research team is repairing an underwater observation station after a storm. A small autonomous capsule must carry exactly enough emergency power cells to reach the station.

The supply dock has power-cell types with fixed energy values. There are unlimited cells of each type because the dock has stocked replacement cartridges in bulk. The capsule has a target energy requirement, and the team wants to know every distinct multiset of cell values that adds up to that requirement.

The order in which cells are loaded does not matter. Loading a cell worth `3` before a cell worth `5` is the same combination as loading the `5` first and the `3` second.

The capsule controller should list each combination once, in non-decreasing order. It must not explore a partial loadout once its total energy has already exceeded the target.

## Problem statement

You are given `N` distinct positive integer energy values and a target energy `T`.

You may use each available energy value any number of times.

Generate every distinct combination of available values whose sum is exactly `T`.

A combination is considered identical regardless of the order in which its values are selected. Therefore, values within each printed combination must be in non-decreasing order, and every combination must be printed exactly once.

Print the combinations in lexicographic order.

If no combination can form the target, print `No solution`.

## Input format

The first line contains two integers `N` and `T`.

The second line contains `N` distinct positive integers representing available cell energy values.

## Output format

For every valid combination, print its values in non-decreasing order, separated by single spaces.

Print combinations in lexicographic order.

If no valid combination exists, print:

```text
No solution
```

## Constraints

- `1 <= N <= 10`
- `1 <= T <= 40`
- `1 <= each energy value <= 20`
- All energy values are distinct.
- Every energy value may be used unlimited times.
- All values are positive integers.

## Example 1

**Input**
```text
3 7
2 3 5
```

**Output**
```text
2 2 3
2 5
```

**Explanation**

The valid combinations are:

- `2 + 2 + 3 = 7`
- `2 + 5 = 7`

The sequence `3 2 2` is not printed separately because order does not matter. The algorithm constructs each combination in non-decreasing order.

## Example 2

**Input**
```text
3 8
2 3 5
```

**Output**
```text
2 2 2 2
2 3 3
3 5
```

## Example 3

**Input**
```text
2 7
4 6
```

**Output**
```text
No solution
```

**Explanation**

Every available value is even, so every sum formed from them is even. The odd target cannot be reached.

## Example 4

**Input**
```text
1 6
2
```

**Output**
```text
2 2 2
```

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int target = scanner.nextInt();
        int[] values = new int[n];

        for (int i = 0; i < n; i++) {
            values[i] = scanner.nextInt();
        }

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- Each available value may be reused any number of times.
- A combination is a multiset of selected values, not an ordered sequence.
- Every printed combination must sum exactly to `T`.
- Values in a combination must be non-decreasing.
- The same combination must never be printed twice.
- Because all values are positive, once a partial sum exceeds `T`, adding more values cannot make it valid again.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

1. Search for combinations when values may be reused.
2. Avoid order-based duplicates using a non-decreasing choice rule.
3. Recognize that positive values make overshoot pruning safe.
4. Build a candidate incrementally.
5. Understand why pruning can reduce unnecessary exploration.

</details>
