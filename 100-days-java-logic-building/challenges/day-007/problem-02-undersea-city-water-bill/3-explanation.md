# Comprehensive Explanation — The Undersea City's Water Conservation Bill

## 1. Where This Topic Fits

Piecewise logic is part of **conditional reasoning and rule-based computation**. A piecewise rule defines different behavior for different regions of an input domain.

In ordinary language, it often sounds like:
- If the value is in the first range, do this.
- Otherwise, if it is in the next range, do that.
- For every remaining value, use the final rule.

Piecewise logic appears in pricing, taxation, grading, shipping, insurance, utility bills, subscription plans, and game scoring.

## 2. Prerequisites

Before this problem, learners should understand:
1. Variables and integer input using Java `Scanner`.
2. Relational operators such as `<`, `<=`, `>`, and `>=`.
3. `if`, `else if`, and `else`.
4. Arithmetic operations and operator precedence.
5. Boundary conditions and inclusive or exclusive endpoints.
6. The difference between a flat category charge and a progressive charge.

## 3. What Is a Piecewise Rule?

A piecewise rule is a function whose formula or output changes depending on which condition is satisfied.

For example, a simple category rule might be:

```text
if x <= 10:
    result = 12
else if x <= 50:
    result = 30
else:
    result = 65
```

Each branch describes one piece of the input domain.

A useful way to reason is to draw a number line, mark every threshold, and identify which rule applies to each region.

## 4. Convert the Rule into Non-Overlapping Cases

The key is to distinguish a progressive tariff from a flat category charge.

The bill is accumulated band by band:
- If usage is at most 100, every unit is charged at 2 credits.
- If usage is between 101 and 200, charge the first 100 units at 2 credits, then charge only the remaining units at 3 credits.
- If usage exceeds 200, charge the first 100 units at 2 credits, the next 100 units at 3 credits, and only the units above 200 at 5 credits.

The fixed cost of the completed lower bands must be carried forward:
- First band total: 100 × 2 = 200.
- First and second bands total: 200 + (100 × 3) = 500.

Use `long` for the bill calculation so the solution remains safe at the maximum input, even if the constraints are increased later.

A good piecewise implementation should have three properties:
- **Coverage:** every valid input belongs to some case.
- **No ambiguity:** the ordered conditions select one result.
- **Correct boundaries:** equality at each threshold goes into the intended case.

The order of conditions is important because an `else if` is evaluated only when all earlier conditions were false.

## 5. Understand the Difference Between Flat and Progressive Pricing

These are two different business models.

### Flat category pricing

The entire input selects one category, and the customer pays that category's fixed charge. A larger value may move the customer into a higher category, but the lower category does not contribute a separate partial charge.

### Progressive pricing

The input is split across bands. Every band contributes its own charge. Crossing a threshold does not cause all earlier units to be charged at the new rate.

For example, in a progressive model with the first 100 units at 2 credits and the next units at 3 credits, usage of 150 means:
- 100 × 2
- 50 × 3

It does not mean 150 × 3.

This distinction is a central learning objective of Day 7.

## 6. Why Ordered Conditions Work

Suppose the cases are described by increasing upper limits:
- `x <= T1`
- otherwise, `x <= T2`
- otherwise, final case

When the second condition is reached, the first one is already known to be false. Therefore, the second branch implicitly represents values greater than `T1` and at most `T2`.

This lets the code remain concise without repeating lower-bound checks in every branch.

## 7. Common Mistakes

### Mistake 1: Incorrect threshold operator

Using `<` instead of `<=` changes which category receives the exact threshold value.

### Mistake 2: Overlapping independent conditions

Using separate `if` statements can execute more than one pricing rule. An ordered `if-else-if-else` chain is appropriate when exactly one category must apply.

### Mistake 3: Missing a range

If the conditions do not cover every permitted input, some inputs may not receive a valid result.

### Mistake 4: Charging every unit at the highest reached rate

This is a common progressive-pricing error. Only the units inside the relevant band receive that band's rate.

### Mistake 5: Forgetting the accumulated lower-band charge

In a progressive model, a later band starts after the earlier bands have already contributed their full charges.

### Mistake 6: Using an unsafe numeric type

A total bill can become much larger than the input value. Choose a type based on the maximum possible result, not merely the size of the input.

## 8. How to Design Tests for Piecewise Logic

For every threshold `T`, test:
- `T - 1`: just below the threshold.
- `T`: exactly at the threshold.
- `T + 1`: just above the threshold.

Also test:
- The minimum allowed input.
- A value well inside each band.
- The maximum allowed input.

These tests reveal off-by-one errors and incorrect formulas.

## 9. Real Systems Where Piecewise Logic Appears

- **Tax calculation:** different portions of income may be charged at different rates.
- **Electricity and water bills:** usage bands can have progressive rates.
- **Shipping:** a parcel may receive a flat category fee based on weight.
- **Insurance:** premiums may change when a risk score crosses a threshold.
- **Grading:** marks may map to different grade labels.
- **Cloud pricing:** usage tiers can change the charge per unit.
- **Game scoring:** different score ranges may produce different rewards.

## 10. Transferable Lessons

When you see a rule with thresholds:
1. Identify every threshold.
2. Sort thresholds from smallest to largest.
3. Define the exact interval for each case.
4. Decide whether the result is a flat category output or a cumulative calculation.
5. Write the branches in a clear order.
6. Test one value below, at, and above every threshold.
7. Verify the maximum possible output.

## 11. What to Learn Next

After piecewise logic, practise:
- More complex multi-slab pricing.
- Nested conditional rules.
- Combining Boolean eligibility with threshold-based decisions.
- Mathematical functions defined over intervals.
- Loop-based processing of many independent records.
- Refactoring repeated threshold rules into methods after the logic is understood.
