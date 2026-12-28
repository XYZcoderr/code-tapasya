# Related Questions and Guided Extensions

## 1. Each value may be used only once

**Question:** Change the supply dock so each energy cartridge type has only one physical cartridge.

**Learning objective:** Change the recursive transition from `i` to `i + 1`.

## 2. Print combinations in descending order

**Question:** Generate combinations in non-increasing order.

**Learning objective:** Understand how candidate ordering defines canonical output.

## 3. Find the combination with the fewest cartridges

**Question:** Among all combinations that reach the target, find one using the minimum number of cartridges.

**Learning objective:** Move from enumerating all valid answers to optimizing an objective.

## 4. Count combinations only

**Question:** Print the number of combinations without printing the combinations themselves.

**Learning objective:** Replace output construction with answer aggregation.

## 5. Add a maximum cartridge count

**Question:** Allow unlimited reuse in principle, but use at most `M` cartridges.

**Learning objective:** Add a second constraint to the search state.

## 6. Introduce a lower bound

**Question:** Require every valid combination to contain at least one cartridge of value `V`.

**Learning objective:** Track additional state and prune branches that cannot satisfy the requirement.

## 7. Allow zero and negative values

**Question:** Explain why the current overshoot pruning rule is no longer safe.

**Learning objective:** Identify assumptions behind pruning and design a termination rule for a different search space.

## Reflection prompts

1. Why is the recursive index `i` instead of `i + 1`?
2. Why does non-decreasing order eliminate duplicate combinations?
3. Why does sorting make `break` safe?
4. What property makes overshoot pruning correct?
5. What would happen if the candidates included negative values?
