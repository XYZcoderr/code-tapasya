# Dry Run — Skyport Baggage Routing

## Case 1: Scan failure

Input: `0 1 INTERNATIONAL 1`

| Step | Check | Result |
|---|---|---|
| 1 | `scanSuccessful == 0` | True; print manual inspection and stop |

Output: `MANUAL_INSPECTION`. Later properties are not examined.

## Case 2: Oversized domestic fragile bag

Input: `1 1 DOMESTIC 1`

Scan failure is false. Oversized is true, so the program prints `SPECIAL_BELT`. Destination and fragile checks are skipped.

## Case 3: International fragile bag

Input: `1 0 INTERNATIONAL 1`

Scan failure is false, oversized is false, and international is true. Output: `CUSTOMS_BELT`. The domestic fragile branch is never entered.

## Case 4: Fragile domestic bag

Input: `1 0 DOMESTIC 1`

The first three outer conditions are false. The final branch is reached. Fragile is true, so output: `CARE_HANDLING_BELT`.

## Case 5: Standard domestic bag

Input: `1 0 DOMESTIC 0`

The first three outer conditions are false. The domestic fragile check is false, so output: `STANDARD_BELT`.

The trace shows why the order and nesting are essential: the program follows one path from root to leaf.
