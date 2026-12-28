# Aurora Array: The Exact-Energy Crew

## Story

A high-altitude research station is preparing a compact crew of battery modules for a long-duration atmospheric experiment. Each module contributes a known amount of usable energy. The station must activate exactly `K` modules, and their combined energy must equal a precise target.

The modules have distinct energy ratings. The order in which the modules are activated does not matter: choosing modules rated `4, 7, 9` is the same selection as choosing `9, 4, 7`.

The station's controller needs to know how many different module selections can meet the target. It does not need the selections printed.

The engineering team wants a counting solution that avoids exploring branches that can no longer reach the target. Because every module has a positive energy rating, the current sum can only increase as more modules are selected.

Your task is to count the combinations of exactly `K` modules whose total energy is exactly the target.

## Problem statement

You are given:

- `N` distinct positive integers representing module energy ratings.
- An integer `K`, the exact number of modules to select.
- An integer `T`, the required total energy.

Count the number of distinct combinations of exactly `K` values whose sum is exactly `T`.

A combination is a selection, so different orders of the same selected values count as one combination.

## Input format

The first line contains three integers `N`, `K`, and `T`.

The second line contains `N` distinct positive integers representing the energy ratings.

## Output format

Print one integer: the number of size-`K` combinations whose sum is exactly `T`.

## Constraints

- `1 <= N <= 20`
- `0 <= K <= N`
- `1 <= each energy rating <= 100`
- All energy ratings are distinct.
- `0 <= T <= 2000`
- Input values may be provided in any order.
- The answer fits in a Java `int`.

## Example 1

**Input**
```text
5 3 15
2 4 5 6 9
```

**Output**
```text
2
```

**Explanation**

The valid selections are:

- `{2, 4, 9}` whose sum is `15`.
- `{4, 5, 6}` whose sum is `15`.

The order of selection does not create a new combination.

## Example 2

**Input**
```text
5 2 10
1 3 7 9 11
```

**Output**
```text
1
```

**Explanation**

Only `{1, 9}` has exactly two values and a sum of ten.

## Example 3

**Input**
```text
4 2 3
1 2 4 8
```

**Output**
```text
1
```

**Explanation**

Only `{1, 2}` reaches the target.

## Example 4

**Input**
```text
4 3 100
10 20 30 40
```

**Output**
```text
0
```

**Explanation**

The largest possible sum using three values is `90`, so no selection can reach `100`.

## Example 5

**Input**
```text
3 0 0
5 8 11
```

**Output**
```text
1
```

**Explanation**

There is exactly one way to select zero modules: select nothing. Its sum is zero.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int k = scanner.nextInt();
        int target = scanner.nextInt();
        int[] energy = new int[n];

        for (int i = 0; i < n; i++) {
            energy[i] = scanner.nextInt();
        }

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- Exactly `K` values must be selected.
- Every value can be selected at most once.
- Order does not matter.
- The sum must equal `T`, not merely be less than or equal to it.
- All values are positive.
- The answer counts combinations, not permutations.
- If `K = 0`, the empty selection has sum zero and is the only possible selection.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

1. Count combinations without printing them.
2. Add a sum constraint to combination generation.
3. Use increasing indices to avoid duplicate selections.
4. Prune a branch when its current sum already exceeds the target.
5. Use the smallest and largest possible remaining values to determine whether the target is still reachable.
6. Understand the difference between enumerating every answer and counting only valid answers.

</details>
