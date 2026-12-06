# DeepSpace — Manual Test Cases

| Menu operation | Input | Expected |
|---|---:|---|
| Count digits | 0 | 1 |
| Count digits | 50802 | 5 |
| Count digits | -1205 | 4 |
| Digit sum | 58304 | 20 |
| Digit sum | -58304 | 20 |
| Reverse | 120 | 21 |
| Reverse | -120 | -21 |
| Reverse | 0 | 0 |
| Reverse | 1534236469 | OVERFLOW |
| Reverse | -2147483648 | OVERFLOW |
| Palindrome | 1221 | true |
| Palindrome | 1231 | false |
| Palindrome | -121 | Rejected |
| Stabilizer | 7 | 7 |
| Stabilizer | 9875 | 2 |
| Stabilizer | 1999 | 1 |
| Stabilizer | 2147483647 | 1 |

After each operation the menu should reappear. Choose Exit to stop the program.
