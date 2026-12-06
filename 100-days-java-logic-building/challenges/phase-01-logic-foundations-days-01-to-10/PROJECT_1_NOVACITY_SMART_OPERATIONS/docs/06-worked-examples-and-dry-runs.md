# 06. Worked Examples and Dry Runs

A dry run manually executes the rules for a chosen input. It reveals incorrect boundaries and precedence before code is written.

## 1. Emergency: critical severity overlaps flood risk
Input: severity 5, depot 1, flood 1, priority 1.

| Step | Check | Result |
|---:|---|---|
| 1 | Severity and flags valid? | True |
| 2 | Depot unavailable? | False |
| 3 | Severity equals 5? | True — select critical |
| 4 | Flood and priority rules | Not evaluated |

Output: `CRITICAL_RESPONSE`. Several conditions are true, but the first matching rule wins.

## 2. Emergency: priority response
Input: severity 3, depot 1, flood 0, priority 1.
Validation passes; depot is available; severity is not 5; flood is absent; severity >= 3 AND priority pass is true.
Output: `PRIORITY_RESPONSE`.

## 3. Traffic: maintenance cycle
Input: vehicles 120, emergency 0, cycle 10.
Validation passes; no emergency vehicle; `10 % 5 == 0`.
Output: `MAINTENANCE_MODE`.

If emergency changes to 1, output becomes `EMERGENCY_PRIORITY`, because emergency has higher precedence.

## 4. Traffic: exact congestion boundary
Input: vehicles 150, emergency 0, cycle 3.
No emergency; cycle not divisible by 5; count is above 50 and <= 150.
Output: `MODERATE_CONGESTION`.
Changing 150 to 151 produces `HIGH_CONGESTION`.

## 5. Electricity: 301 units, overdue
- First 100: `100 * 3 = 300`
- Next 200: `200 * 5 = 1000`
- Remaining 1: `1 * 7 = 7`
- Energy charge: `300 + 1000 + 7 = 1307`
- Service charge: 50
- Overdue penalty: 100
- Total: `1307 + 50 + 100 = 1457`

Output:
```text
Energy Charge: Rs. 1307
Service Charge: Rs. 50
Overdue Penalty: Rs. 100
Total Bill: Rs. 1457
```

## 6. Electricity: zero units
Energy charge = 0; service charge = 50; penalty = 0; total = 50. Zero units is valid.

## 7. Facility: invalid identity before escort
Input: age 16, guest, valid ID 0, unrestricted.
Validation passes; identity check fails; escort rule is not evaluated.
Output: `DENIED_INVALID_ID`.

## 8. Facility: age 18
Input: age 18, guest, valid ID 1, unrestricted.
Identity valid; facility unrestricted; `18 < 18` is false.
Output: `ACCESS_GRANTED`.

## Dry-run checklist
1. Are all inputs valid?
2. What is the highest-precedence rule?
3. Is it true?
4. If false, what is next?
5. Did an earlier branch prevent later evaluation?
6. Is the fallback reached only after all earlier checks fail?
7. Does the exact output match the contract?
