# Solution — Deep-Sea Beacon: The Divisibility Audit

## Java implementation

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

        long start = length == 1 ? 0 : powerOfTen(length - 1);
        long end = powerOfTen(length) - 1;

        long validCount = 0;

        for (long candidate = start; candidate <= end; candidate++) {
            long remaining = candidate;
            boolean validDigits = true;

            do {
                int digit = (int) (remaining % 10);

                if (!allowed[digit]) {
                    validDigits = false;
                    break;
                }

                remaining /= 10;
            } while (remaining > 0);

            if (validDigits && candidate % divisor == 0) {
                validCount++;
            }
        }

        System.out.println(validCount);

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

1. Read `L`, `M`, and positive divisor `D`.
2. Build a boolean lookup table for the permitted digits.
3. Compute the smallest and largest candidate values for the required length.
4. Enumerate every candidate in increasing order.
5. Extract each candidate's digits using `% 10` and `/ 10`.
6. Reject a candidate immediately if any digit is not permitted.
7. If all digits are permitted, check whether `candidate % D == 0`.
8. Increment the answer count only when both conditions pass.
9. Print the final count.

## Why check digit validity before divisibility?

The program needs both conditions to hold.

If a candidate contains a forbidden digit, it is already invalid. Performing a divisibility operation cannot make it valid.

Checking digit membership first can avoid unnecessary remainder operations for candidates that fail early.

This ordering is a small example of arranging validation checks so inexpensive rejection happens first.

## Why the count uses `long`

The maximum number of candidates is below one million for `L <= 6`, so an `int` would be sufficient for this exact constraint. The solution uses `long` for the count to make the numeric intent explicit and leave room for future constraint expansion.

The candidate itself also uses `long` so the power-of-ten range is represented safely.

## Complexity analysis

Let `C` be the number of candidates in the fixed-length numeric interval, and let `L` be the number of digits.

- Every candidate is examined once.
- Each candidate has at most `L` digits.
- Each digit check is constant time.
- Divisibility is checked once for each candidate whose digits are all permitted.

Therefore:

- **Time complexity:** `O(C × L)`.
- **Auxiliary space:** `O(1)`.
- **Output space:** `O(1)`, because only a count is printed.

The algorithm does not store the valid numbers.

## Correctness proof

**Every counted candidate is valid.**

The count increases only when `validDigits` remains true after every digit has been checked and `candidate % divisor == 0`. The candidate is taken from the exact required-length range. Therefore every counted candidate satisfies the length, allowed-digit, leading-zero, and divisibility conditions.

**Every valid candidate is counted.**

The candidate loop visits every integer in the required-length range. Consider any valid candidate. Every digit belongs to the allowed set, so the digit-validation loop does not reject it. It is divisible by the positive divisor, so the divisibility condition succeeds and the count increases exactly once.

**No candidate is counted more than once.**

The candidate loop visits each integer exactly once. The count increases at most once during each iteration. Therefore no candidate contributes more than one to the answer.

## Special case: zero

For `L = 1`, the candidate range starts at zero.

If zero is permitted, its only digit passes the membership test. Since the divisor is positive:

\[
0 \bmod D = 0
\]

Therefore zero is counted.

For `L > 1`, the candidate range begins at `10^(L - 1)`, so zero and leading-zero representations are not considered.

## Why this is still enumeration

The divisibility test does not replace candidate generation. It is an additional predicate applied to each candidate.

This is the central lesson of constrained enumeration:

- Generate a candidate.
- Check every required condition.
- Count or emit the candidate only when all conditions pass.
