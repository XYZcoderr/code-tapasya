# Dry Run — The Undersea City's Water Conservation Bill

A dry run shows which branch is selected and how the result is calculated.

## Dry Run 1

**Input**
```text
80
```

**Step-by-step execution**

80 <= 100. Bill = 80 × 2 = 160 credits.

## Dry Run 2

**Input**
```text
150
```

**Step-by-step execution**

150 <= 100 is false. 150 <= 200 is true. First 100 units cost 200. Remaining 150 - 100 = 50 units cost 50 × 3 = 150. Total = 350 credits.

## Dry Run 3

**Input**
```text
250
```

**Step-by-step execution**

250 <= 100 is false. 250 <= 200 is false. First 200 units cost 500. Remaining 250 - 200 = 50 units cost 50 × 5 = 250. Total = 750 credits.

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
