# Dry Run — The Skywatcher's Missing Day

The expression is:

```java
year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)
```

## Case 1: 2024 — Ordinary Leap Year

| Check | Expression | Result |
|---|---|---|
| Divisible by 400? | `2024 % 400 == 0` | false |
| Divisible by 4? | `2024 % 4 == 0` | true |
| Not divisible by 100? | `2024 % 100 != 0` | true |

Combine:

```text
false OR (true AND true)
false OR true
true
```

**Output:** `LEAP_YEAR`

## Case 2: 1900 — Century Exception

| Check | Expression | Result |
|---|---|---|
| Divisible by 400? | `1900 % 400 == 0` | false |
| Divisible by 4? | `1900 % 4 == 0` | true |
| Not divisible by 100? | `1900 % 100 != 0` | false |

Combine:

```text
false OR (true AND false)
false OR false
false
```

**Output:** `COMMON_YEAR`

## Case 3: 2000 — Exception to the Exception

| Check | Expression | Result |
|---|---|---|
| Divisible by 400? | `2000 % 400 == 0` | true |
| Divisible by 4? | `2000 % 4 == 0` | true |
| Not divisible by 100? | `2000 % 100 != 0` | false |

Combine:

```text
true OR (true AND false)
true OR false
true
```

**Output:** `LEAP_YEAR`

The first OR branch is already true.

## Case 4: 2023 — Not Divisible by Four

| Check | Expression | Result |
|---|---|---|
| Divisible by 400? | `2023 % 400 == 0` | false |
| Divisible by 4? | `2023 % 4 == 0` | false |
| Not divisible by 100? | `2023 % 100 != 0` | true |

Combine:

```text
false OR (false AND true)
false OR false
false
```

**Output:** `COMMON_YEAR`

## Decision-Tree Summary

| Year | First matching decision | Result |
|---:|---|---|
| 2024 | Divisible by 4 after exclusions | Leap |
| 1900 | Divisible by 100, not 400 | Common |
| 2000 | Divisible by 400 | Leap |
| 2023 | None of the qualifying rules | Common |

## Dry-Run Checklist

- [ ] Ordinary year divisible by 4 is accepted.
- [ ] Century year not divisible by 400 is rejected.
- [ ] Century year divisible by 400 is accepted.
- [ ] Year not divisible by 4 is rejected.
- [ ] AND and OR are grouped as specified.
