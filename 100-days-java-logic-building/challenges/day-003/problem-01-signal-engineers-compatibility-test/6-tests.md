# Test Cases — The Signal Engineer's Compatibility Test

## Test Matrix

| Test | Input | Expected output | Purpose |
|---|---|---|---|
| 1 | `105 3` / `3 5 7` | `COMPATIBLE` | Every check passes |
| 2 | `60 3` / `2 3 7` | `NOT_COMPATIBLE` | Last check fails |
| 3 | `35 3` / `2 5 7` | `NOT_COMPATIBLE` | First check fails; later checks pass |
| 4 | `81 1` / `9` | `COMPATIBLE` | One requirement |
| 5 | `37 2` / `1 37` | `COMPATIBLE` | Divisibility by one and itself |
| 6 | `100 3` / `2 4 5` | `COMPATIBLE` | Multiple successful checks |
| 7 | `100 3` / `2 3 5` | `NOT_COMPATIBLE` | Middle check fails |
| 8 | `49 2` / `7 7` | `COMPATIBLE` | Repeated divisor |
| 9 | `1 2` / `1 1` | `COMPATIBLE` | Smallest number |
| 10 | `999999937 1` / `2` | `NOT_COMPATIBLE` | Large number |
| 11 | `1000000000 2` / `10 1000000000` | `COMPATIBLE` | Maximum values |
| 12 | `1000000000 2` / `3 5` | `NOT_COMPATIBLE` | Large number fails |

## Detailed Cases

```text
Input:
105 3
3 5 7
Expected:
COMPATIBLE
```

```text
Input:
60 3
2 3 7
Expected:
NOT_COMPATIBLE
```

```text
Input:
35 3
2 5 7
Expected:
NOT_COMPATIBLE
```

```text
Input:
81 1
9
Expected:
COMPATIBLE
```

```text
Input:
37 2
1 37
Expected:
COMPATIBLE
```

```text
Input:
100 3
2 4 5
Expected:
COMPATIBLE
```

```text
Input:
100 3
2 3 5
Expected:
NOT_COMPATIBLE
```

```text
Input:
49 2
7 7
Expected:
COMPATIBLE
```

```text
Input:
1 2
1 1
Expected:
COMPATIBLE
```

```text
Input:
999999937 1
2
Expected:
NOT_COMPATIBLE
```

```text
Input:
1000000000 2
10 1000000000
Expected:
COMPATIBLE
```

```text
Input:
1000000000 2
3 5
Expected:
NOT_COMPATIBLE
```

## Test-Design Lesson

Include a case where some divisors match and one does not. This catches accidental use of OR. Also include an early failure followed by successful checks; this catches code that overwrites an earlier failure with the result of the latest check.
