# Dry Run — The Aurora Rescue Drone's Launch Check

A dry run helps you verify the exact behavior at the boundaries. Evaluate each comparison separately before combining them.

## Required Condition

```text
`charge >= minimumSafe AND charge <= maximumSafe`
```

## Dry Run 1

**Input**
```text
35 30 80
```

**Step-by-step evaluation**

Lower check: 35 >= 30 is true. Upper check: 35 <= 80 is true. Both are true, so output LAUNCH.

## Dry Run 2

**Input**
```text
30 30 80
```

**Step-by-step evaluation**

Lower check: 30 >= 30 is true because equality is allowed. Upper check: 30 <= 80 is true. Output LAUNCH.

## Dry Run 3

**Input**
```text
80 30 80
```

**Step-by-step evaluation**

Lower check: 80 >= 30 is true. Upper check: 80 <= 80 is true because equality is allowed. Output LAUNCH.

## Dry Run 4

**Input**
```text
29 30 80
```

**Step-by-step evaluation**

Lower check: 29 >= 30 is false. The complete AND condition is false, so output HOLD.

## Boundary Walkthrough

For a lower limit `L` and upper limit `R`, manually evaluate:
- One value immediately below `L`.
- The value exactly equal to `L`.
- One value immediately above `L`.
- A value strictly between the limits.
- One value immediately below `R`.
- The value exactly equal to `R`.
- One value immediately above `R`.

## Dry-Run Checklist

- Did you use the correct operator at the lower boundary?
- Did you use the correct operator at the upper boundary?
- Did you evaluate both comparisons?
- Did you combine them with AND?
- Does the final output match the exact policy?
