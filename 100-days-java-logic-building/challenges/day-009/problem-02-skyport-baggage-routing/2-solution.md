# Solution — Skyport Baggage Routing

The outer chain encodes the policy's priority: scan status, oversized status, then destination. The final branch is domestic because the input guarantees only two destination values. The fragile check is nested inside that domestic branch.

## Correctness

If scanning failed, the first branch prints manual inspection. Otherwise, an oversized bag reaches the second branch and uses the special belt. Otherwise, an international bag reaches the third branch and goes to customs. Every remaining valid bag is domestic; the nested condition selects careful handling for fragile bags and the standard belt otherwise. The exclusive chains select exactly one output for every valid input.

## Complexity

Time is `O(1)` because a fixed number of conditions is evaluated. Auxiliary space is `O(1)` because the program stores four input values and no input-sized data structure.
