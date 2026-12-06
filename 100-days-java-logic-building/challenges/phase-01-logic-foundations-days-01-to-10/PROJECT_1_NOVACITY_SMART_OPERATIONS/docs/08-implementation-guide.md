# 08. Implementation Guide

## 1. Start with the menu
Read one integer choice. Use an `if / else if / else` chain for choices 1–4 and the invalid fallback. Do not use a loop.

## 2. Repeatable module structure
1. Read all inputs for the selected module.
2. Validate every field.
3. If invalid, print the invalid result.
4. Otherwise evaluate business rules in precedence order.
5. Print the required result.

## 3. Useful validation patterns
Inclusive range:
```java
value >= minimum && value <= maximum
```
Flag is valid:
```java
flag == 0 || flag == 1
```
Flag is invalid:
```java
flag != 0 && flag != 1
```
Use OR when any one invalid field is enough to reject the request. Use AND when all parts of a requirement must be true.

## 4. Ordered classification
For traffic, after validating vehicle count:
- `vehicleCount <= 50` → low
- else `vehicleCount <= 150` → moderate
- else → high

The second branch does not need to repeat `vehicleCount >= 51`: the first branch has already been false.

## 5. Piecewise billing
Use three branches for the three tariff regions. Calculate only the contribution from each slab. Then add the fixed charge and optional penalty.

## 6. Divisibility
`cycleNumber % 5 == 0` means division by 5 leaves remainder zero. `%` is the remainder operator, not a percentage operator.

## 7. Why validate first?
Severity 9 is not a valid emergency severity. It must not be classified as critical simply because it exceeds 4. The allowed domain is 1–5, so validation precedes classification.

## 8. Review questions
- Did I validate every input and flag?
- Did I preserve precedence?
- Did I use AND and OR correctly?
- Did I test exact boundaries?
- Is billing progressive?
- Does every valid path produce one result?
- Did I introduce any concept outside Phase 1?
