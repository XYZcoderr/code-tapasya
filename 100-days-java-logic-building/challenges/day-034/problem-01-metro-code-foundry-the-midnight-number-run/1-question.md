# Metro Code Foundry: The Midnight Number Run

## Story

At midnight, a city's automated metro network refreshes a set of diagnostic identifiers used by maintenance drones. Each identifier is a number of a fixed length. To keep the identifiers compatible with older signal equipment, only a selected collection of decimal digits may be used.

For example, if the permitted digits are `1`, `4`, and `7`, and every identifier must contain exactly three digits, valid identifiers include `111`, `147`, `417`, and `777`. A digit may appear more than once. An identifier cannot begin with zero because the task is to generate ordinary fixed-length positive integers, not padded strings.

The maintenance team wants the complete list in increasing numeric order. Your program must examine the candidate numbers systematically and keep only those whose every digit belongs to the permitted set.

## Problem statement

You are given:

- `L`: the required number of digits.
- `M`: the number of permitted digits.
- A collection of `M` distinct decimal digits.

Generate every positive integer that:

1. Has exactly `L` decimal digits.
2. Uses only digits from the permitted collection.
3. May reuse a permitted digit any number of times.
4. Does not begin with zero.

Print all valid numbers in increasing numeric order.

If no valid number exists, print `-1`.

## Input format

The first line contains two space-separated integers:

```text
L M
```

The second line contains `M` distinct digits, each between `0` and `9`.

## Output format

Print every valid number on its own line, in increasing numeric order.

If there are no valid numbers, print:

```text
-1
```

## Constraints

- `1 <= L <= 6`
- `1 <= M <= 10`
- Every permitted digit is an integer from `0` through `9`.
- All permitted digits are distinct.
- The input digits may be supplied in any order.
- Repetition of a permitted digit inside a generated number is allowed.

## Examples

### Example 1

**Input**
```text
3 3
1 4 7
```

**Output**
```text
111
114
117
141
144
147
171
174
177
411
414
417
441
444
447
471
474
477
711
714
717
741
744
747
771
774
777
```

**Explanation**

The number must contain exactly three digits, and each digit must be either `1`, `4`, or `7`.

There are `3 × 3 × 3 = 27` possible digit sequences. Since zero is not allowed, none are rejected for a leading zero. Every one of the 27 numbers is printed in increasing order.

### Example 2

**Input**
```text
2 3
0 2 5
```

**Output**
```text
20
22
25
50
52
55
```

**Explanation**

A two-digit number cannot begin with zero. Therefore, the valid first digits are `2` and `5`. The second digit may be `0`, `2`, or `5`.

The six valid numbers are printed in increasing order.

### Example 3

**Input**
```text
1 2
0 8
```

**Output**
```text
0
8
```

**Explanation**

A one-digit integer may be zero. The leading-zero restriction applies only when the number has more than one digit.

### Example 4

**Input**
```text
3 1
0
```

**Output**
```text
-1
```

**Explanation**

The only permitted digit is zero. Repeating it produces `000`, but `000` is not a three-digit positive integer. No valid number exists.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int length = scanner.nextInt();
        int count = scanner.nextInt();
        boolean[] allowed = new boolean[10];

        for (int i = 0; i < count; i++) {
            int digit = scanner.nextInt();
            allowed[digit] = true;
        }

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- A generated number must have exactly `L` digits.
- Repeated use of a permitted digit is allowed.
- The permitted digit list contains no duplicates.
- Leading zero is forbidden only when `L > 1`.
- For `L = 1`, zero is a valid one-digit number when it is permitted.
- Output must be in increasing numeric order.
- The input digit order must not affect the output order.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem introduces digit enumeration:

1. Define a finite range of candidate numbers with exactly `L` digits.
2. Inspect a candidate one digit at a time.
3. Check whether every digit belongs to an allowed set.
4. Reject a candidate as soon as a forbidden digit is found.
5. Preserve numeric ordering by examining candidates in increasing order.
6. Reason about how the number of candidates grows as the required length increases.

</details>
