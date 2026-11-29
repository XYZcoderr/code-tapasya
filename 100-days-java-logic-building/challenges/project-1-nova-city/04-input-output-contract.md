# 04. Input and Output Contract

## Menu
```text
========================================
       NOVACITY SMART OPERATIONS
========================================
1. Emergency Response
2. Smart Traffic Management
3. Electricity Billing
4. Facility Access Control
Enter your choice:
```
Choices 1–4 run the corresponding module. Any other integer prints `INVALID_MODULE` and terminates.

## Emergency
Read, in order: severity, depot available (0/1), flood risk (0/1), priority pass (0/1).
Print: `Response Decision: <DECISION>`
Possible: `INVALID_REQUEST`, `DEPOT_UNAVAILABLE`, `CRITICAL_RESPONSE`, `FLOOD_RESPONSE`, `PRIORITY_RESPONSE`, `STANDARD_RESPONSE`.

## Traffic
Read, in order: vehicle count, emergency vehicle waiting (0/1), cycle number.
Print: `Traffic Decision: <DECISION>`
Possible: `INVALID_INPUT`, `EMERGENCY_PRIORITY`, `MAINTENANCE_MODE`, `LOW_CONGESTION`, `MODERATE_CONGESTION`, `HIGH_CONGESTION`.

## Billing
Read units, then overdue flag (0/1).
Invalid: print only `INVALID_INPUT`.
Valid: print four lines:
```text
Energy Charge: Rs. <amount>
Service Charge: Rs. 50
Overdue Penalty: Rs. <amount>
Total Bill: Rs. <amount>
```

## Facility access
Read age, visitor type (1 Resident / 2 Staff / 3 Guest), valid ID (0/1), restricted facility (0/1).
Print: `Access Decision: <DECISION>`
Possible: `INVALID_INPUT`, `DENIED_INVALID_ID`, `DENIED_RESTRICTED`, `ESCORT_REQUIRED`, `ACCESS_GRANTED`.

## Assumptions
Inputs are integers; flags are 0 or 1; invalid numeric ranges are handled. Non-numeric input is outside the exercise scope. Values can be entered on separate lines or separated by whitespace.
