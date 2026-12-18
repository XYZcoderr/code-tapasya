# Related Questions and Interview Follow-ups — The Archive of Balanced Numbers

## 1. Why is this approach called a sieve?

It systematically contributes each divisor to all numbers it divides, building many answers together instead of solving each number independently.

## 2. Why does the update for divisor d start at 2d?

The multiple d itself is the number, not a proper divisor of itself. The first valid multiple strictly greater than d is 2d.

## 3. Why does every proper divisor get added exactly once?

Each positive divisor d has one corresponding outer-loop iteration, and x appears exactly once in that iteration's multiples when d divides x and d < x.

## 4. Why is a long array used?

The accumulated sum of proper divisors can be larger than a 32-bit integer for some values within the range, so long provides safer accumulation.

## 5. What is the time complexity of the sieve?

The number of updates is approximately R/1 + R/2 + ... in harmonic form, excluding the first multiple, giving O(R log R) time.

## 6. How does this compare with checking each number independently?

Independent factor-pair enumeration costs roughly O(R√R) across all values up to R. The sieve shares divisor work and runs in O(R log R).

## 7. Why is the output scan separate from the sieve?

The sieve first completes every divisor sum. Only then can each number be classified reliably. A separate ascending scan also guarantees sorted output.

## 8. What happens if the requested range contains no perfect numbers?

The program prints exactly `NONE`, with no extra spaces or labels.

## 9. Could the sieve be limited to L through R only?

A divisor sum for x may depend on divisors much smaller than L. One can still allocate and compute enough information for every x in the interval, but the simple and clear implementation builds sums through R.

## 10. What other problems use the same divisor-sieve pattern?

The same technique can build proper-divisor sums, count divisors, identify abundant or deficient numbers, and precompute divisor-based properties for many queries.

