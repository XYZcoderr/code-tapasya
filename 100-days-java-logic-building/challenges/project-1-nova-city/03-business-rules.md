# 03. Business Rules and Precedence

**Source of truth:** implement each rule in the exact order below. In an `if / else if` chain, the first true branch wins. Therefore, branch order is part of the business specification.

## A. Emergency Response Management

Inputs: `severity` (1–5), `depotAvailable` (0/1), `floodRisk` (0/1), `priorityPass` (0/1).

| Priority | Condition | Result |
|---:|---|---|
| 1 | Severity outside 1–5 or any flag outside 0–1 | `INVALID_REQUEST` |
| 2 | Depot unavailable | `DEPOT_UNAVAILABLE` |
| 3 | Severity equals 5 | `CRITICAL_RESPONSE` |
| 4 | Flood risk present | `FLOOD_RESPONSE` |
| 5 | Severity >= 3 AND priority pass present | `PRIORITY_RESPONSE` |
| 6 | Otherwise | `STANDARD_RESPONSE` |

Critical severity wins over flood risk. Flood risk wins over priority authorisation. Depot unavailability wins over all valid response categories.

## B. Smart Traffic Management

Inputs: `vehicleCount` (0–500), `emergencyVehicle` (0/1), `cycleNumber` (1–1000).

| Priority | Condition | Result |
|---:|---|---|
| 1 | Any input invalid | `INVALID_INPUT` |
| 2 | Emergency vehicle waiting | `EMERGENCY_PRIORITY` |
| 3 | `cycleNumber % 5 == 0` | `MAINTENANCE_MODE` |
| 4 | Vehicle count 0–50 | `LOW_CONGESTION` |
| 5 | Vehicle count 51–150 | `MODERATE_CONGESTION` |
| 6 | Vehicle count 151–500 | `HIGH_CONGESTION` |

Emergency priority overrides maintenance. Maintenance overrides ordinary congestion classification. `%` gives the remainder; a zero remainder means divisibility by five.

## C. Electricity Billing

Inputs: `units` (0–10,000), `overdue` (0/1).

Progressive slabs:
- First 100 units: ₹3/unit.
- Next 200 units (101–300): ₹5/unit.
- Units above 300: ₹7/unit.

Piecewise formula, where `U` is units consumed:

- If `0 <= U <= 100`: `energyCharge = U * 3`
- If `101 <= U <= 300`: `energyCharge = 100 * 3 + (U - 100) * 5`
- If `301 <= U <= 10000`: `energyCharge = 100 * 3 + 200 * 5 + (U - 300) * 7`

Then:
- Fixed service charge = ₹50.
- Overdue penalty = ₹100 if overdue is 1; otherwise ₹0.
- `totalBill = energyCharge + 50 + overduePenalty`.

**Do not apply the highest reached rate to all units.** Each rate applies only to its own slab.

## D. Facility Access Control

Inputs: `age` (0–120), `visitorType` (1–3), `validId` (0/1), `restrictedFacility` (0/1).

Visitor types: 1 Resident, 2 Staff, 3 Guest.

| Priority | Condition | Result |
|---:|---|---|
| 1 | Any input invalid | `INVALID_INPUT` |
| 2 | Identity document invalid | `DENIED_INVALID_ID` |
| 3 | Facility restricted AND visitor is not staff | `DENIED_RESTRICTED` |
| 4 | Visitor is a guest AND age < 18 | `ESCORT_REQUIRED` |
| 5 | Otherwise | `ACCESS_GRANTED` |

Staff may enter restricted facilities when the identity document is valid. A guest under 18 requires an escort only after identity and facility checks. Age 18 is not under 18.

## General design questions
1. Which inputs can make a request invalid?
2. Which rule overrides all ordinary decisions?
3. Can multiple conditions be true simultaneously?
4. Which rule wins when they overlap?
5. Does the final fallback cover all remaining valid cases?
