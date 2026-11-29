# 09. Challenge Extensions

Optional challenges. Stay within Phase 1: no loops, arrays, methods, classes, collections, or advanced constructs.

For each extension: write the business rule, identify inputs, define validity, choose precedence, update the decision tree, add tests, implement, and explain.

## A. Emergency evacuation
Add `EVACUATION_RESPONSE` when severity >= 4 AND flood risk is present. Decide its precedence relative to critical response and flood response. Test severity 3, 4, and 5; depot unavailable; and simultaneous conditions.

## B. Traffic environmental review
Add `ENVIRONMENTAL_REVIEW` when there is no emergency vehicle, the cycle is not a maintenance cycle, vehicle count is above 200, and vehicle count is divisible by 10. Decide its precedence and test 200 and 210.

## C. Electricity environmental surcharge
Add ₹75 when consumption exceeds 500 units. Test exactly 500 and 501. State clearly how the surcharge combines with service charge and overdue penalty.

## D. VIP visitor category
Add visitor type 4. Define identity requirements, restricted-facility access, and escort rules. Do not assume VIP automatically bypasses all restrictions.

## E. Design a city rule
Choose a service and add one rule. Submit its business reason, inputs, validity, condition, output, precedence, and at least three tests including a boundary or conflict test.

The purpose is deeper decision modelling, not introducing later-phase syntax.
