# Algorithm Walkthrough — Harborlight Fleet Operations

## State carried by the loop

- `total`: sum of readings processed so far.
- `aboveThresholdDays`: number of processed readings strictly above threshold.
- `zeroActivityDays`: number of processed readings equal to zero.
- `maximum`: largest processed reading.
- `minimum`: smallest processed reading.

## Loop invariant

After processing day `i`:
- `total` equals the sum of exactly the first i daily readings.
- `aboveThresholdDays` counts exactly the first i readings greater than threshold.
- `zeroActivityDays` counts exactly the first i readings equal to zero.
- `maximum` and `minimum` describe exactly the first i readings.

Initially, no readings have been processed. Each iteration reads exactly one new value and updates every piece of state once. Therefore the invariant remains true.

## Dry run

Input:
```text
5 100
80 120 0 150 100
```

| Day | Reading | Running total | Above 100? | Zero? | Maximum | Minimum |
|---:|---:|---:|---|---|---:|---:|
| 1 | 80 | 80 | No | No | 80 | 80 |
| 2 | 120 | 200 | Yes | No | 120 | 80 |
| 3 | 0 | 200 | No | Yes | 120 | 0 |
| 4 | 150 | 350 | Yes | No | 150 | 0 |
| 5 | 100 | 450 | No | No | 150 | 0 |

Summary:
- Total = 450
- Integer average = 90
- Above-threshold days = 2
- Zero-activity days = 1
- Maximum = 150
- Minimum = 0

## Complexity

For D days:
- Time: O(D), one pass.
- Auxiliary space: O(1), only a fixed number of variables are maintained.
