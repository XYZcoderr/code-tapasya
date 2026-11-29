# Test Suite — Moonbase Rover

| Input | Expected output | Coverage purpose |
|---|---|---|
| `0 CLEAR 1` | `RETURN_TO_BASE` | Minimum battery |
| `19 STORM 0` | `RETURN_TO_BASE` | Priority conflict |
| `20 STORM 1` | `SHELTER` | Battery boundary |
| `100 STORM 1` | `SHELTER` | Storm leaf |
| `75 ROCKY 1` | `PROCEED_SLOWLY` | Rocky, sensor works |
| `55 ROCKY 0` | `SHELTER` | Rocky, sensor fails |
| `20 ROCKY 1` | `PROCEED_SLOWLY` | Rocky branch at battery boundary |
| `59 CLEAR 1` | `PROCEED_CAUTIOUSLY` | Below explore threshold |
| `60 CLEAR 1` | `EXPLORE` | Exact explore threshold |
| `100 CLEAR 0` | `EXPLORE` | Sensor irrelevant on clear |
| `20 CLEAR 1` | `PROCEED_CAUTIOUSLY` | Critical threshold |
| `19 CLEAR 0` | `RETURN_TO_BASE` | Critical battery priority |

There are six distinct paths because `SHELTER` is reached by both storm terrain and rocky terrain with a failed sensor. Test both paths even though the output text is the same.

Compile with `javac Main.java`, then run with `java Main`. Enter one test line through standard input.
