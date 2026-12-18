# Conceptual Explanation — The Underground Tunnel Factor Hunt

## 1. What are we really trying to decide?

A divisor is a whole number that divides another whole number with remainder zero. For example, 18 has positive divisors 1, 2, 3, 6, 9, and 18.

A prime number has exactly two positive divisors:
- 1
- the number itself

A composite number has more than two positive divisors. The number 1 is a special case: it has exactly one positive divisor, so it is neither prime nor composite.

## 2. Why a direct search is wasteful

A first attempt might test every integer from 2 through N − 1. That is logically correct: if any such value divides N, N is composite. But it performs many checks that are mathematically unnecessary.

For example, consider 36:
- 2 pairs with 18.
- 3 pairs with 12.
- 4 pairs with 9.
- 6 pairs with 6.
- After 6, the factor pairs merely appear in reverse order: 9 with 4, 12 with 3, and 18 with 2.

The turning point is √36 = 6. Once the smaller member of every factor pair has been considered, the remaining larger members cannot reveal a new factor pair.

## 3. The square-root insight from first principles

For a composite positive integer N, there are integers a and b such that N = a × b and both are greater than 1. Without loss of generality, let a ≤ b. If a were greater than √N, then b would also be at least a and therefore greater than √N. Their product would then be greater than N, contradicting a × b = N. Thus a ≤ √N. An increasing search from 2 through √N must encounter a non-trivial divisor. Once d is found, N / d is its matching factor and their product is exactly N. If no divisor exists in that interval, no factor pair can exist at all, so N is prime. The equality boundary matters: for N = 49, d = 7 and d² = N; excluding equality would miss this factor.

Think of arranging N identical tiles into a rectangle. The side lengths are a factor pair. If both side lengths were longer than √N, the rectangle would contain more than N tiles. Therefore at least one side must be no longer than √N. Searching up to that boundary is enough to discover whether a non-trivial rectangle exists.

## 4. Why the loop condition is written this way in Java

The mathematical condition is:

```java
divisor * divisor <= number
```

For a 32-bit integer, multiplication can overflow before the comparison is performed. An overflowed result can become negative or otherwise incorrect. Since `number` is positive at this point, the equivalent condition:

```java
divisor <= number / divisor
```

avoids multiplication and uses integer division. This is an exact integer comparison, not an approximation.

## 5. How the algorithm thinks

1. If N ≤ 1, print `NOT PRIME` and stop.
2. Start d at 2.
3. While d ≤ N / d, test whether N % d equals 0. This is the integer-safe form of d² ≤ N for positive N.
4. When a divisor is found, compute the paired factor B = N / d. Print `COMPOSITE`, then d and B. Since divisors are checked in increasing order, d ≤ B.
5. If the loop finishes without finding a divisor, print `PRIME`.

## 6. Dry-run table

Use N = 49 to see why the equality boundary matters:

| Candidate divisor | 49 % divisor | Decision |
|---:|---:|---|
| 2 | 1 | Not a divisor |
| 3 | 1 | Not a divisor |
| 4 | 1 | Not a divisor |
| 5 | 4 | Not a divisor |
| 6 | 1 | Not a divisor |
| 7 | 0 | Divisor found; 49 = 7 × 7 |

The loop must test 7 because 7 is exactly √49. A condition that stops before 7 would incorrectly call 49 prime.

## 7. Common misconceptions

- **“1 is prime because it is divisible by 1 and itself.”** The two divisors must be distinct. For 1, those descriptions refer to the same divisor.
- **“Every odd number is prime.”** 9, 15, 21, and 25 are odd composites.
- **“If I did not find a divisor below N, it is prime.”** The useful stopping boundary is √N, not N.
- **“A factor larger than √N might be the only factor.”** Its paired factor must be smaller than √N, so that smaller factor would have been found first.
- **“A square-root loop can stop strictly before the square root.”** It must include equality for perfect squares.

## 8. Where this idea appears beyond this exercise

The broader engineering lesson is to search only the region that can contain a first or smallest witness. This pattern appears in factor-pair algorithms, optimization of exhaustive searches, bounding work using mathematical invariants, and designing algorithms whose correctness depends on a proven stopping condition.

## 9. Transferable lessons

1. Start with a correct brute-force idea.
2. Look for symmetry or paired structure in the work.
3. Prove that one half of the search space is redundant.
4. Translate the proof into an exact loop boundary.
5. Check boundary values where equality changes the result.
6. Consider machine arithmetic: a mathematically valid expression can still overflow in code.
