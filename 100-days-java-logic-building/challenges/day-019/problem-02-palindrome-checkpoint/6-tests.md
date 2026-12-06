# Test cases — The Palindrome Checkpoint

Run every test independently.

| Test | Input | Expected output | Purpose |
|---:|---:|---:|---|
| 1 | `7337` | `YES` | Even-length palindrome |
| 2 | `7307` | `NO` | Non-palindrome |
| 3 | `-121` | `NO` | Negative value rejected |
| 4 | `0` | `YES` | Zero |
| 5 | `8` | `YES` | Single digit |
| 6 | `10` | `NO` | Trailing zero |
| 7 | `1001` | `YES` | Internal zeroes |
| 8 | `12021` | `YES` | Odd-length palindrome |
| 9 | `2147447412` | `YES` | Large palindrome |
| 10 | `2147483647` | `NO` | Maximum Java int |

## Validation checklist

- [ ] Negative inputs return `NO`.
- [ ] Zero returns `YES`.
- [ ] Every single-digit non-negative value is a palindrome.
- [ ] Trailing zeroes are handled correctly.
- [ ] The original input is preserved.
- [ ] The reversed value uses a sufficiently wide type.
- [ ] No string conversion is used.
