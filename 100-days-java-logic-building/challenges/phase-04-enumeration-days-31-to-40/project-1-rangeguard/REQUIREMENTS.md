# Requirements

## Functional requirements

- Read `L`, `R`, and `K`.
- Validate `L <= R` and `K > 0`.
- Examine every integer in the inclusive interval.
- Apply the divisibility policy.
- Print all qualifying values in ascending order.
- Print a clear empty-result message.

## Non-functional learning requirements

- Use a single loop.
- Keep candidate generation separate from candidate validation.
- Use descriptive variable names.
- Avoid unnecessary data structures.
- Explain why the scan is complete.

## Out of scope

Persistence, dashboards, networking, sensor ingestion, authentication, and alert delivery are intentionally excluded. The domain story supplies context; the implementation isolates enumeration.
