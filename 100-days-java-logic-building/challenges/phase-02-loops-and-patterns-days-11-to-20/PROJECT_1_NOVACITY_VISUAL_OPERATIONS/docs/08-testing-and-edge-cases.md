# 8. Testing and Edge Cases

| Feature | Input | Expected |
|---|---|---|
| Grid | 1 × 1 | One star |
| Grid | 1 × 5 | One row, five stars |
| Checkerboard | 1 × 1 | X |
| Checkerboard | 2 × 2 | XO / OX |
| Hollow square | N=1 | One star |
| Hollow square | N=2 | Every cell is boundary |
| Ladder | N=1 | 1 |
| Consecutive triangle | N=1 | 1 |
| Pyramid | N=1 | One star |
| Diamond | N=1 | One star |
| Range | L=R, divisible | Count 1 |
| Range | L=R, not divisible | Count 0 |
| Divisor | K=0 | Reject |
| Range | L>R | Reject |
| Dimension | 0 or 21 | Reject |

## Regression checklist
- Test minimum and maximum accepted dimensions.
- Check spaces as carefully as visible symbols.
- Verify the newline appears once per row.
- Verify the diamond middle row appears once.
- Verify the range upper endpoint is included.
- Verify the menu returns after each operation.
