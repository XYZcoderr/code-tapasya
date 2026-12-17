# Complete Explanation — The Tidal Observatory's Array Layouts

## 1. The mathematical object: a divisor

A positive integer D divides N exactly when division leaves remainder zero:

```java
N % D == 0
```

For example, the positive divisors of 18 are 1, 2, 3, 6, 9, and 18. The values 4, 5, 7, and so on are not divisors because they leave a non-zero remainder.

## 2. The first correct approach

A direct solution tests every candidate from 1 through N. It is easy to understand and correct, but it takes O(N) time. When N is large, many checks are redundant.

## 3. The key observation: divisors travel in pairs

If D divides N, then Q = N / D is also an integer divisor. The pair satisfies D × Q = N.

For N = 36, the pairs are (1, 36), (2, 18), (3, 12), (4, 9), and (6, 6). Notice that after the pair (6, 6), the pairs would only repeat in reverse.

## 4. Why the square-root boundary is sufficient

For every positive divisor d of N, there is a paired positive divisor q = N / d, and d × q = N. At least one member of the pair is at most √N; otherwise both would be greater than √N and their product would exceed N. Therefore the first pass finds every divisor on the smaller side of the factor pairs. Because d increases, those divisors are printed in increasing order.

The second pass visits the same small-side divisors in decreasing order. Their paired values N / d consequently increase. It prints exactly the larger member of each factor pair, so the second group is also in increasing order and every value is greater than or equal to the square-root boundary. When N is a perfect square, the root is paired with itself; the condition d != N / d excludes that duplicate. Thus every positive divisor is printed exactly once, in strictly increasing order.

## 5. The ordering challenge

Finding divisors up to the square root gives the smaller divisors in ascending order. Their paired values are naturally discovered in the opposite order if we use the same candidate direction. The solution therefore uses two passes:
- First pass: candidates increase, so small divisors print in ascending order.
- Second pass: candidates decrease, so paired large divisors print in ascending order.

This is a useful algorithm-design technique: sometimes a second pass is cheaper and simpler than storing and sorting intermediate results.

## 6. Why no array or collection is required

The output can be produced directly. We know the small divisors in ascending order, and we can reproduce their paired values in ascending order by traversing the candidate range backward. The algorithm needs only the current candidate, the input, and a spacing flag.

## 7. Java integer-safety detail

The mathematical boundary is D² ≤ N. The code uses:

```java
divisor <= number / divisor
```

Because `number` and `divisor` are positive, integer division makes this equivalent to the square-root boundary without multiplying two potentially large integers.

## 8. Edge cases to reason about

- N = 1: the only divisor is 1.
- N is prime: only 1 and N are printed.
- N is a perfect square: its square root is a single divisor and must not be duplicated.
- N has many divisors: each factor pair must be represented exactly once.
- N is near the maximum integer: avoid overflow in the loop condition.

## 9. Common mistakes

- N is guaranteed to be positive, so the divisor list is finite and well-defined.
- Include 1 and N. Both are always positive divisors.
- A perfect square has one unpaired midpoint in the factor-pair list. Print its square root once, not twice.
- The second pass must traverse candidate small divisors in descending order; this makes their paired values appear in ascending order.
- Do not print N / d for every divisor in the first pass without controlling order; that can produce unsorted output.
- Avoid `d * d <= N` when the multiplication could overflow. `d <= N / d` is safe for positive integers.
- Use a print flag rather than appending a space after every value, so output has no trailing space.

## 10. Complexity

Time: O(√N), because each of the two passes visits at most floor(√N) candidates. Space: O(1), because the solution prints values as it discovers them and uses only a fixed number of variables. It does not store the divisors.

## 11. Transferable lessons

1. Look for paired structure before writing a full-range loop.
2. Prove the search boundary instead of guessing it.
3. Separate discovery order from required output order.
4. A second traversal can avoid extra memory and sorting.
5. Handle the midpoint of a symmetric structure exactly once.
