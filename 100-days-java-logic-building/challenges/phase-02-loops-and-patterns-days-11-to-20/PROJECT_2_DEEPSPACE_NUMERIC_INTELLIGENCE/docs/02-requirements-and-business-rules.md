# 2. Requirements and Business Rules

## Functional requirements
| ID | Requirement |
|---|---|
| FR-01 | Display menu and repeat until Exit |
| FR-02 | Count decimal digits of a signed integer |
| FR-03 | Calculate sum of decimal digits |
| FR-04 | Reverse a signed integer and preserve sign |
| FR-05 | Report `OVERFLOW` if reversed result is outside Java int range |
| FR-06 | Check palindrome for non-negative integer |
| FR-07 | Reject negative palindrome input |
| FR-08 | Repeatedly apply digit sum until a single digit remains |

## Business rules
**BR-01 Digit count:** Zero contains one digit. A negative sign is not a decimal digit. Count the magnitude's digits.

**BR-02 Digit sum:** Sum the magnitude's decimal digits. For zero, the result is zero.

**BR-03 Reverse:** Preserve the original sign. For example, `-120` reverses to `-21`; leading zeroes in the reversed representation do not remain.

**BR-04 Overflow:** The reversed mathematical value must fit in Java's signed 32-bit integer range: -2,147,483,648 through 2,147,483,647. Otherwise print `OVERFLOW`.

**BR-05 Palindrome:** Only non-negative inputs are accepted. Zero is a palindrome. Compare the original number with its reversed value.

**BR-06 Stabilizer:** Repeatedly replace the current non-negative integer with its digit sum until current is less than 10.

## Input and validation
All input values are Java `int`. The palindrome operation rejects negative values. Reverse handles negative values and both integer boundaries. Menu choices outside 1..6 are rejected.

## Arithmetic safety
`Math.abs(Integer.MIN_VALUE)` cannot be represented as an `int`. Convert to `long` before taking the magnitude. Reverse accumulation also uses `long` so overflow can be detected before converting back to `int`.
