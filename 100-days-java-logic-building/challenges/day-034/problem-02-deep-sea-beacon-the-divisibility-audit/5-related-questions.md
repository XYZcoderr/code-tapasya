# Related Questions and Guided Extensions

## 1. Count numbers divisible by two divisors

**Question:** Count candidates divisible by both `D1` and `D2`.

**Learning objective:** Combine multiple arithmetic predicates.

## 2. Count numbers with an even digit sum

**Question:** Count allowed-digit candidates whose digit sum is even.

**Learning objective:** Maintain a digit aggregate while inspecting a candidate.

## 3. Count numbers ending in a permitted digit

**Question:** Add a rule that the last digit must belong to a separate terminal-digit set.

**Learning objective:** Combine whole-number membership with positional constraints.

## 4. Print the matching numbers

**Question:** Change the output from a count to the actual list of divisible candidates.

**Learning objective:** Understand how output requirements change storage and complexity.

## 5. Count without scanning the entire numeric range

**Question:** Develop a method that constructs only candidates made from allowed digits.

**Learning objective:** Reduce the candidate space by generating only structurally valid values.

## 6. Handle very large lengths

**Question:** Count valid numbers when `L` can be as large as 100.

**Learning objective:** Explore remainder-state dynamic programming and digit dynamic programming.

## 7. Divisibility by three using digit sum

**Question:** Replace the full-number remainder test with the divisibility-by-three digit-sum rule.

**Learning objective:** Connect number theory to digit processing.

## Reflection prompts

1. Why must both digit membership and divisibility succeed?
2. Why is it safe to check digit membership before divisibility?
3. Why can the algorithm count without storing the valid numbers?
4. Why does zero pass the divisibility test for every positive divisor?
5. What prevents this brute-force approach from scaling to hundreds of digits?
