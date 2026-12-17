# Related Questions and Interview Follow-ups — The Planetarium's Armstrong Discovery Range

## 1. Why must the digit count be recomputed for each candidate?

The exponent is defined by the candidate's own representation length. A range can cross a power of ten, where the digit count increases.

## 2. Why is the range inclusive?

The problem explicitly includes L and R. The loop must process the lower endpoint and stop after processing the upper endpoint.

## 3. Why does the output remain sorted without sorting?

Candidates are tested in increasing numeric order, so matching values are naturally emitted in ascending order.

## 4. What does the found flag accomplish?

It records whether any result has been printed and allows a space to be printed before each result except the first.

## 5. Why not hard-code 153, 370, 371, and 407?

The algorithm must implement the definition and work for arbitrary valid intervals, not only familiar examples.

## 6. What is the running time?

If the interval has W values and the maximum digit count is D, the direct method takes O(W × D²) time.

## 7. When would direct range scanning become unsuitable?

When the interval is extremely large. At that point, derive upper bounds for each digit count and generate only possible Armstrong candidates.

## 8. Can the digit powers be computed with Math.pow?

It is possible, but integer multiplication is preferable for exact integer equality and the small bounded exponent.

## 9. Are Armstrong numbers the same as narcissistic numbers?

In base ten, the commonly used definition is the same: each digit raised to the number of digits, then summed. Terminology can vary across sources, so state the definition explicitly.

## 10. How could this problem be generalized to another base?

Use repeated division and remainder by the base instead of 10, and raise each extracted base-b digit to the number of base-b digits.

