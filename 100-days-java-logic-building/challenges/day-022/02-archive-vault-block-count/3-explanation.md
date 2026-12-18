# Complete Explanation — The Archive Vault's Block-Size Audit

## 1. Understand what is being counted

The task asks for the number of distinct positive integers that divide N exactly. It does not ask for the divisors themselves. That distinction matters: if only a count is needed, storing every divisor is unnecessary.

## 2. Factor pairs reduce the work

For every divisor D, there is a paired divisor N / D. The two values multiply to N. At least one member of the pair is at most √N, so it is enough to search candidate divisors through that boundary.

## 3. Why each successful candidate contributes two

Suppose N = 60. Candidate 2 gives the pair (2, 30). Candidate 3 gives (3, 20). Each pair contains two distinct divisors, so each successful candidate contributes 2 to the total.

There is one exception: if N is a perfect square, its square-root divisor pairs with itself. For 49, candidate 7 gives (7, 7). That is one distinct divisor, not two.

## 4. The counting rule

For a successful candidate D:
- If D == N / D, add 1.
- Otherwise, add 2.

This counts both members of every factor pair exactly once without materializing a list.

## 5. Correctness proof

Every positive divisor belongs to exactly one factor pair (d, N / d). The smaller member d is at most √N, so the loop examines every possible smaller member. If d divides N and d is not equal to N / d, the pair contains two distinct positive divisors, so adding 2 is correct. If d equals N / d, the pair is (d, d), which occurs only when N is a perfect square; it contributes one distinct divisor, so adding 1 is correct. Every divisor appears in one such pair, and no pair is counted more than once because only its smaller member is visited. Therefore the final count equals the number of distinct positive divisors of N.

## 6. Why the square-root condition is written safely in Java

The mathematical condition is D² ≤ N. The implementation uses `divisor <= number / divisor` to avoid multiplication overflow. The input constraint guarantees a positive number, so integer division is safe here.

## 7. Dry run

## Trace: N = 36

| Candidate | Divides 36? | Paired divisor | Contribution | Running count |
|---:|---|---:|---:|---:|
| 1 | Yes | 36 | +2 | 2 |
| 2 | Yes | 18 | +2 | 4 |
| 3 | Yes | 12 | +2 | 6 |
| 4 | Yes | 9 | +2 | 8 |
| 5 | No | — | +0 | 8 |
| 6 | Yes | 6 | +1 | 9 |

The candidate 6 pairs with itself. It contributes one distinct divisor, not two. The next candidate would be 7, which is beyond the square-root boundary, so the loop ends. The final answer is 9.

## Trace: N = 49

Successful candidates are 1 and 7:
- Candidate 1 pairs with 49, so add 2.
- Candidate 7 pairs with itself, so add 1.

The count is 3, corresponding to 1, 7, and 49.



## 8. Common mistakes

- Do not add 2 for every divisor found. A perfect-square root pairs with itself and must contribute only 1.
- Do not count only candidates up to √N; each non-square factor pair represents two divisors.
- N = 1 must produce 1, not 0.
- The input is positive by constraint. Zero would have infinitely many positive divisors, so it cannot be processed by this finite counting algorithm.
- Use `candidate <= number / candidate` to avoid multiplication overflow.
- The count fits in a Java `int` for the stated 32-bit positive input range, but a `long` count is also a safe and clear choice.

## 9. Complexity

Time: O(√N), because candidates are checked only through the square-root boundary. Space: O(1), because only the candidate and count variables are required.

## 10. Transferable lessons

1. Identify whether the requested result is the objects themselves or an aggregate such as a count.
2. Use symmetry to count paired objects together.
3. Correctly handle the fixed point where a pair meets itself.
4. Avoid allocating a collection when a running aggregate is sufficient.
5. Prove that every object is accounted for exactly once.
