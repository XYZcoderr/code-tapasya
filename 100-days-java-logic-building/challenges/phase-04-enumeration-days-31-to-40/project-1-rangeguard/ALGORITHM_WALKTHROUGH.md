# Algorithm Walkthrough

## First-principles model

The search space is the finite set `{L, L+1, ..., R}`. Each integer is one candidate. The eligibility policy is a Boolean function:

`eligible(x) = (x % K == 0) AND (x % 2 != 0) AND (x % 3 != 0)`.

The algorithm scans the search space in ascending order and emits a candidate exactly when the function returns true.

## Dry run

Input: `1 30 5`

| Candidate | Divisible by 5? | Odd? | Not divisible by 3? | Decision |
|---:|---|---|---|---|
| 5 | Yes | Yes | Yes | Accept |
| 10 | Yes | No | Yes | Reject |
| 15 | Yes | Yes | No | Reject |
| 20 | Yes | No | Yes | Reject |
| 25 | Yes | Yes | Yes | Accept |
| 30 | Yes | No | No | Reject |

The other integers are rejected by the first predicate because they are not divisible by five.

## Correctness argument

- **Coverage:** the loop starts at L, increments by one, and stops only after R. Therefore every integer in the inclusive interval is visited.
- **Soundness:** a value is printed only after all three eligibility predicates evaluate to true.
- **Uniqueness:** each integer is visited once, so it cannot be printed twice.
- **Ordering:** candidates are visited in ascending order, so output is ascending.

## Safe mathematical reduction

A learner can observe that a candidate must be a multiple of K. A later optimization could iterate over multiples of K rather than every integer. That is safe only if the first multiple at or above L is calculated correctly, including negative bounds. The baseline implementation intentionally uses the simplest complete scan first.
