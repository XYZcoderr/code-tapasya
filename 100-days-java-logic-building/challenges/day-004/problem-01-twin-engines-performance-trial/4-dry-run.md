# Dry Run — The Twin Engines' Performance Trial

A dry run means executing the algorithm manually with concrete input values. It helps verify the logic before relying on the Java program.

## Dry Run 1

**Input**
```text
18 12
```

**Step-by-step execution**

speedA = 18, speedB = 12. The test 18 > 12 is true, so print ENGINE_A and stop.

## Dry Run 2

**Input**
```text
7 15
```

**Step-by-step execution**

The test 7 > 15 is false. The test 15 > 7 is true, so print ENGINE_B.

## Dry Run 3

**Input**
```text
9 9
```

**Step-by-step execution**

The test 9 > 9 is false, and 9 > 9 is also false. The remaining case is equality, so print TIE.

## Dry-Run Checklist

- Track the value of every variable after each assignment.
- Evaluate each condition as true or false.
- Do not skip the equality case.
- Confirm that the printed output matches the required format.
