# Related Questions and Guided Extensions

## 1. Five-digit calibration code

**Question:** Extend the code to five digits with a fixed digit sum and divisibility by eight.

**Learning objective:** Identify how many trailing digits are needed for divisibility by eight and decide which variable can be derived.

## 2. Count only

**Question:** Print the number of valid calibration codes instead of listing them.

**Learning objective:** Separate candidate generation from answer aggregation.

## 3. Minimum valid code

**Question:** Find only the smallest valid calibration code.

**Learning objective:** Use search ordering and early stopping when the ordering proves no smaller answer remains.

## 4. Generalize the digit count

**Question:** Given a digit count `D`, a target digit sum, and a divisibility requirement, design a search that derives one digit whenever possible.

**Learning objective:** Identify independent variables and constraints.

## 5. Compare candidate checks

**Question:** Instrument both implementations to count how many complete candidates or prefixes they inspect.

**Learning objective:** Measure the actual search-space reduction.

## 6. Constraint propagation

**Question:** Before choosing all digits, use the minimum and maximum possible remaining digit sums to reject impossible prefixes.

**Learning objective:** Combine variable derivation with lower and upper bounds.

## Reflection prompts

1. Which equation allows the fourth digit to be derived?
2. Why is deriving a variable different from guessing it?
3. Why is divisibility by four determined by the final two digits?
4. How do we prove that the reduced algorithm still finds every valid answer?
5. Which search-space metric is more useful here: number of loop statements or number of candidates?
