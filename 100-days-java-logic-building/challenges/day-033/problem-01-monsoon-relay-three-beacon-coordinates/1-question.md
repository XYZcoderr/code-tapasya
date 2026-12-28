# Monsoon Relay: The Three-Beacon Alignment

## Story

A coastal emergency network uses small relay beacons to coordinate rescue teams during severe monsoon conditions. Each beacon contributes a signal-strength score. For a particular rescue corridor, the network must activate exactly three distinct beacons whose combined signal strength equals a prescribed target.

The operations team does not merely need to know whether such a trio exists. It needs the coordinates of **every** valid trio so that technicians can inspect all possible configurations.

Each beacon has a unique position in the inventory, even when two beacons happen to have the same signal strength. A trio is identified by its three positions.

Your task is to inspect every possible selection of three distinct beacon positions and report those whose signal strengths add up to the target.

## Problem statement

You are given:

- An integer `N`, the number of beacons.
- An integer `T`, the required total signal strength.
- An array `strength` of `N` integers, where `strength[i]` is the signal strength of the beacon at zero-based index `i`.

Find every triple of indices `(i, j, k)` satisfying:

1. `0 <= i < j < k < N`.
2. `strength[i] + strength[j] + strength[k] = T`.

Print each valid triple of indices exactly once, in the order discovered by nested enumeration: increasing `i`, then increasing `j`, then increasing `k`.

If no valid triple exists, print `-1`.

## Input format

The first line contains two space-separated integers:

```text
N T
```

The second line contains `N` space-separated integers representing the beacon signal strengths.

## Output format

For every valid triple, print one line containing three zero-based indices:

```text
i j k
```

If no valid triple exists, print:

```text
-1
```

## Constraints

- `3 <= N <= 400`
- `-1,000,000,000 <= T <= 1,000,000,000`
- `-1,000,000,000 <= strength[i] <= 1,000,000,000`
- The sum of any three input values fits in Java's `long` type.
- Values may be negative, zero, positive, or repeated.

## Examples

### Example 1

**Input**
```text
7 12
2 4 6 1 5 7 3
```

**Output**
```text
0 1 2
1 3 5
1 4 6
2 3 4
```

**Explanation**

- Indices `(0, 1, 2)` contain `2, 4, 6`; their sum is `12`.
- Indices `(1, 3, 5)` contain `4, 1, 7`; their sum is `12`.
- Indices `(1, 4, 6)` contain `4, 5, 3`; their sum is `12`.
- Indices `(2, 3, 4)` contain `6, 1, 5`; their sum is `12`.

Every triple uses three different positions, and every position triple is reported once.

### Example 2

**Input**
```text
5 9
3 3 3 3 3
```

**Output**
```text
0 1 2
0 1 3
0 1 4
0 2 3
0 2 4
0 3 4
1 2 3
1 2 4
1 3 4
2 3 4
```

**Explanation**

Every selection of three distinct positions is valid because `3 + 3 + 3 = 9`. Equal values do not make the positions identical.

### Example 3

**Input**
```text
4 100
10 20 30 40
```

**Output**
```text
-1
```

**Explanation**

No three distinct positions have values that sum to `100`.

### Example 4

**Input**
```text
3 6
1 2 3
```

**Output**
```text
0 1 2
```

**Explanation**

The smallest allowed array size has exactly one possible triple. Its sum is `6`.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        long target = scanner.nextLong();
        int[] strength = new int[n];

        for (int i = 0; i < n; i++) {
            strength[i] = scanner.nextInt();
        }

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- Indices are zero-based.
- A triple must use three distinct positions.
- Only triples with `i < j < k` are valid.
- Equal values at different positions are allowed and can produce different index triples.
- Print every valid triple; do not stop after the first one.
- Preserve the original array. Do not sort it because the output refers to original positions.
- Use `long` for the sum to avoid overflow when adding three `int` values.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This is a triple-enumeration problem. It extends pair enumeration by introducing a third choice dimension.

You will learn to:

1. Define a candidate as three distinct positions.
2. Use three nested loops with carefully chosen boundaries.
3. Generate every index triple exactly once.
4. Distinguish repeated values from repeated position combinations.
5. Derive the number of possible triples.
6. Understand why adding another nested choice increases the search cost from quadratic to cubic.

</details>
