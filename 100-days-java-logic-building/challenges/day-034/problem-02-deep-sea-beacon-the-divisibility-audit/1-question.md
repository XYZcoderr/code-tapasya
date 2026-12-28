# Deep-Sea Beacon: The Divisibility Audit

## Story

A deep-sea research station sends numeric beacon identifiers to an underwater relay. The station has strict hardware rules: every identifier must have a fixed number of digits, and every digit must come from a permitted set.

There is a second requirement. The relay can process only identifiers divisible by a calibration divisor `D`. The research team needs to know how many identifiers satisfy both rules.

The team does not want the actual identifiers printed. It needs one exact count for the calibration report.

Your task is to enumerate every fixed-length candidate, validate its digits, test divisibility, and count the candidates that satisfy both conditions.

## Problem statement

You are given:

- `L`: the required number of digits.
- `M`: the number of permitted digits.
- `D`: a positive divisor.
- A collection of `M` distinct decimal digits.

Count the positive integers that:

1. Have exactly `L` decimal digits.
2. Use only digits from the permitted collection.
3. May reuse a permitted digit any number of times.
4. Do not begin with zero.
5. Are divisible by `D`.

For `L = 1`, the one-digit integer zero is included if zero is permitted and `D` divides zero. In this problem, divisibility follows the standard mathematical definition: zero is divisible by every positive integer.

Print the count.

## Input format

The first line contains three space-separated integers:

```text
L M D
```

The second line contains `M` distinct decimal digits.

## Output format

Print one integer: the number of candidates satisfying every condition.

## Constraints

- `1 <= L <= 6`
- `1 <= M <= 10`
- `1 <= D <= 1,000,000,000`
- Every permitted digit is an integer from `0` through `9`.
- All permitted digits are distinct.
- The input digits may be supplied in any order.
- Repetition of a permitted digit is allowed.

## Examples

### Example 1

**Input**
```text
2 3 5
0 2 5
```

**Output**
```text
4
```

**Explanation**

The valid two-digit numbers using only `{0, 2, 5}` are:

`20, 22, 25, 50, 52, 55`

Among them, the numbers divisible by `5` are `20`, `25`, `50`, and `55`.

Therefore, the count is `4`.

### Example 2

**Input**
```text
3 2 3
1 2
```

**Output**
```text
2
```

**Explanation**

The three-digit numbers using only `1` and `2` are:

`111, 112, 121, 122, 211, 212, 221, 222`

The digit sum determines divisibility by `3`.

- `111`: digit sum `3`, divisible.
- `112`: digit sum `4`, not divisible.
- `121`: digit sum `4`, not divisible.
- `122`: digit sum `5`, not divisible.
- `211`: digit sum `4`, not divisible.
- `212`: digit sum `5`, not divisible.
- `221`: digit sum `5`, not divisible.
- `222`: digit sum `6`, divisible.

There are exactly two divisible values: `111` and `222`.

### Example 3

**Input**
```text
1 2 7
0 7
```

**Output**
```text
2
```

**Explanation**

The one-digit candidates are `0` and `7`. Both are divisible by `7`, so the count is `2`.

### Example 4

**Input**
```text
2 1 3
0
```

**Output**
```text
0
```

**Explanation**

The only two-character digit sequence is `00`, but it is not a two-digit positive integer because it begins with zero. Therefore, no candidate is counted.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int length = scanner.nextInt();
        int count = scanner.nextInt();
        long divisor = scanner.nextLong();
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

- The output is a count, not a list of numbers.
- The number must have exactly `L` digits.
- Repetition of permitted digits is allowed.
- Leading zero is forbidden only when `L > 1`.
- For `L = 1`, zero is a valid candidate if permitted.
- `D` is always positive.
- Zero is divisible by every positive divisor.
- A candidate is counted only when both digit membership and divisibility checks pass.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This challenge combines two independent validity conditions:

1. A digit-level condition: every digit belongs to the permitted set.
2. A whole-number condition: the complete number is divisible by `D`.

You will learn to enumerate candidates, reject invalid digit patterns, apply a divisibility condition, and aggregate valid candidates into a count.

</details>
