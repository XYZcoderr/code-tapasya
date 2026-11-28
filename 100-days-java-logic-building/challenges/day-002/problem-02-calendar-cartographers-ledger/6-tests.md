# Test Cases — The Calendar Cartographer's Ledger

Input order:

```text
startYear endYear
```

## Test Matrix

| Test | Input | Expected output | Purpose |
|---|---|---:|---|
| 1 | `2020 2025` | `2` | Two ordinary leap years |
| 2 | `1899 1901` | `0` | Century exception |
| 3 | `1999 2001` | `1` | Century divisible by 400 |
| 4 | `2021 2023` | `0` | No leap years |
| 5 | `2024 2024` | `1` | Single-year leap range |
| 6 | `2023 2023` | `0` | Single-year common range |
| 7 | `2000 2000` | `1` | Single-year 400 exception |
| 8 | `1900 1900` | `0` | Single-year century exception |
| 9 | `2000 2400` | `98` | Century rules over a long range |
| 10 | `1 4` | `1` | First leap year |
| 11 | `1 3` | `0` | Range before first leap year |
| 12 | `9996 10000` | `2` | Range near upper constraint |
| 13 | `1 100000` | `24250` | Maximum-size range |

## Detailed Input and Output Checks

```text
Input:
2020 2025
Expected output:
2
```

```text
Input:
1899 1901
Expected output:
0
```

```text
Input:
1999 2001
Expected output:
1
```

```text
Input:
2021 2023
Expected output:
0
```

```text
Input:
2024 2024
Expected output:
1
```

```text
Input:
2023 2023
Expected output:
0
```

```text
Input:
2000 2000
Expected output:
1
```

```text
Input:
1900 1900
Expected output:
0
```

```text
Input:
2000 2400
Expected output:
98
```

```text
Input:
1 4
Expected output:
1
```

```text
Input:
1 3
Expected output:
0
```

```text
Input:
9996 10000
Expected output:
2
```

```text
Input:
1 100000
Expected output:
24250
```

## Test-Design Lesson

A loop using `year < endYear` may pass many tests but fail when the ending year is the only leap year in the range. A rule that checks only divisibility by four will overcount century years such as 1900 and 2100.

Strong tests target the exact assumptions most likely to be wrong.
