# Deep Explanation — The Aurora City's Smart Transit Fare Calculator

## 1. Why this is a strong combined-reasoning problem

This problem combines conditional logic with arithmetic. The learner must validate inputs, classify a zone count, choose one age category, apply multiple changes in a prescribed order, and preserve the original base fare for a later calculation.

It tests a critical programming habit: **the order of operations in a business rule is part of the specification**.

## 2. Separate the problem into stages

Do not try to write one giant condition or one giant formula. Model the fare engine as a sequence:

```text
Read inputs
    |
Validate every input
    |
    +-- Invalid -> print INVALID_JOURNEY
    |
    +-- Valid
          |
       Select base fare from zone count
          |
       Apply exactly one age category
          |
       Apply travel-card discount if eligible
          |
       Add peak surcharge if applicable
          |
       Print final fare
```

This is a pipeline of decisions and calculations. Each stage has a clearly defined input and output.

## 3. Input validation uses OR

A journey is invalid when **any one** of the following is true:

- Age is below `0`.
- Age is above `120`.
- Zones are below `1`.
- Zones are above `4`.
- Card flag is neither `0` nor `1`.
- Peak flag is neither `0` nor `1`.

The word “any” means logical OR.

For a flag, “neither zero nor one” is expressed as:

\[
(C \ne 0) \land (C \ne 1)
\]

Why AND here? The value must be different from both allowed values to be invalid. The complete invalid condition combines the separate invalid cases with OR.

## 4. Piecewise base fare

The base fare is a function of the zone count:

\[
BaseFare(Z) =
\begin{cases}
10 & Z = 1 \\
18 & Z = 2 \\
25 & Z = 3 \\
30 & Z = 4
\end{cases}
\]

Since validation guarantees `1 <= Z <= 4`, the final `else` safely represents four zones after the first three cases are excluded.

This is piecewise logic: the output depends on which category the input belongs to.

## 5. Age classification

The age policy defines three mutually exclusive categories:

- Child: age below `12`.
- Senior: age at least `60`.
- Everyone else: no age discount.

The boundaries are important:

| Age | Category |
|---:|---|
| 11 | Child |
| 12 | No age discount |
| 59 | No age discount |
| 60 | Senior |

The `if-else if` structure ensures that at most one age discount is applied.

## 6. Sequential percentage calculations

The fare changes in a specific order.

Let:

- \(B\) be the original base fare.
- \(F_1\) be the fare after age discount.
- \(F_2\) be the fare after travel-card discount.
- \(Final\) be the fare after peak surcharge.

Age discount:

\[
F_1 = B - \left\lfloor \frac{B \times r_a}{100} \right\rfloor
\]

where \(r_a\) is `50` for a child, `30` for a senior, and `0` otherwise.

Travel-card discount:

\[
F_2 = F_1 - \left\lfloor \frac{F_1 \times 10}{100} \right\rfloor
\]

Peak surcharge:

\[
Final = F_2 + \left\lfloor \frac{B \times 20}{100} \right\rfloor
\]

Notice that the surcharge uses \(B\), the original base fare. It does not use \(F_1\) or \(F_2\).

## 7. Why calculation order matters

Take a base fare of `30`, a child passenger, a valid travel card, and peak hours.

1. Base fare = `30`.
2. Child discount = `30 * 50 / 100 = 15`; remaining fare = `15`.
3. Card discount = `15 * 10 / 100 = 1`; remaining fare = `14`.
4. Peak surcharge = `30 * 20 / 100 = 6`.
5. Final fare = `20`.

If you calculate both discounts from the original base fare, or calculate the surcharge from the discounted fare, you get a different result. That would violate the specification.

## 8. Integer division and truncation

The problem explicitly requires fractional parts to be discarded after each percentage calculation.

For example:

\[
\frac{9 \times 10}{100} = 0.9
\]

With integer arithmetic in Java:

```java
9 * 10 / 100
```

produces `0`.

The order of multiplication and division is also important. Use `fare * 10 / 100`, not `fare / 100 * 10`, because integer division could discard information too early.

## 9. Common mistakes

- **Using AND between separate invalid cases:** Any invalid field should reject the journey, so combine those cases with OR.
- **Applying child and senior discounts together:** The age categories are alternatives, so use `if-else if`.
- **Changing `baseFare`:** Keep it unchanged because the peak surcharge depends on the original amount.
- **Applying the card discount to the base fare:** It must apply to the fare remaining after the age discount.
- **Adding the peak surcharge before discounts:** The policy says the surcharge is the final adjustment.
- **Using floating-point arithmetic:** The problem explicitly asks for integer truncation at each step.
- **Rounding instead of truncating:** `0.9` becomes `0`, not `1`.

## 10. Real-world applications

- **Transit pricing:** Zone fares, age concessions, card discounts, and peak pricing.
- **E-commerce checkout:** Validate an order, calculate item totals, apply discounts, then add taxes or shipping according to policy.
- **Insurance premiums:** Classify risk, apply eligible reductions, and add surcharges.
- **Subscription billing:** Select a plan price, apply discounts, and add usage-based charges.
- **Banking fees:** Apply account-specific reductions and transaction surcharges in a defined sequence.

## 11. Transferable lesson

When a problem mixes decisions and calculations, separate it into stages. Keep original values when later rules refer to them. Name intermediate values according to what they represent. Preserve the order of operations and test cases where integer truncation changes the result.

## Prerequisites and next mastery

Prerequisites: Java input, integer variables, comparison operators, Boolean AND/OR, `if-else`, piecewise logic, and integer division.

For mastery, study compound business-rule modelling, truth tables, boundary testing, arithmetic invariants, and designing test cases that distinguish two similar-looking formulas.
