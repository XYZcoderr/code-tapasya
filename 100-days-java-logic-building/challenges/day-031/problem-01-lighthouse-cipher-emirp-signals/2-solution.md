# Solution — The Lighthouse Cipher

## Java implementation

```java
import java.util.Scanner;

public class Main {
    public static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }

        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }

        return true;
    }

    public static int reverseNumber(int number) {
        int reversed = 0;

        while (number > 0) {
            int digit = number % 10;
            reversed = reversed * 10 + digit;
            number /= 10;
        }

        return reversed;
    }

    public static boolean isEmirp(int number) {
        if (!isPrime(number)) {
            return false;
        }

        int reversed = reverseNumber(number);

        if (reversed == number) {
            return false;
        }

        return isPrime(reversed);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int left = scanner.nextInt();
        int right = scanner.nextInt();

        StringBuilder result = new StringBuilder();

        for (int candidate = left; candidate <= right; candidate++) {
            if (isEmirp(candidate)) {
                if (result.length() > 0) {
                    result.append(" ");
                }

                result.append(candidate);
            }
        }

        if (result.length() == 0) {
            System.out.println(-1);
        } else {
            System.out.println(result);
        }

        scanner.close();
    }
}
```

## Why this design is correct

The implementation separates the task into three small questions:

- `isPrime(number)`: Is this number prime?
- `reverseNumber(number)`: What number do its digits form in reverse order?
- `isEmirp(number)`: Does the candidate satisfy the complete Emirp definition?

The main method is responsible only for range enumeration and output construction. This separation makes the code easier to reason about and test.

## Step-by-step algorithm

For every integer `candidate` from `L` through `R`:

1. Test whether `candidate` is prime.
2. If it is not prime, reject it immediately. There is no reason to reverse it.
3. Reverse its digits.
4. If the reversed number equals the original, reject it because palindromes are excluded.
5. Test whether the reversed number is prime.
6. If it is prime, append the original candidate to the answer.
7. After the entire interval has been inspected, print the collected candidates or `-1` if none were found.

## Why the order of checks matters

The first primality test is a useful early rejection.

Suppose the candidate is `84`. It is not prime. Reversing it to `48` and testing `48` would not change the outcome: `84` can never satisfy the first condition. Rejecting it immediately avoids unnecessary work.

The palindrome check is performed before the second primality test. If `candidate` and `reversed` are equal, the candidate is disqualified regardless of primality. There is no need to test the same value for primality a second time.

## Why the prime loop uses `divisor <= number / divisor`

A number `n` is composite if it has a factor other than `1` and itself. If `n = a * b`, at least one of `a` or `b` must be no greater than the square root of `n`.

Therefore, checking possible divisors only up to the square root is sufficient.

The code uses:

`divisor <= number / divisor`

instead of:

`divisor * divisor <= number`

Both express the same mathematical boundary for positive integers, but division avoids a possible multiplication overflow in more general integer ranges.

For the stated constraints, either expression would be safe. The division form makes the helper more robust.

## Why digit reversal works

For a positive integer:

- `number % 10` extracts its last digit.
- `reversed * 10 + digit` appends that digit to the right side of the reversed value.
- `number / 10` removes the last digit using integer division.

For example, reversing `137`:

| Iteration | Remaining number | Extracted digit | Reversed value |
|---:|---:|---:|---:|
| 1 | 137 | 7 | 7 |
| 2 | 13 | 3 | 73 |
| 3 | 1 | 1 | 731 |

The constraints ensure that reversing a candidate never exceeds the supported `int` range.

## Complexity analysis

Let:

- `N = R - L + 1`, the number of candidates.
- `M` be the largest value among a candidate and its reversal.
- `D` be the number of decimal digits in a candidate.

For one candidate:

- Primality testing takes `O(sqrt(M))` time in the worst case.
- Digit reversal takes `O(D)` time.
- At most two primality tests are performed.

For the entire range:

- **Time complexity:** `O(N * (sqrt(M) + D))`.
- **Auxiliary space:** `O(1)` for the calculations of one candidate, excluding the output buffer.
- **Output storage:** `O(K * D)`, where `K` is the number of Emirp values printed.

The range scan is exhaustive: every integer in the interval is considered exactly once.

## Correctness argument

We prove that the algorithm prints exactly the Emirp numbers in `[L, R]`.

**Soundness — every printed number is valid**

A candidate is appended only when `isEmirp` returns true. That method first verifies that the candidate is prime, then verifies that its reversal is different, and finally verifies that the reversal is prime. Thus every printed candidate satisfies all three required conditions.

**Completeness — every valid number is printed**

The loop visits every integer from `L` to `R`, inclusive. Consider any Emirp number in this interval. It is visited by the loop. By definition, it passes the original primality test, has a different reversed value, and passes the reversed primality test. Therefore, it is appended to the result.

Since candidates are visited in increasing order and each candidate is visited once, the output contains every valid value exactly once and in increasing order.

## Implementation notes

- The solution does not store all candidates or all prime values.
- It rejects candidates as soon as a required condition fails.
- `StringBuilder` avoids repeatedly rebuilding an immutable string while collecting results.
- The code uses only beginner-level loops, conditionals, methods, integer arithmetic, and `Scanner`.
