# Business Rules — Harborlight Fleet Operations

1. The reporting window must contain at least one day.
2. The threshold cannot be negative.
3. Each daily vehicle count must be non-negative.
4. A day is above threshold only when `vehicles > threshold`; equality does not count.
5. A zero-activity day is a day whose count equals zero.
6. Running total includes all readings processed so far, including the current day.
7. Maximum and minimum are initialized from the first valid reading in concept; the implementation uses safe sentinels because counts are non-negative.
8. Integer average uses integer division and discards the fractional part.
9. If an invalid daily reading is encountered, the program prints `INVALID INPUT` and stops.
10. The total uses `int` under the intended small classroom constraints; production systems with unbounded totals would use a wider numeric type and explicit overflow policy.
