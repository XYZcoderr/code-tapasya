# Test Suite — The Aurora City's Smart Transit Fare Calculator

| Test | Input | Expected output | Purpose |
|---:|---|---|---|
| 1 | `-1 1 0 0` | `INVALID_JOURNEY` | Age below minimum |
| 2 | `121 1 0 0` | `INVALID_JOURNEY` | Age above maximum |
| 3 | `0 1 0 0` | `10` | Lowest valid age |
| 4 | `11 1 0 0` | `5` | Last child age |
| 5 | `12 1 0 0` | `10` | First age without child discount |
| 6 | `59 1 0 0` | `10` | Last age without senior discount |
| 7 | `60 1 0 0` | `7` | First senior age; 30% of 10 truncates to 3 |
| 8 | `30 0 1 1` | `INVALID_JOURNEY` | Zones below minimum |
| 9 | `30 5 1 1` | `INVALID_JOURNEY` | Zones above maximum |
| 10 | `30 1 2 0` | `INVALID_JOURNEY` | Invalid card flag |
| 11 | `30 1 0 -1` | `INVALID_JOURNEY` | Invalid peak flag |
| 12 | `30 4 1 0` | `27` | Travel-card discount |
| 13 | `65 3 0 1` | `23` | Senior discount and peak surcharge |
| 14 | `8 4 0 1` | `21` | Child discount and peak surcharge |
| 15 | `10 2 1 0` | `9` | Sequential truncation: card discount becomes zero |
| 16 | `30 4 1 1` | `33` | Card discount followed by peak surcharge |

## Calculation checks

For test 16:

- Base fare = `30`.
- No age discount.
- Card discount = `30 * 10 / 100 = 3`; current fare = `27`.
- Peak surcharge = `30 * 20 / 100 = 6`.
- Final fare = `33`.

The surcharge must use the original base fare.

## Boundary checklist

- Age: `-1`, `0`, `11`, `12`, `59`, `60`, `120`, `121`.
- Zones: `0`, `1`, `4`, `5`.
- Flags: valid values `0` and `1`, plus invalid values such as `-1` and `2`.

## Execution

Compile:

```bash
javac Main.java
```

Run:

```bash
java Main
```

The output must be either `INVALID_JOURNEY` or one integer fare, with no extra text.
