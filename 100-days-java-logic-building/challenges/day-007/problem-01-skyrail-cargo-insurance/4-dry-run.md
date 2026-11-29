# Dry Run — The Skyrail Courier Guild's Cargo Insurance

A dry run shows which branch is selected and how the result is calculated.

## Dry Run 1

**Input**
```text
7
```

**Step-by-step execution**

7 <= 10 is true. Select the first category. Charge = 12 credits.

## Dry Run 2

**Input**
```text
11
```

**Step-by-step execution**

11 <= 10 is false. 11 <= 50 is true. Select the second category. Charge = 30 credits.

## Dry Run 3

**Input**
```text
51
```

**Step-by-step execution**

51 <= 10 is false. 51 <= 50 is false. Select the final category. Charge = 65 credits.

## Threshold Walkthrough

For every threshold `T`, evaluate three inputs:
- `T - 1`
- `T`
- `T + 1`

For progressive pricing, separately write the contribution from each completed band and the contribution from the partially used band.

## Dry-Run Checklist

- Which branch is selected?
- Why are the earlier branches false?
- Does the selected branch include the exact threshold correctly?
- For progressive pricing, have all completed lower bands been included?
- Does the arithmetic match the expected total?
