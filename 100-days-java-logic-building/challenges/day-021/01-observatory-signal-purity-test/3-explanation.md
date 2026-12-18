# Conceptual Explanation — The Observatory's Signal Purity Test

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

Suppose N is composite. Then N = a × b for integers a and b with 1 < a ≤ b < N (the factors can be reordered so the smaller one is first). If both a and b were greater than √N, their product would be greater than N, which is impossible because a × b = N. Therefore at least one non-trivial factor is at most √N. The loop checks every integer divisor from 2 through √N, so it must find a divisor whenever N is composite. Conversely, if the loop finds d such that N % d = 0, d is a non-trivial divisor and N is composite. If it finds none, N cannot be composite and, because N > 1, it is prime.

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

1. If N is less than or equal to 1, it is not prime. This handles all negative integers, 0, and 1.
2. Try candidate divisors d beginning at 2 while d × d ≤ N.
3. If N is divisible by any candidate d, a divisor other than 1 and N exists, so N is not prime.
4. If no candidate divisor is found, N is prime.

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
