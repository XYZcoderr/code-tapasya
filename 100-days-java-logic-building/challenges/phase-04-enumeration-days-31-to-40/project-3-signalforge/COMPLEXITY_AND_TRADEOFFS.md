# Complexity and Trade-offs

## CODES

With at most four decimal digits, a direct scan checks at most 9,000 four-digit values. The time is bounded by the number of candidates, `O(10^L)` for length L, and auxiliary space is `O(1)`.

## PERMUTE

There are `N!` permutations of N distinct items. Constructing and printing each sequence costs `O(N)`, so total time is `O(N × N!)`. The recursion depth and working array use `O(N)` auxiliary space, excluding output.

Factorial growth becomes large quickly. The limit `N <= 8` is intentional for a console exercise that prints every result.
