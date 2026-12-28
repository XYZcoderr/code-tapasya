# Business Rules

## CODES mode

| Rule | Meaning |
|---|---|
| BR-01 | Code length is exactly the requested length. |
| BR-02 | First digit cannot be zero. |
| BR-03 | Every digit is used at most once. |
| BR-04 | Digit sum equals the requested sum. |
| BR-05 | Numeric code is divisible by the requested divisor. |
| BR-06 | Codes are printed in ascending numeric order. |

## PERMUTE mode

| Rule | Meaning |
|---|---|
| BR-07 | Every supplied digit appears exactly once. |
| BR-08 | No digit can be reused in one arrangement. |
| BR-09 | Every possible ordering is emitted. |
| BR-10 | Output is lexicographic. |
| BR-11 | Leading zero is permitted because the result is a sequence. |

The two modes intentionally have different leading-zero policies. A code is a number; a permutation is an ordering of symbols.
