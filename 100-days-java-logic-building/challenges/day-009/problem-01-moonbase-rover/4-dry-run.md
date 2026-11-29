# Dry Run — Moonbase Rover

## Case 1: Critical battery overrides storm

Input: `18 STORM 0`

| Step | Check | Result | Execution |
|---|---|---|---|
| 1 | `battery < 20` | True | Print return action and stop |

Output: `RETURN_TO_BASE`

## Case 2: Rocky terrain, working sensor

Input: `75 ROCKY 1`

| Step | Check | Result |
|---|---|---|
| 1 | `battery < 20` | False |
| 2 | `terrain == STORM` | False |
| 3 | `terrain == ROCKY` | True; enter rocky branch |
| 4 | `sensor == 1` | True |

Output: `PROCEED_SLOWLY`

## Case 3: Rocky terrain, failed sensor

Input: `55 ROCKY 0`

The first two checks are false. Rocky is true, so the nested sensor check is reached. Sensor is not `1`, so the inner `else` prints `SHELTER`.

## Case 4: Clear terrain at boundary

Input: `60 CLEAR 1`

Battery-critical, storm, and rocky checks are false. The clear branch is reached. `60 >= 60` is true.

Output: `EXPLORE`

## Case 5: Clear terrain below boundary

Input: `59 CLEAR 0`

The clear branch is reached. `59 >= 60` is false.

Output: `PROCEED_CAUTIOUSLY`

Observe that sensor status is irrelevant on the clear branch and that the first matching outer branch prevents later checks.
