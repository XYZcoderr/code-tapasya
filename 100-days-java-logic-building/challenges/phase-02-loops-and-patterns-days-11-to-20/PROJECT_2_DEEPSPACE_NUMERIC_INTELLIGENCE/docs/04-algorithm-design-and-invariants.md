# 4. Algorithm Design and Loop Invariants

## 4.1 Digit extraction
For non-negative `remaining`:
- `remaining % 10` extracts its last decimal digit.
- `remaining / 10` removes that digit.

Extract first, then remove.

## 4.2 Digit count
Start count at zero. Use a `do-while` loop so zero is processed once. Each iteration removes one digit and increments count.

**Invariant:** `count` equals the number of digits already removed from the original magnitude; `remaining` contains all digits not yet counted.

## 4.3 Digit sum
Start sum at zero and process each digit once.

**Invariant:** `sum + digitSum(remaining)` equals the digit sum of the original magnitude.

Initialization: no digits processed, so sum is zero and remaining is the original magnitude.

Maintenance: the last digit moves from remaining into sum; total digit contribution is unchanged.

Termination: remaining becomes zero, so sum equals the original digit sum.

## 4.4 Reverse
Extract each digit and append it to the result:
`reversed = reversed * 10 + digit`.

Use `long` for the intermediate result. Apply the original sign only after all digits have been processed, then compare with integer bounds.

**Invariant:** `reversed` contains exactly the already-processed suffix of the original magnitude in reverse order; `remaining` contains the unprocessed prefix.

## 4.5 Palindrome
Reverse a non-negative integer and compare it with the original. If they are equal, the decimal representation is a palindrome. The input zero is handled naturally.

## 4.6 Repeated digit sum
Outer loop: continue while current >= 10.
Inner digit-sum pass: consume all digits of current.
Replace current with the completed sum.

**Inner invariant:** accumulated sum plus digit sum of remaining equals the digit sum at the start of this pass.

**Outer invariant:** current is exactly the result after the number of digit-sum transformations already completed.

## 4.7 Termination
Integer division by 10 strictly reduces every positive remaining magnitude. For the outer stabilizer, a multi-digit positive number is greater than its digit sum, so each complete pass reduces it. Both loops therefore make progress toward their stopping conditions.
