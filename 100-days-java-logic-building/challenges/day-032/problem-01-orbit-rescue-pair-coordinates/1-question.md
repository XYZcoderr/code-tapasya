# Orbit Rescue: Pair Coordinates for the Last Escape Pod

## Story

A damaged research vessel is preparing its final escape pod. The pod has a strict payload limit represented by a target mass. The onboard inventory system has recorded the mass of every available supply crate.

The rescue coordinator needs to identify every possible pair of crates whose combined mass exactly matches the pod's target capacity.

A crucial detail: two crates are different physical objects even when they have the same mass. If crate number `1` weighs `4` units and crate number `5` also weighs `4` units, choosing the first crate with a particular second crate is a different selection from choosing the fifth crate with that same second crate.

The inventory system therefore identifies crates by their **positions in the input list**, not just by their masses.

Your job is to enumerate every valid pair of distinct crate positions.

## Problem statement

You are given:

- An integer `N`, the number of supply crates.
- An integer `T`, the exact target mass.
- An array `mass` of `N` integers, where `mass[i]` is the mass of the crate at zero-based index `i`.

Find every pair of indices `(i, j)` satisfying all of the following:

1. `0 <= i < j < N`.
2. `mass[i] + mass[j] = T`.

Print each valid pair as two zero-based indices, in the order in which the nested-loop enumeration discovers it: increasing `i`, and for the same `i`, increasing `j`.

If no pair exists, print `-1`.

## Input format

The first line contains two space-separated integers:

```text
N T
```

The second line contains `N` space-separated integers representing the crate masses.

## Output format

For every valid pair, print one line:

```text
i j
```

The indices must be zero-based.

If no valid pair exists, print:

```text
-1
```

## Constraints

- `2 <= N <= 2,000`
- `-1,000,000,000 <= T <= 1,000,000,000`
- `-1,000,000,000 <= mass[i] <= 1,000,000,000`
- The input contains exactly `N` array elements.
- The sum of two array elements fits in Java's `long` type.
- The array may contain negative values, zeroes, positive values, and duplicates.

## Examples

### Example 1

**Input**
```text
6 10
2 8 4 6 5 5
```

**Output**
```text
0 1
2 3
4 5
```

**Explanation**

- `mass[0] + mass[1] = 2 + 8 = 10`.
- `mass[2] + mass[3] = 4 + 6 = 10`.
- `mass[4] + mass[5] = 5 + 5 = 10`.

All three pairs use different positions, and every pair is printed.

### Example 2

**Input**
```text
5 8
4 4 4 4 4
```

**Output**
```text
0 1
0 2
0 3
0 4
1 2
1 3
1 4
2 3
2 4
3 4
```

**Explanation**

Every two distinct crate positions form a valid pair because `4 + 4 = 8`.

The fact that the masses are equal does not make the physical crates identical. The required output is about pairs of positions.

### Example 3

**Input**
```text
5 7
1 2 3 4 5
```

**Output**
```text
1 4
2 3
```

**Explanation**

There are two valid pairs:
- Indices `1` and `4`: `2 + 5 = 7`.
- Indices `2` and `3`: `3 + 4 = 7`.

### Example 4

**Input**
```text
4 100
-10 0 20 30
```

**Output**
```text
-1
```

**Explanation**

No two distinct positions contain values that sum to `100`.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        long target = scanner.nextLong();
        int[] mass = new int[n];

        for (int i = 0; i < n; i++) {
            mass[i] = scanner.nextInt();
        }

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- Indices are zero-based.
- A pair must use two different positions.
- Only pairs with `i < j` are valid. This prevents printing both `(i, j)` and `(j, i)`.
- Equal values at different positions are allowed.
- Every valid index pair must be printed. Do not stop after the first match.
- Preserve the original array order. Do not sort the array.
- Use a `long` expression for the sum so that adding two valid `int` values cannot overflow an `int`.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem introduces **nested enumeration**: for each first position, inspect every later position as a possible partner.

You will learn to:

1. Define a search space over pairs of positions.
2. Use `i < j` to represent each unordered pair exactly once.
3. Distinguish object identity (array position) from object value.
4. Handle duplicate values without accidentally discarding valid position pairs.
5. Explain why two nested loops produce quadratic work.
6. Recognize when exhaustive pair enumeration is the correct requirement.

</details>
