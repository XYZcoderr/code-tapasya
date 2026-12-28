# Algorithm Walkthrough

## Candidate representation

A subset is a choice for each item: include it or skip it. For N items there are `2^N` possible subsets.

The recursive state contains:
- `index`: the next item decision to make;
- `currentSum`: total weight selected so far;
- `selectedIndices`: the chosen item positions.

## Dry run

Weights: `[2, 3, 4, 6, 7]`, target: `10`.

One successful path:
- Include index 0 (weight 2): sum = 2.
- Include index 1 (weight 3): sum = 5.
- Include index 2 (weight 4): sum = 9.
- Skip index 3 (weight 6).
- Skip index 4 (weight 7): no match.
Another path:
- Skip index 0.
- Include index 1 (weight 3).
- Skip index 2.
- Skip index 3.
- Include index 4 (weight 7): sum = 10, emit `[1, 4]`.
A further path:
- Skip index 0.
- Skip index 1.
- Include index 2 (weight 4).
- Include index 3 (weight 6): sum = 10, emit `[2, 3]`.

## Safe pruning

### Overshoot rule

All weights are positive. If `currentSum > target`, every future choice can only keep the sum unchanged or increase it. Therefore this branch cannot return to the target and can be stopped.

### Remaining-capacity rule

If `currentSum + sumOfAllRemainingWeights < target`, even selecting every remaining item cannot reach the target. Therefore the branch can be stopped.

Both rules depend on positive weights. A pruning rule is not merely a performance trick; it is a logical conclusion from the problem constraints.

## Correctness

Every subset corresponds to exactly one sequence of include/skip decisions. The recursion explores both choices unless a mathematically proven impossibility condition applies. Therefore every feasible subset remains reachable. A result is emitted only when the current sum equals the target. The increasing index progression ensures each item is considered once and each subset is represented once.
