# Problem Statement — Harborlight Fleet Operations

## Context

A harbor authority records the number of vehicles processed by its terminal each day. The operations team needs a compact report showing the daily running total and a summary across the reporting window.

## Objective

Read a number of daily readings and a threshold, then report:
- each day's reading
- running total after each day
- total vehicles
- integer average per day
- number of days above the threshold
- number of zero-activity days
- maximum daily reading
- minimum daily reading

## Functional requirements

- FR-1: Read a positive number of days and a non-negative threshold.
- FR-2: Read one non-negative count per day.
- FR-3: Print the running total after every reading.
- FR-4: Count days whose reading is strictly greater than the threshold.
- FR-5: Count days whose reading is exactly zero.
- FR-6: Track maximum and minimum daily readings.
- FR-7: Print total and integer average.
- FR-8: Reject invalid dimensions or negative readings.

## Non-functional requirements

- Standard Java only.
- No arrays or collections; process each reading as it arrives.
- Constant auxiliary space.
- Deterministic report format.

## Input format

First line: `numberOfDays threshold`  
Next: `numberOfDays` non-negative integers.

## Output

A daily line for each reading, followed by summary metrics.
