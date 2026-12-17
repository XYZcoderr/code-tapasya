# Test and Verification Report

## Verification performed

The three Java applications were compiled independently and executed against deterministic input cases. All 16 executable checks passed. The checks below are reproducible using the commands in each project README.

| Project | Compilation | Executed checks | Result |
|---|---|---:|---|
| NovaCity GridCraft | Passed | 4 | Passed |
| DeepSpace Numeric Forensics | Passed | 6 | Passed |
| Harborlight Fleet Operations | Passed | 6 | Passed |

## Exact executable test checks

### NovaCity GridCraft

- Standard dimensions: `3 4 4 3`
- Single-cell edge case: `1 1 1 1`
- Non-square checkerboard: `2 5 2 2`
- Two-by-two frame: `2 2 2 1`

### DeepSpace Numeric Forensics

- Standard integer: `5832`
- Palindrome: `1221`
- Zero: `0`
- Negative number: `-120`
- Minimum signed 32-bit integer: `-2147483648`
- Out-of-range input: `2147483648`

### Harborlight Fleet Operations

- Standard window: `5 100` with readings `80 120 0 150 100`
- All readings equal threshold: `3 10` with `10 10 10`
- All zero readings: `4 0` with `0 0 0 0`
- One-day input: `1 5` with `8`
- Invalid zero-day window: `0 10`
- Negative reading: `2 10` with `5 -1`

## Important scope note

These are educational console applications with bounded classroom inputs. They are not production fleet, city, or spacecraft systems. The stories provide a realistic context for the loop concepts; the implementations intentionally remain within Phase 2's learning scope.

## ZIP integrity

The final archive was checked with Python's ZIP integrity test. No corrupt entries were reported.
