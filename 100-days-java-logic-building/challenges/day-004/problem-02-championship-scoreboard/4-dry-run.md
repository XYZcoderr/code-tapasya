# Dry Run — The Championship Scoreboard

A dry run means executing the algorithm manually with concrete input values. It helps verify the logic before relying on the Java program.

## Dry Run 1

**Input**
```text
92 85 78
```

**Step-by-step execution**

Start highest = 92. 85 > 92 is false, so highest remains 92. 78 > 92 is false. Count equality matches: 92 == 92 is true; 85 == 92 and 78 == 92 are false. Output 92, then 1.

## Dry Run 2

**Input**
```text
76 91 91
```

**Step-by-step execution**

Start highest = 76. 91 > 76 is true, so highest becomes 91. 91 > 91 is false, so highest stays 91. Two scores equal 91. Output 91, then 2.

## Dry Run 3

**Input**
```text
88 88 88
```

**Step-by-step execution**

Start highest = 88. Neither later score is greater. All three scores equal highest, so output 88, then 3.

## Dry-Run Checklist

- Track the value of every variable after each assignment.
- Evaluate each condition as true or false.
- Do not skip the equality case.
- Confirm that the printed output matches the required format.
