# Related Practice Questions — Combined Reasoning

These are optional practice prompts. They are not additional official Day 10 problems.

## 1. Scholarship Eligibility

A university uses this policy:

1. If marks are outside `0..100`, output `INVALID_MARKS`.
2. Otherwise, if attendance is below `75`, output `NOT_ELIGIBLE`.
3. Otherwise, if marks are at least `90` and the student has a recommendation, output `FULL_SCHOLARSHIP`.
4. Otherwise, if marks are at least `80`, output `PARTIAL_SCHOLARSHIP`.
5. Otherwise, output `NO_SCHOLARSHIP`.

Practice: range validation, inclusive boundaries, `AND`, and priority.

## 2. Smart Parking Allocation

1. If vehicle type is unsupported, output `REJECT`.
2. Otherwise, if no space is available, output `FULL`.
3. Otherwise, if the vehicle is electric and a charging spot is available, output `CHARGING_SPOT`.
4. Otherwise, if the vehicle is oversized, output `LARGE_SPOT`.
5. Otherwise, output `REGULAR_SPOT`.

Practice: validation, combined conditions, ordered routing.

## 3. Online Transaction Review

1. If amount is not positive, output `INVALID_AMOUNT`.
2. Otherwise, if account is blocked, output `BLOCKED`.
3. Otherwise, if amount exceeds the review limit or the transaction is from a restricted region, output `MANUAL_REVIEW`.
4. Otherwise, if amount is within the instant limit and the device is trusted, output `APPROVE`.
5. Otherwise, output `ADDITIONAL_VERIFICATION`.

Practice: combining `OR` and `AND` while preserving rule order.

## 4. Challenge: Build a Complete Test Matrix

For one of the prompts above:

- List all input variables and allowed values.
- Draw the decision tree.
- Identify every leaf.
- Create at least one test for every leaf.
- Create tests where two or more conditions are true.
- Test exact boundaries.
- Explain why each test reaches its expected leaf.

## Self-review checklist

- Did I separate validation from business decisions?
- Did I preserve the rule order?
- Did I use `&&` and `||` according to the meaning of the statement?
- Did I test boundary values?
- Did I test overlapping conditions?
- Does every valid input reach exactly one output?
