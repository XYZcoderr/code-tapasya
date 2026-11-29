# Related Practice Questions — Combined Reasoning

These are additional practice prompts, not part of the official two-problem Day 10 package.

## 1. E-commerce Checkout

A store follows this policy:

1. If item count is not positive or the unit price is negative, output `INVALID_ORDER`.
2. Otherwise, calculate subtotal.
3. If the customer is a member and subtotal is at least the membership threshold, subtract a membership discount.
4. If the order is international, add the international handling fee.
5. If the final amount is above the cash-on-delivery limit, output `PREPAID_REQUIRED`; otherwise print the amount.

Focus: validation, combined conditions, staged arithmetic, and decision after calculation.

## 2. Electricity Bill

1. If units are negative, output `INVALID_UNITS`.
2. First 100 units cost 2 per unit.
3. Next 100 units cost 3 per unit.
4. Units above 200 cost 5 per unit.
5. If the customer has a valid subsidy card, reduce the calculated bill by 10%.
6. If the connection is in peak category, add a fixed service surcharge.

Focus: piecewise calculation followed by sequential adjustments.

## 3. Exam Result and Scholarship

1. If marks are outside `0..100`, output `INVALID_MARKS`.
2. If attendance is below `75`, output `NOT_ELIGIBLE`.
3. If marks are at least `90` and recommendation is approved, output `FULL_SCHOLARSHIP`.
4. Otherwise, if marks are at least `80`, output `PARTIAL_SCHOLARSHIP`.
5. Otherwise, output `NO_SCHOLARSHIP`.

Focus: validation, inclusive thresholds, priority, and Boolean AND.

## 4. Challenge: Audit a Formula

Create two different Java implementations for a staged discount policy:
- One that correctly uses the current amount at each step.
- One that incorrectly applies every discount to the original amount.

Choose inputs that make the outputs different. Explain why the second implementation violates the policy.

## Self-review checklist

- Did I validate before calculating?
- Did I preserve original values needed later?
- Did I apply each percentage to the correct amount?
- Did I preserve the exact order of adjustments?
- Did I account for integer truncation?
- Did I test values around every category boundary?
