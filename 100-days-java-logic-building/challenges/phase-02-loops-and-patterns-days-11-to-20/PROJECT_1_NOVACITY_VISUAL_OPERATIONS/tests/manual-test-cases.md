# NovaCity — Manual Test Cases

| Menu operation | Values | Expected result |
|---|---|---|
| Grid | rows=2, columns=3 | `***` on two lines |
| Grid | rows=1, columns=1 | `*` |
| Checkerboard | 3 × 4 | XOXO / OXOX / XOXO |
| Checkerboard | 1 × 1 | X |
| Hollow square | N=4 | Four-star border, two spaces in each interior row |
| Hollow square | N=1 | `*` |
| Number ladder | N=3 | 1 / 2 2 / 3 3 3 |
| Consecutive triangle | N=3 | 1 / 2 3 / 4 5 6 |
| Pyramid | N=3 | `  *`, ` ***`, `*****` |
| Diamond | N=2 | ` *`, `***`, ` *` |
| Divisible count | L=1,R=10,K=2 | 5 |
| Divisible count | L=7,R=20,K=3 | 4 |
| Divisible count | L=8,R=8,K=4 | 1 |
| Divisible count | L=8,R=8,K=3 | 0 |
| Invalid dimension | rows=0 | Validation message |
| Invalid divisor | K=0 | Validation message |
| Invalid range | L=10,R=2 | Validation message |

After each operation, the menu should reappear. Option 9 exits.
