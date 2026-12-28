# Related Questions and Guided Extensions

## 1. Find the lightest valid field kit

**Question:** Instead of requiring an exact target, find the minimum total weight that is at least `T`.

**Learning objective:** Change exact feasibility into optimization.

## 2. Find the heaviest kit under a payload limit

**Question:** Select one item per category while keeping the total at most `T`, and maximize the total.

**Learning objective:** Introduce an objective function and branch-and-bound pruning.

## 3. Add a cost constraint

**Question:** Each model has both weight and price. Find all kits satisfying a target weight and a maximum budget.

**Learning objective:** Track multiple dimensions of state and derive safe bounds for each.

## 4. Add category dependencies

**Question:** Some thermal shields may only be used with specific power modules.

**Learning objective:** Add compatibility constraints and prune incompatible partial selections.

## 5. Compare weak and strong bounds

**Question:** Compare the simple minimum/maximum suffix bounds with tighter bounds that account for additional restrictions.

**Learning objective:** Understand the trade-off between the cost of calculating a bound and the number of states it eliminates.

## 6. Count instead of print

**Question:** Return only the number of valid field kits.

**Learning objective:** Aggregate valid complete states rather than storing output.

## 7. Use a dynamic programming approach

**Question:** Count the number of ways to select one value from each category to reach a target sum.

**Learning objective:** Identify overlapping subproblems and compare dynamic programming with recursive enumeration.

## Reflection prompts

1. Why do the bounds use the minimum and maximum of every remaining category?
2. Why is the interval necessary but not sufficient for a solution?
3. Why must bounds exclude already processed categories?
4. How would a second constraint, such as price, change the state?
5. When is a stronger bound worth its additional computation?
