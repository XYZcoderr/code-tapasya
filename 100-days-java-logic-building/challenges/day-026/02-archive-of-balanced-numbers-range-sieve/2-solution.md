# Solution — The Archive of Balanced Numbers

## Approach

1. Read L and R.
2. Allocate a `long[] sum` of length R + 1. Index x will hold the sum of positive proper divisors of x.
3. For each d from 1 through R / 2:
   - Start at 2 × d, the first multiple strictly greater than d.
   - Add d to sum[multiple] for every multiple d × 2, d × 3, ... up to R.
4. Scan x from L through R in ascending order.
5. If sum[x] == x, print x, using a boolean flag to manage spaces.
6. If no number was printed, print `NONE`.

Starting each divisor at 2d is what excludes the number itself and therefore constructs proper-divisor sums.

## Java implementation

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int left = scanner.nextInt();
        int right = scanner.nextInt();

        long[] divisorSum = new long[right + 1];

        for (int divisor = 1; divisor <= right / 2; divisor++) {
            for (int multiple = divisor * 2; multiple <= right; multiple += divisor) {
                divisorSum[multiple] += divisor;
            }
        }

        boolean found = false;

        for (int number = left; number <= right; number++) {
            if (divisorSum[number] == number) {
                if (found) {
                    System.out.print(" ");
                }
                System.out.print(number);
                found = true;
            }
        }

        if (!found) {
            System.out.println("NONE");
        } else {
            System.out.println();
        }
    }
}
```

## Explanation of the implementation

The `divisorSum` array is indexed by the number whose proper-divisor sum is being built. For each divisor, the inner loop visits only its multiples strictly greater than itself. This ensures the divisor contributes to every number it properly divides, but never to itself.

After preprocessing, the final loop checks the requested inclusive range. The `found` flag controls separators and determines whether `NONE` should be printed.

## Correctness proof

Fix any integer x in the requested range. The sieve visits every positive integer d up to R / 2 and adds d to each multiple greater than d. Therefore, whenever d is a positive proper divisor of x, x is one of the multiples visited for d and d is added to sum[x]. Conversely, if d is added to sum[x], then x is a multiple of d and x > d, so d is a positive proper divisor of x. Thus sum[x] contains every positive proper divisor of x exactly once and contains no other values. Consequently, sum[x] == x if and only if x is perfect. The final scan visits x from L to R in increasing order, so all reported perfect numbers are in ascending order. If no equality is found, printing NONE correctly represents an empty result.

## Complexity analysis

Time: O(R log R) for the divisor-sum sieve, because each d contributes to approximately R / d multiples, followed by O(R − L + 1) for the range scan. More precisely, the accumulation work is proportional to R × (1/2 + 1/3 + ... + 1/floor(R/2)), which is O(R log R). Space: O(R) for the long array of divisor sums.

## Implementation pitfalls

- The range is inclusive: both L and R must be checked.
- The divisor itself is not a proper divisor of itself. Start updates at 2 × d, not d.
- Use `long[]` for accumulated divisor sums to avoid overflow in the sum values.
- A number with no proper divisors other than 1 is not automatically perfect; compare the full sum with the number.
- Print `NONE` only if no perfect number was found in the requested range.
- Use a boolean flag to format spaces. Do not print a trailing space.
- The sieve requires memory proportional to R. The upper bound of 1,000,000 makes this practical.
- Do not rebuild the divisor sum independently for every x; that would repeat work and lose the central benefit of the sieve.
- The update loop starts at 2d because d itself is excluded, and proceeds in increments of d.
