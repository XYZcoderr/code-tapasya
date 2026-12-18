# Related Questions and Interview Follow-ups — The Tidal Observatory's Array Layouts

## 1. Why can divisors be discovered in pairs?

If d divides N, then N / d is also an integer divisor. Their product is N.

## 2. Why is it sufficient to inspect candidates through the square root?

If both members of a factor pair were greater than √N, their product would exceed N. At least one member is therefore at most √N.

## 3. Why does the second pass run in descending order?

The paired value is N / d. As d decreases, N / d increases, so the larger divisors are emitted in ascending order.

## 4. Why must a perfect-square root be handled specially?

For N = k², the pair is (k, k). It is one divisor, not two copies of the same divisor.

## 5. Can this output be produced in O(√N) time without storing divisors?

Yes. Print the smaller divisors in ascending order, then print their paired larger divisors by traversing the smaller candidates in reverse.

## 6. What is the auxiliary space complexity?

O(1), because the algorithm uses a fixed number of variables and does not allocate a divisor collection.

## 7. How would you find only the number of divisors?

Count each successful candidate d. Add two for a distinct paired divisor, but add one when d equals N / d.

## 8. How would this change if N could be zero?

Zero has infinitely many positive divisors because every positive integer divides zero. The finite-list task would no longer have a valid finite output.

## 9. What if N were negative?

The positive divisors of a negative integer are usually defined as the positive divisors of its absolute value, but the input contract would need to state this explicitly.

## 10. When would storing divisors be a reasonable choice?

When later operations need random access, sorting under a different rule, or repeated reuse of the divisor list. For one ordered print, the two-pass method avoids storage.

