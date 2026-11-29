# Dry Run — The Orion Relief Network's Emergency Dispatch

A dry run traces the exact branch selected for an input. It is especially useful when multiple rules are true.

## Case 1 — Invalid level

Input:
```text
0 1 0 1
```

| Step | Condition | Result | Action |
|---|---|---|---|
| 1 | `E < 1 || E > 5` | `0 < 1` is true | Print `INVALID_REQUEST` |

No dispatch rule is evaluated.

## Case 2 — Depot unavailable

Input:
```text
3 0 1 1
```

| Step | Condition | Result |
|---|---|---|
| 1 | Invalid level? | False |
| 2 | `D == 0`? | True |

Output: `DEPOT_UNAVAILABLE`.

Although flood risk and priority eligibility are also true, the depot rule comes first.

## Case 3 — Critical emergency and flood risk

Input:
```text
5 1 1 1
```

| Step | Condition | Result |
|---|---|---|
| 1 | Invalid level? | False |
| 2 | Depot unavailable? | False |
| 3 | `E == 5`? | True |

Output: `CRITICAL_RESPONSE`.

The flood and priority rules are not reached.

## Case 4 — Flood-risk district

Input:
```text
4 1 1 1
```

The level is valid, the depot is available, and the level is not `5`. Flood risk is active, so the output is `FLOOD_RESPONSE`. The approved priority pass does not override the earlier flood rule.

## Case 5 — Priority response

Input:
```text
3 1 0 1
```

The first four rules do not select an output. The combined condition is:

- `3 >= 3` -> true.
- `1 == 1` -> true.
- `true && true` -> true.

Output: `PRIORITY_RESPONSE`.

## Case 6 — Priority pass without sufficient level

Input:
```text
2 1 0 1
```

The first four rules do not select an output. The combined condition evaluates to:

- `2 >= 3` -> false.
- `1 == 1` -> true.
- `false && true` -> false.

Output: `STANDARD_RESPONSE`.

## Case 7 — No priority pass

Input:
```text
4 1 0 0
```

The first four rules do not select an output. The priority condition is false because the pass is not approved. Output: `STANDARD_RESPONSE`.

## Dry-run lesson

A good dry run records not only what is true, but also which earlier branch prevents later rules from being considered.
