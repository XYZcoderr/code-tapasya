# Dry Run — The Aurora City's Smart Transit Fare Calculator

## Case 1 — Child with card, no peak surcharge

Input:
```text
10 2 1 0
```

| Stage | Calculation | Value |
|---|---|---:|
| Validation | All fields valid | Continue |
| Base fare | Two zones | 18 |
| Age discount | `18 * 50 / 100 = 9` | 9 |
| Fare after age discount | `18 - 9` | 9 |
| Card discount | `9 * 10 / 100 = 0` | 0 |
| Fare after card discount | `9 - 0` | 9 |
| Peak surcharge | Peak flag is 0 | 0 |
| Final fare | `9 + 0` | 9 |

Output:
```text
9
```

## Case 2 — Senior during peak hours

Input:
```text
65 3 0 1
```

| Stage | Calculation | Value |
|---|---|---:|
| Validation | All fields valid | Continue |
| Base fare | Three zones | 25 |
| Senior discount | `25 * 30 / 100 = 7` | 7 |
| Fare after age discount | `25 - 7` | 18 |
| Card discount | No valid card | 0 |
| Peak surcharge | `25 * 20 / 100 = 5` | 5 |
| Final fare | `18 + 5` | 23 |

Output:
```text
23
```

## Case 3 — Standard passenger with card

Input:
```text
30 4 1 0
```

- Base fare = `30`.
- No age discount applies.
- Card discount = `30 * 10 / 100 = 3`.
- Remaining fare = `27`.
- No peak surcharge applies.

Output:
```text
27
```

## Case 4 — Invalid zone count

Input:
```text
25 0 1 1
```

The validation condition `zones < 1` is true. The program prints `INVALID_JOURNEY` and does not calculate a base fare.

## Case 5 — Child during peak hours

Input:
```text
8 4 0 1
```

- Base fare = `30`.
- Child discount = `30 * 50 / 100 = 15`.
- Remaining fare = `15`.
- No card discount.
- Peak surcharge = `30 * 20 / 100 = 6`, calculated from the original base fare.
- Final fare = `15 + 6 = 21`.

Output:
```text
21
```

## Case 6 — Truncation changes the card discount

Input:
```text
10 2 1 0
```

After the child discount, fare is `9`. The card discount calculation is `9 * 10 / 100`, which produces `0` with integer division. Do not round it to `1`.

## Dry-run lesson

Track both the original base fare and the current fare. They are not interchangeable: the discounts use the current fare, while the peak surcharge uses the original base fare.
