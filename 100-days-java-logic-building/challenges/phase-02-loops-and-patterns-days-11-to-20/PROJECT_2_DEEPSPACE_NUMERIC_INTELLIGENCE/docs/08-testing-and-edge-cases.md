# 8. Testing and Edge Cases

| Operation | Input | Expected |
|---|---:|---|
| Count digits | 0 | 1 |
| Count digits | 7 | 1 |
| Count digits | 1000 | 4 |
| Count digits | -1205 | 4 |
| Sum digits | 0 | 0 |
| Sum digits | 58304 | 20 |
| Sum digits | -58304 | 20 |
| Reverse | 120 | 21 |
| Reverse | -120 | -21 |
| Reverse | 0 | 0 |
| Reverse | 1534236469 | OVERFLOW |
| Reverse | -2147483648 | OVERFLOW |
| Palindrome | 0 | true |
| Palindrome | 1221 | true |
| Palindrome | 1231 | false |
| Palindrome | -121 | rejected |
| Stabilizer | 7 | 7 |
| Stabilizer | 9875 | 2 |
| Stabilizer | 1999 | 1 |
| Stabilizer | 2147483647 | 1 |

## Important edge-case reasoning
- Zero is a one-digit number even though `while (number > 0)` would execute zero times. Use `do-while` for digit counting.
- The sign is not a digit.
- `Math.abs(Integer.MIN_VALUE)` overflows as an int; widen first.
- Reverse may overflow even when the original input is valid.
- Palindrome behavior for negatives is explicitly rejected rather than left ambiguous.
- A single-digit input is already stabilized.
