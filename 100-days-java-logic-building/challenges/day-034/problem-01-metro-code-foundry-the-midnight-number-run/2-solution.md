# Solution — Metro Code Foundry: The Midnight Number Run

## Java implementation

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

        long start = length == 1 ? 0 : powerOfTen(length - 1);
        long end = powerOfTen(length) - 1;

        StringBuilder result = new StringBuilder();

        for (long candidate = start; candidate <= end; candidate++) {
            long remaining = candidate;
            boolean valid = true;

            do {
                int digit = (int) (remaining % 10);

                if (!allowed[digit]) {
                    valid = false;
                    break;
                }

                remaining /= 10;
            } while (remaining > 0);

            if (valid) {
                result.append(candidate).append("\n");
            }
        }

        if (result.length() == 0) {
            System.out.println(-1);
        } else {
            System.out.print(result);
        }

        scanner.close();
    }

    private static long powerOfTen(int exponent) {
        long result = 1;

        for (int i = 0; i < exponent; i++) {
            result *= 10;
        }

        return result;
    }
}
```

## Algorithm

1. Read the required length `L` and the number of permitted digits `M`.
2. Create a boolean array of size ten. `allowed[d]` tells whether digit `d` is permitted.
3. Read each permitted digit and mark it as allowed.
4. Determine the smallest candidate:
   - `0` when `L = 1`.
   - `10^(L - 1)` when `L > 1`.
5. Determine the largest candidate: `10^L - 1`.
6. Examine each candidate in increasing order.
7. Extract its digits using remainder and division by ten.
8. If any extracted digit is not allowed, reject that candidate.
9. If every digit is allowed, append the candidate to the output.
10. Print all matches, or `-1` if no match exists.

## Why the boolean array is useful

The array has exactly ten positions because decimal digits range from zero through nine.

For example, if the permitted digits are `0`, `2`, and `5`:

- `allowed[0] = true`
- `allowed[2] = true`
- `allowed[5] = true`
- Every other position remains `false`.

Checking whether a digit is permitted then takes constant time:

```java
if (!allowed[digit]) {
    valid = false;
}
```

This is a direct application of a lookup table.

## Why the candidate range is correct

The smallest positive `L`-digit number is:

\[
10^{L-1}
\]

The largest `L`-digit number is:

\[
10^L-1
\]

For the special case `L = 1`, the task explicitly permits the one-digit integer zero. Therefore, the starting value is zero rather than one.

The loop examines exactly the numbers with the required number of digits.

## Why use `do-while` for digit extraction?

A `do-while` loop processes the number at least once.

That matters for candidate zero. If the number is zero, the first extracted digit is zero. The loop then ends because the remaining value is zero.

A normal `while (remaining > 0)` loop would not execute even once for zero and would fail to validate it.

## How digit extraction works

For a candidate such as `417`:

| Operation | Result |
|---|---:|
| `417 % 10` | 7 |
| `417 / 10` | 41 |
| `41 % 10` | 1 |
| `41 / 10` | 4 |
| `4 % 10` | 4 |
| `4 / 10` | 0 |

The digits are inspected from right to left. Their inspection order does not affect validity because every digit must belong to the permitted set.

## Complexity analysis

Let:

- `L` be the required number of digits.
- `C` be the number of candidate integers in the examined range.
- `K` be the number of valid output numbers.

There are at most `9 × 10^(L - 1)` candidates when `L > 1`. Each candidate has at most `L` digits.

- **Time complexity:** `O(C × L)`.
- **Allowed-digit lookup space:** `O(1)`, because the table always has ten entries.
- **Output storage:** `O(K × L)` characters in the `StringBuilder`.
- **Candidate numeric range:** `long` is used for safe arithmetic within the given constraint `L <= 6`.

The algorithm is intentionally exhaustive: it examines every number in the fixed-length range and validates its digits.

## Correctness proof

**Every printed number is valid.**

A candidate is printed only after its digit-extraction loop has inspected every decimal digit and found each digit marked as allowed. The candidate is drawn from the exact `L`-digit range, with zero included only for the one-digit case. Therefore every printed number has the required length and uses only permitted digits.

**Every valid number is printed.**

The candidate loop visits every integer in the required range in increasing order. Any valid number in that range is therefore examined. Since all of its digits are permitted, the validation loop never rejects it, and it is appended to the output.

**No valid number is printed more than once.**

The candidate loop visits each integer exactly once. Each candidate is appended at most once, after its complete digit check. Therefore no number is duplicated.

**The output is in increasing order.**

Candidates are examined from the smallest permitted range value to the largest, increasing by one. Appending valid candidates in that order produces increasing output.

## Important edge cases

- `L = 1` and zero is permitted.
- `L > 1` and zero is the only permitted digit.
- Every decimal digit is permitted.
- Only one non-zero digit is permitted.
- The input digit list is not sorted.
- A candidate contains a forbidden digit in its middle position.
