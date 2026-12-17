# Complete Explanation — The Archive of Balanced Numbers

## 1. Why a range query changes the algorithm

The primary problem asks about one number. Divisor-pair enumeration is efficient for that task.

This problem asks for every perfect number in a range. If we independently enumerate divisors for every number, the same divisor relationships are rediscovered many times. We can share that work.

## 2. Build all proper-divisor sums together

Create an array where index x stores the sum of positive proper divisors of x.

For a fixed divisor d, its proper multiples are:

```text
2d, 3d, 4d, ... , largest multiple not exceeding R
```

Add d to each of those positions. Once every possible d has been processed, every array position contains its complete proper-divisor sum.

## 3. Why start at 2d?

The value d divides itself, but it is not a proper divisor of itself. Starting at 2d excludes the number itself automatically.

## 4. Why the sieve is correct

Fix any integer x in the requested range. The sieve visits every positive integer d up to R / 2 and adds d to each multiple greater than d. Therefore, whenever d is a positive proper divisor of x, x is one of the multiples visited for d and d is added to sum[x]. Conversely, if d is added to sum[x], then x is a multiple of d and x > d, so d is a positive proper divisor of x. Thus sum[x] contains every positive proper divisor of x exactly once and contains no other values. Consequently, sum[x] == x if and only if x is perfect. The final scan visits x from L to R in increasing order, so all reported perfect numbers are in ascending order. If no equality is found, printing NONE correctly represents an empty result.

## 5. Complexity: why this is better for a range

For each d, the inner loop performs roughly R / d updates. Summing over d gives a harmonic series:

```text
R/2 + R/3 + R/4 + ... + R/floor(R/2)
```

This is O(R log R). The final scan takes O(R − L + 1). The array uses O(R) space.

The important lesson is that preprocessing shares work across many candidate numbers.

## 6. Detailed dry run

## Trace: L = 1, R = 30

Initially every divisor sum is zero.

Process divisor 1: add 1 to 2, 3, 4, ..., 30.

Process divisor 2: add 2 to 4, 6, 8, ..., 30.

Process divisor 3: add 3 to 6, 9, 12, ..., 30.

Continue in the same way for every divisor up to 15. Each number receives exactly the values that divide it properly.

Selected completed sums:

| Number | Proper divisors | Sum | Perfect? |
|---:|---|---:|---|
| 1 | None | 0 | No |
| 6 | 1, 2, 3 | 6 | Yes |
| 12 | 1, 2, 3, 4, 6 | 16 | No |
| 28 | 1, 2, 4, 7, 14 | 28 | Yes |
| 30 | 1, 2, 3, 5, 6, 10, 15 | 42 | No |

The ascending range scan prints `6 28`.

## Trace: L = 7, R = 27

The sieve still computes all divisor sums through 27. The final scan checks only 7 through 27. The perfect number 6 is below the range, and 28 is above it. No equality is found, so output is `NONE`.

## Trace: L = 1, R = 1

The array has entries for index 0 and index 1. No divisor update adds anything to index 1 because 1 is not a proper divisor of itself. Its sum is zero. The range scan finds no perfect number and prints `NONE`.


## 7. Java implementation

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

## 8. Common mistakes

- The range is inclusive: both L and R must be checked.
- The divisor itself is not a proper divisor of itself. Start updates at 2 × d, not d.
- Use `long[]` for accumulated divisor sums to avoid overflow in the sum values.
- A number with no proper divisors other than 1 is not automatically perfect; compare the full sum with the number.
- Print `NONE` only if no perfect number was found in the requested range.
- Use a boolean flag to format spaces. Do not print a trailing space.
- The sieve requires memory proportional to R. The upper bound of 1,000,000 makes this practical.
- Do not rebuild the divisor sum independently for every x; that would repeat work and lose the central benefit of the sieve.
- The update loop starts at 2d because d itself is excluded, and proceeds in increments of d.

## 9. Transferable lessons

1. When many related queries ask for the same kind of information, consider preprocessing.
2. Reverse the perspective: instead of asking which divisors belong to each number, ask which numbers each divisor contributes to.
3. Encode the definition directly in the update boundary.
4. Separate preprocessing from querying.
5. Use a sieve when shared contributions are cheaper than repeated independent calculations.
