# Test Suite — The Orion Relief Network's Emergency Dispatch

The test suite covers all six outcomes, the inclusive valid range, the priority threshold, and overlapping conditions.

| Test | Input | Expected output | Purpose |
|---:|---|---|---|
| 1 | `0 1 0 1` | `INVALID_REQUEST` | Lower invalid boundary |
| 2 | `-10 1 0 0` | `INVALID_REQUEST` | Minimum allowed input value is still invalid |
| 3 | `1 1 0 0` | `STANDARD_RESPONSE` | Lowest valid emergency level |
| 4 | `3 0 1 1` | `DEPOT_UNAVAILABLE` | Depot rule precedes flood and priority |
| 5 | `5 1 1 1` | `CRITICAL_RESPONSE` | Critical rule precedes flood and priority |
| 6 | `4 1 1 0` | `FLOOD_RESPONSE` | Flood response |
| 7 | `3 1 0 1` | `PRIORITY_RESPONSE` | Both priority requirements true |
| 8 | `2 1 0 1` | `STANDARD_RESPONSE` | Pass true, level too low |
| 9 | `4 1 0 0` | `STANDARD_RESPONSE` | Level high enough, pass false |
| 10 | `5 0 1 1` | `DEPOT_UNAVAILABLE` | Depot rule precedes critical |
| 11 | `6 1 0 1` | `INVALID_REQUEST` | Upper invalid boundary |
| 12 | `5 1 0 1` | `CRITICAL_RESPONSE` | Critical level without flood risk |

## Boundary analysis

The important emergency-level boundaries are:

- `0` and `1`: invalid versus lowest valid value.
- `2` and `3`: below versus at the priority threshold.
- `4` and `5`: ordinary high emergency versus critical emergency.
- `5` and `6`: highest valid versus invalid value.

## Priority-conflict analysis

The most revealing tests are those where multiple rules could apply:

- `3 0 1 1`: depot unavailable, flood risk, and priority pass.
- `5 1 1 1`: critical, flood risk, and priority eligibility.
- `5 0 1 1`: depot unavailable and critical.

These verify that the program follows the policy order rather than simply finding any true condition.

## Execution

Compile:

```bash
javac Main.java
```

Run:

```bash
java Main
```

Enter one test line through standard input. The program must print one output token and no explanatory text.
