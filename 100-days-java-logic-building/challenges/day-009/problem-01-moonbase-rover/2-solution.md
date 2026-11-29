# Solution — Moonbase Rover

The outer `if-else if-else` chain represents the ordered major decisions: critical battery, storm, rocky terrain, and clear terrain. The rocky and clear cases contain nested decisions because their extra checks matter only after that parent branch is selected.

## Correctness

For every valid input:
- If `B < 20`, the first branch prints `RETURN_TO_BASE`, as required.
- Otherwise, `T == STORM` prints `SHELTER`.
- Otherwise, `T == ROCKY` selects slow movement for sensor `1` and shelter for sensor `0`.
- Otherwise, the guaranteed terrain is `CLEAR`; the inner comparison selects explore for `B >= 60`, cautious movement otherwise.

The branches cover every allowed terrain and every valid battery/sensor value. Each executed chain selects exactly one output.

## Complexity

Time: `O(1)` because only a fixed number of comparisons are made. Auxiliary space: `O(1)` because only a fixed number of variables are stored.
