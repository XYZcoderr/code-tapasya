# Dry Run — The Midnight Museum's Entry Window

A dry run helps you verify the exact behavior at the boundaries. Evaluate each comparison separately before combining them.

## Required Condition

```text
`entryMinute >= openingMinute AND entryMinute < closingMinute`
```

## Dry Run 1

**Input**
```text
540 540 600
```

**Step-by-step evaluation**

Start check: 540 >= 540 is true. End check: 540 < 600 is true. Output ADMIT.

## Dry Run 2

**Input**
```text
599 540 600
```

**Step-by-step evaluation**

Start check: 599 >= 540 is true. End check: 599 < 600 is true. Output ADMIT.

## Dry Run 3

**Input**
```text
600 540 600
```

**Step-by-step evaluation**

Start check: 600 >= 540 is true. End check: 600 < 600 is false. Output WAIT.

## Dry Run 4

**Input**
```text
539 540 600
```

**Step-by-step evaluation**

Start check: 539 >= 540 is false. The complete AND condition is false. Output WAIT.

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
