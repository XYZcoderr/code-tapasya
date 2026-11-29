# Dry Run — The Lighthouse's Storm-Signal Console

A dry run evaluates the program manually, one Boolean operation at a time. Do not jump directly from input to output.

## Boolean Expression

```text
`powerAvailable AND (stormDetected OR distressSignal) AND NOT maintenanceMode`
```

## Dry Run 1

**Input**
```text
1 1 0 0
```

**Evaluation**

powerAvailable = true, stormDetected = true, distressSignal = false, maintenanceMode = false.

`true && (true || false) && !false`

`true && true && true` evaluates to true. Output: `ACTIVATE`.

## Dry Run 2

**Input**
```text
1 0 0 0
```

**Evaluation**

`true && (false || false) && !false`

`true && false && true` evaluates to false. No warning reason exists. Output: `STANDBY`.

## Dry Run 3

**Input**
```text
1 1 1 1
```

**Evaluation**

`true && (true || true) && !true`

`true && true && false` evaluates to false. Maintenance mode blocks activation. Output: `STANDBY`.

## A Reliable Dry-Run Method

1. Write the input flags and convert `1` to true and `0` to false.
2. Evaluate each parenthesized group.
3. Apply NOT to the specified Boolean value.
4. Combine the intermediate results.
5. Map the final Boolean to the exact required output.

## Check Your Understanding

Before looking at the output, explain:
- Which condition or group made the decision true or false?
- Would changing only one input flag change the result?
- Is there a global restriction that overrides an otherwise valid route?
