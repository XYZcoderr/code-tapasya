# Solution — Arctic Specimen Vault

## Java implementation

```java
import java.util.Scanner;

public class Main {
    public static long floorSquareRoot(long number) {
        long root = (long) Math.sqrt(number);

        while ((root + 1) <= number / (root + 1)) {
            root++;
        }

        while (root > number / root) {
            root--;
        }

        return root;
    }

    public static long ceilSquareRoot(long number) {
        long floorRoot = floorSquareRoot(number);

        if (floorRoot * floorRoot == number) {
            return floorRoot;
        }

        return floorRoot + 1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long left = scanner.nextLong();
        long right = scanner.nextLong();

        long firstRoot = ceilSquareRoot(left);
        long lastRoot = floorSquareRoot(right);

        long firstEligibleRoot = firstRoot;

        long remainder = firstEligibleRoot % 3;
        if (remainder != 0) {
            firstEligibleRoot += 3 - remainder;
        }

        StringBuilder result = new StringBuilder();

        for (long root = firstEligibleRoot; root <= lastRoot; root += 3) {
            long square = root * root;

            if (result.length() > 0) {
                result.append(" ");
            }

            result.append(square);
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

## Algorithm overview

The solution enumerates roots rather than interval values.

1. Calculate the smallest integer root whose square is at least `L`.
2. Calculate the largest integer root whose square is at most `R`.
3. Move the first root forward to the next multiple of `3`, if necessary.
4. Visit roots in increments of `3`.
5. For each root, calculate its square and append it to the output.
6. Print `-1` if no root was visited.

## Why the generated values need no digit-sum test

Every visited root is divisible by `3`.

If `root = 3t`, then:

\[
root^2 = (3t)^2 = 9t^2
\]

Therefore, the square is divisible by `3`.

The divisibility-by-3 rule says that a number is divisible by `3` exactly when its decimal digit sum is divisible by `3`.

So every generated square automatically satisfies the digit-sum condition. Rechecking the digit sum would be correct, but redundant.

## Why the root boundaries are correct

We need:

\[
L \le root^2 \le R
\]

For positive values, this is equivalent to:

\[
\sqrt L \le root \le \sqrt R
\]

Since `root` must be an integer:

- The first possible root is `ceil(sqrt(L))`.
- The last possible root is `floor(sqrt(R))`.

The helper methods calculate these integer boundaries.

## Why the square-root helper corrects the floating-point estimate

`Math.sqrt` returns a floating-point approximation. It is convenient for getting close to the answer, but integer-boundary decisions should not depend blindly on a floating-point result.

The helper starts with the cast of `Math.sqrt(number)` and then corrects it:

- Increase the root while the next integer is still a valid square root.
- Decrease the root while the current root is too large.

The comparison `root <= number / root` is an overflow-conscious way to express `root * root <= number` for positive values.

The input lower bound is at least `1`, so division by zero cannot occur in these helper methods.

## Why the first eligible root is adjusted

Suppose the first possible root is `7`.

The first multiple of `3` that is not smaller than `7` is `9`.

The remainder is:

`7 % 3 = 1`

The amount to add is:

`3 - 1 = 2`

So the adjusted root is `9`.

If the first possible root is already `9`, its remainder is zero and no adjustment is made.

After this adjustment, adding `3` repeatedly visits exactly the roots divisible by `3`.

## Complexity analysis

Let:

- `S = floor(sqrt(R)) - ceil(sqrt(L)) + 1`, the number of integer roots in the interval before divisibility filtering.
- `K` be the number of roots divisible by `3` in that root interval.

The algorithm performs:

- Constant-time boundary calculations, apart from a constant number of correction steps.
- One adjustment to reach the first multiple of `3`.
- Exactly `K` root iterations.

Therefore:

- **Time complexity:** `O(K)`, after constant-time root-bound calculations.
- **Auxiliary space:** `O(1)` excluding the output buffer.
- **Output storage:** `O(K * D)`, where `D` is the number of digits in an output value.

The original direct scan would inspect up to `R - L + 1` integers. The optimized method inspects only eligible square roots, approximately one root out of every three in the square-root interval.

## Correctness proof

We prove that the algorithm prints exactly the qualifying values in `[L, R]`.

**Every printed value is valid**

The loop visits only roots divisible by `3`. For each visited root `k`, it prints `k²`.

Because the root is an integer, `k²` is a perfect square. Because `3` divides `k`, `3` also divides `k²`. By the divisibility-by-3 digit-sum rule, the digit sum of `k²` is divisible by `3`.

The root bounds ensure:

\[
L \le k^2 \le R
\]

Therefore, every printed value satisfies all problem conditions.

**Every valid value is printed**

Consider any valid value `x` in `[L, R]`.

Because `x` is a perfect square, there is a positive integer `k` such that `x = k²`. The root-bound calculation includes every integer root whose square lies in the interval, so `k` lies between `firstRoot` and `lastRoot`.

Because the digit sum of `x` is divisible by `3`, the divisibility rule implies that `3` divides `x`. Since `x = k²` and `3` is prime, `3` must divide `k`.

The loop starts at the first multiple of `3` not smaller than `firstRoot` and advances by `3`. Therefore, it visits `k` and prints `k² = x`.

Thus, no valid value is missed.

**Order and uniqueness**

The roots are visited in strictly increasing order. Squaring positive increasing roots preserves their order. Each root is visited once, so each square is printed once and the output is increasing.

## Why this is an optimization rather than a different answer

A direct algorithm could scan every integer `x` from `L` to `R`, check whether it is a perfect square, and then check its digit sum.

The optimized algorithm does not weaken the conditions. It uses a mathematical implication to prove that every valid square must come from a root divisible by `3`.

It therefore removes impossible candidates before the loop begins.

This is the essence of search-space reduction: prove that some candidates cannot possibly be valid, then do not generate them.
