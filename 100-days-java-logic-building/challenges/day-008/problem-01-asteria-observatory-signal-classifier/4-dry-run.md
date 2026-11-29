# Dry Run — The Asteria Observatory's Signal Classification

A dry run helps confirm that each input follows exactly one path through the classification chain.

## Dry Run 1

**Input**
```text
12
```

**Step-by-step execution**

12 < 30 is true. The first branch is selected. Output WEAK.

## Dry Run 2

**Input**
```text
30
```

**Step-by-step execution**

30 < 30 is false. 30 <= 70 is true. Output STABLE.

## Dry Run 3

**Input**
```text
70
```

**Step-by-step execution**

70 < 30 is false. 70 <= 70 is true. Output STABLE.

## Dry Run 4

**Input**
```text
91
```

**Step-by-step execution**

91 < 30 is false. 91 <= 70 is false. The final branch is selected. Output STRONG.

## Boundary Walkthrough

For every threshold `T`, check:
- `T - 1`
- `T`
- `T + 1`

Record which condition is true and which branch executes. This is especially important because exact threshold values often reveal off-by-one errors.

## Dry-Run Checklist

- Does the first matching condition select the correct category?
- If a condition fails, what range of values is now known?
- Does exactly one branch execute?
- Is the output label spelled exactly as required?
