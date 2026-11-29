# Dry Run — The Clockwork Citadel's Three-Gate Protocol

A dry run evaluates the program manually, one Boolean operation at a time. Do not jump directly from input to output.

## Boolean Expression

```text
`!lockdownActive AND ((keycardValid AND biometricPassed) OR (emergencyCodeValid AND supervisorOverride))`
```

## Dry Run 1

**Input**
```text
1 1 0 0 0
```

**Evaluation**

Standard route: `true && true` = true.
Emergency route: `false && false` = false.
Lockdown inactive: `!false` = true.
Final: `true && (true || false)` = true. Output: `UNLOCK`.

## Dry Run 2

**Input**
```text
0 0 1 1 0
```

**Evaluation**

Standard route: `false && false` = false.
Emergency route: `true && true` = true.
Lockdown inactive: true.
Final: `true && (false || true)` = true. Output: `UNLOCK`.

## Dry Run 3

**Input**
```text
1 1 0 0 1
```

**Evaluation**

Standard route: true.
Emergency route: false.
Lockdown inactive: `!true` = false.
Final: `false && (true || false)` = false. Output: `REMAIN_LOCKED`.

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
