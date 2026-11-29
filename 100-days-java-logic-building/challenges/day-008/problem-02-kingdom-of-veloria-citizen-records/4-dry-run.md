# Dry Run — The Kingdom of Veloria's Citizen Records

A dry run helps confirm that each input follows exactly one path through the classification chain.

## Dry Run 1

**Input**
```text
8
```

**Step-by-step execution**

8 < 13 is true. Output CHILD.

## Dry Run 2

**Input**
```text
13
```

**Step-by-step execution**

13 < 13 is false. 13 <= 19 is true. Output TEENAGER.

## Dry Run 3

**Input**
```text
42
```

**Step-by-step execution**

42 < 13 is false. 42 <= 19 is false. 42 <= 59 is true. Output ADULT.

## Dry Run 4

**Input**
```text
60
```

**Step-by-step execution**

60 < 13 is false. 60 <= 19 is false. 60 <= 59 is false. Output ELDER.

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
