# Related Questions and Guided Extensions

## 1. Do not repeat a digit

**Question:** Generate fixed-length numbers using permitted digits, but each permitted digit may appear at most once.

**Learning objective:** Add a usage constraint to the allowed-digit rule.

## 2. Exactly one digit must be repeated

**Question:** Generate numbers in which exactly one permitted digit appears twice and every other digit appears once.

**Learning objective:** Count digit frequencies and distinguish occurrence constraints from membership constraints.

## 3. Numbers must begin and end with different digits

**Question:** Generate all valid numbers whose first and last digits are different.

**Learning objective:** Combine positional conditions with digit membership.

## 4. Count instead of print

**Question:** Count how many valid numbers exist without storing or printing them.

**Learning objective:** Separate enumeration work from output requirements.

## 5. Generate only numbers with an even digit sum

**Question:** Keep only numbers whose digit sum is even.

**Learning objective:** Combine digit extraction with an aggregate condition.

## 6. Generate numbers divisible by a given value

**Question:** Generate valid numbers and print only those divisible by `D`.

**Learning objective:** Combine digit-level constraints with whole-number arithmetic.

## 7. Construct candidates directly

**Question:** Instead of scanning every number in the numeric range, build candidates by choosing one allowed digit at a time.

**Learning objective:** Compare range scanning with structured candidate generation. This naturally leads toward recursive generation and backtracking.

## Reflection prompts

1. Why is a boolean array a good representation for allowed decimal digits?
2. Why does the one-digit zero case need special treatment?
3. Why is repetition allowed in this problem?
4. Why does checking candidates in increasing order eliminate the need to sort?
5. How does the candidate count change when the required length increases by one?
