# Test Suite — Skyport Baggage Routing

| Input | Expected output | Purpose |
|---|---|---|
| `0 0 DOMESTIC 0` | `MANUAL_INSPECTION` | Failed scan |
| `0 1 INTERNATIONAL 1` | `MANUAL_INSPECTION` | Scan failure overrides all |
| `1 1 DOMESTIC 1` | `SPECIAL_BELT` | Oversized wins over fragile |
| `1 1 INTERNATIONAL 0` | `SPECIAL_BELT` | Oversized wins over destination |
| `1 0 INTERNATIONAL 0` | `CUSTOMS_BELT` | International path |
| `1 0 INTERNATIONAL 1` | `CUSTOMS_BELT` | Fragile does not override customs |
| `1 0 DOMESTIC 1` | `CARE_HANDLING_BELT` | Fragile domestic path |
| `1 0 DOMESTIC 0` | `STANDARD_BELT` | Standard domestic path |
| `0 1 DOMESTIC 0` | `MANUAL_INSPECTION` | Scan failure priority |
| `1 1 DOMESTIC 0` | `SPECIAL_BELT` | Oversized independent of fragile flag |
| `1 0 INTERNATIONAL 1` | `CUSTOMS_BELT` | International path ignores fragile |
| `1 0 DOMESTIC 1` | `CARE_HANDLING_BELT` | Domestic fragile path |

The five leaves are manual inspection, special belt, customs belt, care-handling belt, and standard belt. Priority-conflict tests are essential: scan failure versus oversized, oversized versus international, and international versus fragile.

Valid-input constraints are guaranteed by the statement. Compile using `javac Main.java` and run using `java Main`.
