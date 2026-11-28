# Dry Run — The Calendar Cartographer's Ledger

We will trace the loop and counter for ordinary years, century exceptions, and a range containing exactly one year.

The leap-year rule is:

```text
Divisible by 400
OR
(divisible by 4 AND not divisible by 100)
```

## Case 1: 2020 Through 2025

**Input**
```text
2020 2025
```

Initial state:

```text
count = 0
```

| Step | Current year | Leap-year result | Counter action | Count |
|---:|---:|---|---|---:|
| 1 | 2020 | true | Increment | 1 |
| 2 | 2021 | false | No change | 1 |
| 3 | 2022 | false | No change | 1 |
| 4 | 2023 | false | No change | 1 |
| 5 | 2024 | true | Increment | 2 |
| 6 | 2025 | false | No change | 2 |

After processing 2025, the update makes `year` equal to 2026. The loop condition is now false.

**Output**
```text
2
```

## Case 2: Around the Century Exception

**Input**
```text
1899 1901
```

| Step | Year | Leap-year result | Count |
|---:|---:|---|---:|
| 1 | 1899 | false | 0 |
| 2 | 1900 | false | 0 |
| 3 | 1901 | false | 0 |

1900 is divisible by 100 but not by 400, so it does not increase the count.

**Output**
```text
0
```

## Case 3: Around the Exception to the Exception

**Input**
```text
1999 2001
```

| Step | Year | Leap-year result | Count |
|---:|---:|---|---:|
| 1 | 1999 | false | 0 |
| 2 | 2000 | true | 1 |
| 3 | 2001 | false | 1 |

2000 is divisible by 400, so it qualifies.

**Output**
```text
1
```

## Case 4: A Single-Year Range

**Input**
```text
2024 2024
```

Initial state:

```text
year = 2024
count = 0
```

The loop condition `2024 <= 2024` is true, so the loop executes once. 2024 is a leap year and the count becomes 1.

The update makes the year 2025. Now `2025 <= 2024` is false, so the loop stops.

**Output**
```text
1
```

This is why the loop condition must use `<=`.

## Case 5: No Leap Years

**Input**
```text
2021 2023
```

| Step | Year | Leap-year result | Count |
|---:|---:|---|---:|
| 1 | 2021 | false | 0 |
| 2 | 2022 | false | 0 |
| 3 | 2023 | false | 0 |

The count remains zero.

**Output**
```text
0
```

## Dry-Run Checklist

- [ ] The first year is checked.
- [ ] The ending year is checked.
- [ ] Every year is checked exactly once.
- [ ] The count increases only for leap years.
- [ ] A century year not divisible by 400 is not counted.
- [ ] A century year divisible by 400 is counted.
- [ ] A single-year range executes once.
- [ ] A range with no leap years returns zero.
