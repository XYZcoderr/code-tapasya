# Aurora Array: Calibration Pairs Without Echoes

## Story

An observatory is calibrating a wide-field telescope. Two calibration filters are mounted together for each measurement, and their combined adjustment value must equal a required target.

The filter inventory contains repeated adjustment values because several physical filters were manufactured with identical settings. For calibration reporting, however, the observatory does not want a list of physical filter identities. It wants a catalogue of **distinct value combinations**.

For example, if the inventory contains three filters with adjustment value `4` and two filters with adjustment value `6`, the combination `(4, 6)` should appear only once in the catalogue, even though several physical pairs can produce it.

The order of the two values does not create a new combination. `(4, 6)` and `(6, 4)` are the same calibration combination.

Your task is to enumerate every distinct value pair whose sum equals the target, without reporting duplicates.

## Problem statement

You are given:

- An integer `N`, the number of available filters.
- An integer `T`, the required combined adjustment value.
- An array `value` containing `N` integers. Values may repeat.

Find every **distinct unordered pair of values** `(a, b)` such that:

1. `a <= b`.
2. `a + b = T`.
3. The input contains enough occurrences to choose two different filters:
   - If `a != b`, each value must occur at least once.
   - If `a == b`, that value must occur at least twice.

Print each distinct pair exactly once, in increasing lexicographic order: first by `a`, then by `b`.

## Input format

The first line contains two space-separated integers:

```text
N T
```

The second line contains `N` space-separated integers.

## Output format

Print one pair per line:

```text
a b
```

Each pair must be printed only once.

If no valid distinct value pair exists, print:

```text
-1
```

## Constraints

- `2 <= N <= 5,000`
- `-1,000,000,000 <= T <= 1,000,000,000`
- `-1,000,000,000 <= value[i] <= 1,000,000,000`
- The sum of two input values fits in Java's `long` type.
- The input may contain many repeated values.
- Negative values and zero are allowed.

## Examples

### Example 1

**Input**
```text
8 10
2 8 4 6 4 6 5 5
```

**Output**
```text
2 8
4 6
5 5
```

**Explanation**

- `(2, 8)` is one distinct value pair.
- `(4, 6)` appears from multiple physical choices, but it is printed once.
- `(5, 5)` is valid because the value `5` occurs twice.

The pair `(8, 2)` is not printed because the order of values does not create a different combination.

### Example 2

**Input**
```text
6 8
4 4 4 1 7 3
```

**Output**
```text
1 7
4 4
```

**Explanation**

- `1 + 7 = 8`.
- `4 + 4 = 8`, and at least two occurrences of `4` exist.
- The three physical ways to choose two `4` values still represent one distinct value pair.

### Example 3

**Input**
```text
4 10
1 9 2 8
```

**Output**
```text
1 9
2 8
```

**Explanation**

Both value combinations sum to `10`. Each is printed once.

### Example 4

**Input**
```text
3 6
1 5 2
```

**Output**
```text
1 5
```

**Explanation**

The value `3` is absent, and there is only one occurrence of each listed value. The pair `(3, 3)` is not possible. The pair `(1, 5)` is valid.

### Example 5

**Input**
```text
4 8
4 1 7 2
```

**Output**
```text
1 7
```

**Explanation**

Although `4 + 4 = 8`, only one occurrence of `4` exists. A filter cannot be paired with itself, so `(4, 4)` is invalid.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        long target = scanner.nextLong();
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

- Report value pairs, not original indices.
- A pair is unordered: `(a, b)` and `(b, a)` are the same.
- Repeated physical combinations must be collapsed into one output pair.
- A pair `(a, a)` requires at least two occurrences of `a`.
- Sort the values before enumerating pairs.
- Output pairs in increasing order by first value, then second value.
- Do not use a set as a substitute for understanding the duplicate rules; the intended learning is to control duplicates through sorted order and loop boundaries.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This is a more demanding form of nested enumeration. You must distinguish between physical choices and distinct value combinations.

You will learn to:

1. Sort data to make equal values adjacent.
2. Enumerate pairs in a canonical order.
3. Skip repeated first values and repeated second values safely.
4. Enforce the two-occurrence requirement for equal-value pairs.
5. Use the sorted order to stop checking partners that are already too large.
6. Explain why the search remains quadratic even after duplicate suppression.

</details>
