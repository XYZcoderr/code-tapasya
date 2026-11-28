# Test Cases — The Skywatcher's Missing Day

## Test Matrix

| Test | Input | Expected output | Purpose |
|---|---:|---|---|
| 1 | `2024` | `LEAP_YEAR` | Ordinary leap year |
| 2 | `2023` | `COMMON_YEAR` | Not divisible by 4 |
| 3 | `1900` | `COMMON_YEAR` | Century exception |
| 4 | `2000` | `LEAP_YEAR` | Exception to exception |
| 5 | `2100` | `COMMON_YEAR` | Later century exception |
| 6 | `2400` | `LEAP_YEAR` | Later multiple of 400 |
| 7 | `4` | `LEAP_YEAR` | Smallest allowed leap year |
| 8 | `1` | `COMMON_YEAR` | Smallest allowed year |
| 9 | `100` | `COMMON_YEAR` | Century not divisible by 400 |
| 10 | `400` | `LEAP_YEAR` | Divisible by 400 |
| 11 | `9999` | `COMMON_YEAR` | Upper part of input range |
| 12 | `100000` | `LEAP_YEAR` | Maximum input |

## Individual Inputs and Expected Outputs

```text
Input: 2024       Output: LEAP_YEAR
Input: 2023       Output: COMMON_YEAR
Input: 1900       Output: COMMON_YEAR
Input: 2000       Output: LEAP_YEAR
Input: 2100       Output: COMMON_YEAR
Input: 2400       Output: LEAP_YEAR
Input: 4          Output: LEAP_YEAR
Input: 1          Output: COMMON_YEAR
Input: 100        Output: COMMON_YEAR
Input: 400        Output: LEAP_YEAR
Input: 9999       Output: COMMON_YEAR
Input: 100000     Output: LEAP_YEAR
```

## Test-Design Lesson

Testing only 2024 and 2023 would not catch a solution that checks only divisibility by four. Century cases are essential because they distinguish the complete rule from an incomplete shortcut.
